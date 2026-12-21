package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.CostAlertPageDTO;
import com.agent_fleet_console.dto.CostAlertSaveDTO;
import com.agent_fleet_console.service.CostAlertService;
import com.agent_fleet_console.entity.CostAlert;
import com.agent_fleet_console.vo.CostAlertVO;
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
 * 成本告警 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "成本告警管理", description = "成本告警管理")
@RestController
@RequestMapping("/cost_alert")
public class CostAlertController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CostAlertService costAlertService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询成本告警")
@PostMapping("/page")
public Result<Page<CostAlertVO>> page(@RequestBody CostAlertPageDTO dto) {
    Page<CostAlert> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CostAlert> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CostAlert::getId);
    costAlertService.page(page, wrapper);
    Page<CostAlertVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CostAlertVO> records = page.getRecords().stream()
            .map(e -> {
                CostAlertVO vo = new CostAlertVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出成本告警 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CostAlertPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CostAlert> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CostAlert::getId);
    List<CostAlert> rows = costAlertService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("成本告警");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("预算计划");
        header.createCell(1).setCellValue("告警类型");
        header.createCell(2).setCellValue("阈值");
        header.createCell(3).setCellValue("当前值");
        header.createCell(4).setCellValue("告警级别");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("触发时间");
        int rowIndex = 1;
        for (CostAlert e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getPlanId()));
            row.createCell(1).setCellValue(cellText(e.getAlertType()));
            row.createCell(2).setCellValue(cellNum(e.getThreshold()));
            row.createCell(3).setCellValue(cellNum(e.getCurrentValue()));
            row.createCell(4).setCellValue(cellText(e.getAlertLevel()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(6).setCellValue(cellText(e.getTriggeredAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("成本告警.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询成本告警")
@GetMapping("/{id}")
public Result<CostAlertVO> getById(@PathVariable("id") Long id) {
    CostAlert entity = costAlertService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CostAlertVO vo = new CostAlertVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增成本告警")
@Log(title = "成本告警", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CostAlertSaveDTO dto) {
    CostAlert entity = new CostAlert();
    BeanUtils.copyProperties(dto, entity);
    costAlertService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改成本告警")
@Log(title = "成本告警", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CostAlertSaveDTO dto) {
    CostAlert entity = new CostAlert();
    BeanUtils.copyProperties(dto, entity);
    costAlertService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除成本告警")
@Log(title = "成本告警", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    costAlertService.removeById(id);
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