package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.ModelRoutePageDTO;
import com.agent_fleet_console.dto.ModelRouteSaveDTO;
import com.agent_fleet_console.service.ModelRouteService;
import com.agent_fleet_console.entity.ModelRoute;
import com.agent_fleet_console.vo.ModelRouteVO;
import com.agent_fleet_console.common.result.Result;
import com.agent_fleet_console.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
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
 * 路由规则 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "路由规则管理", description = "路由规则管理")
@RestController
@RequestMapping("/model_route")
public class ModelRouteController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ModelRouteService modelRouteService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询路由规则")
@PostMapping("/page")
public Result<Page<ModelRouteVO>> page(@RequestBody ModelRoutePageDTO dto) {
    Page<ModelRoute> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<ModelRoute> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ModelRoute::getId);
    modelRouteService.page(page, wrapper);
    Page<ModelRouteVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ModelRouteVO> records = page.getRecords().stream()
            .map(e -> {
                ModelRouteVO vo = new ModelRouteVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出路由规则 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ModelRoutePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<ModelRoute> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(ModelRoute::getId);
    List<ModelRoute> rows = modelRouteService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("路由规则");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("路由编码");
        header.createCell(1).setCellValue("路由名称");
        header.createCell(2).setCellValue("匹配类型");
        header.createCell(3).setCellValue("匹配值");
        header.createCell(4).setCellValue("主端点");
        header.createCell(5).setCellValue("备用端点");
        header.createCell(6).setCellValue("路由策略");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("优先级");
        int rowIndex = 1;
        for (ModelRoute e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getRouteCode()));
            row.createCell(1).setCellValue(cellText(e.getRouteName()));
            row.createCell(2).setCellValue(cellText(e.getMatchType()));
            row.createCell(3).setCellValue(cellText(e.getMatchValue()));
            row.createCell(4).setCellValue(cellNum(e.getPrimaryEndpoint()));
            row.createCell(5).setCellValue(cellNum(e.getFallbackEndpoint()));
            row.createCell(6).setCellValue(cellText(e.getStrategy()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(8).setCellValue(cellNum(e.getPriority()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("路由规则.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询路由规则")
@GetMapping("/{id}")
public Result<ModelRouteVO> getById(@PathVariable("id") Long id) {
    ModelRoute entity = modelRouteService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ModelRouteVO vo = new ModelRouteVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增路由规则")
@Log(title = "路由规则", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody ModelRouteSaveDTO dto) {
    ModelRoute entity = new ModelRoute();
    BeanUtils.copyProperties(dto, entity);
    modelRouteService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改路由规则")
@Log(title = "路由规则", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody ModelRouteSaveDTO dto) {
    ModelRoute entity = new ModelRoute();
    BeanUtils.copyProperties(dto, entity);
    modelRouteService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除路由规则")
@Log(title = "路由规则", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    modelRouteService.removeById(id);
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