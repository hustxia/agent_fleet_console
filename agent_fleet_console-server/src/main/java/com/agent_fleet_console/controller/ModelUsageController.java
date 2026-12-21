package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.ModelUsagePageDTO;
import com.agent_fleet_console.dto.ModelUsageSaveDTO;
import com.agent_fleet_console.service.ModelUsageService;
import com.agent_fleet_console.entity.ModelUsage;
import com.agent_fleet_console.vo.ModelUsageVO;
import com.agent_fleet_console.common.result.Result;
import com.agent_fleet_console.common.exception.BusinessException;
import com.agent_fleet_console.common.log.Log;
import org.springframework.jdbc.core.JdbcTemplate;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用量统计 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "用量统计管理", description = "用量统计管理")
@RestController
@RequestMapping("/model_usage")
public class ModelUsageController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ModelUsageService modelUsageService;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询用量统计")
@PostMapping("/page")
public Result<Page<ModelUsageVO>> page(@RequestBody ModelUsagePageDTO dto) {
    Page<ModelUsage> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<ModelUsage> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ModelUsage::getId);
    modelUsageService.page(page, wrapper);
    Page<ModelUsageVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ModelUsageVO> records = page.getRecords().stream()
            .map(e -> {
                ModelUsageVO vo = new ModelUsageVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "关联下拉选项（通用，按 ref_table 远程搜索）")
@GetMapping("/options")
public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                @RequestParam(value = "label", required = false) String label,
                                                @RequestParam(value = "keyword", required = false) String keyword) {
    if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
        throw new BusinessException(400, "非法关联表名");
    }
    String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
    String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
    String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
    // 无关键字是「列表页翻译 ID 为名称」，要一次拉够；有关键字是下拉搜索，20 条足够
    int limit = like == null ? 500 : 20;
    String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
            + " ORDER BY id DESC LIMIT " + limit;
    try {
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(sql)
                : jdbcTemplate.queryForList(sql, like));
    } catch (Exception e) {
        // 关联表没有 deleted 列（如关联表）时降级为不带软删条件
        String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(fallback)
                : jdbcTemplate.queryForList(fallback, like));
    }
}

@Operation(summary = "导出用量统计 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ModelUsagePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<ModelUsage> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(ModelUsage::getId);
    List<ModelUsage> rows = modelUsageService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("用量统计");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("模型端点");
        header.createCell(1).setCellValue("智能体成员");
        header.createCell(2).setCellValue("请求次数");
        header.createCell(3).setCellValue("输入令牌");
        header.createCell(4).setCellValue("输出令牌");
        header.createCell(5).setCellValue("总费用");
        header.createCell(6).setCellValue("统计日期");
        int rowIndex = 1;
        for (ModelUsage e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getEndpointId()));
            row.createCell(1).setCellValue(cellNum(e.getMemberId()));
            row.createCell(2).setCellValue(cellNum(e.getRequestCount()));
            row.createCell(3).setCellValue(cellNum(e.getInputTokens()));
            row.createCell(4).setCellValue(cellNum(e.getOutputTokens()));
            row.createCell(5).setCellValue(cellNum(e.getTotalCost()));
            row.createCell(6).setCellValue(cellText(e.getStatDate()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("用量统计.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询用量统计")
@GetMapping("/{id}")
public Result<ModelUsageVO> getById(@PathVariable("id") Long id) {
    ModelUsage entity = modelUsageService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ModelUsageVO vo = new ModelUsageVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增用量统计")
@Log(title = "用量统计", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody ModelUsageSaveDTO dto) {
    ModelUsage entity = new ModelUsage();
    BeanUtils.copyProperties(dto, entity);
    modelUsageService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改用量统计")
@Log(title = "用量统计", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody ModelUsageSaveDTO dto) {
    ModelUsage entity = new ModelUsage();
    BeanUtils.copyProperties(dto, entity);
    modelUsageService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除用量统计")
@Log(title = "用量统计", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    modelUsageService.removeById(id);
    return Result.ok();
}
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}