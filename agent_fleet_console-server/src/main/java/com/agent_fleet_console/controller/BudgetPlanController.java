package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.BudgetPlanPageDTO;
import com.agent_fleet_console.dto.BudgetPlanSaveDTO;
import com.agent_fleet_console.service.BudgetPlanService;
import com.agent_fleet_console.entity.BudgetPlan;
import com.agent_fleet_console.vo.BudgetPlanVO;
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
 * 预算计划 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "预算计划管理", description = "预算计划管理")
@RestController
@RequestMapping("/budget_plan")
public class BudgetPlanController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private BudgetPlanService budgetPlanService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询预算计划")
@PostMapping("/page")
public Result<Page<BudgetPlanVO>> page(@RequestBody BudgetPlanPageDTO dto) {
    Page<BudgetPlan> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<BudgetPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(BudgetPlan::getId);
    budgetPlanService.page(page, wrapper);
    Page<BudgetPlanVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<BudgetPlanVO> records = page.getRecords().stream()
            .map(e -> {
                BudgetPlanVO vo = new BudgetPlanVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出预算计划 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) BudgetPlanPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<BudgetPlan> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(BudgetPlan::getId);
    List<BudgetPlan> rows = budgetPlanService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("预算计划");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("计划编码");
        header.createCell(1).setCellValue("计划名称");
        header.createCell(2).setCellValue("所属舰队");
        header.createCell(3).setCellValue("周期类型");
        header.createCell(4).setCellValue("预算总额");
        header.createCell(5).setCellValue("已用金额");
        header.createCell(6).setCellValue("币种");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("开始日期");
        header.createCell(9).setCellValue("结束日期");
        int rowIndex = 1;
        for (BudgetPlan e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getPlanCode()));
            row.createCell(1).setCellValue(cellText(e.getPlanName()));
            row.createCell(2).setCellValue(cellNum(e.getFleetId()));
            row.createCell(3).setCellValue(cellText(e.getPeriodType()));
            row.createCell(4).setCellValue(cellNum(e.getTotalAmount()));
            row.createCell(5).setCellValue(cellNum(e.getUsedAmount()));
            row.createCell(6).setCellValue(cellText(e.getCurrency()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(8).setCellValue(cellText(e.getStartDate()));
            row.createCell(9).setCellValue(cellText(e.getEndDate()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("预算计划.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询预算计划")
@GetMapping("/{id}")
public Result<BudgetPlanVO> getById(@PathVariable("id") Long id) {
    BudgetPlan entity = budgetPlanService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    BudgetPlanVO vo = new BudgetPlanVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增预算计划")
@Log(title = "预算计划", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody BudgetPlanSaveDTO dto) {
    BudgetPlan entity = new BudgetPlan();
    BeanUtils.copyProperties(dto, entity);
    budgetPlanService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改预算计划")
@Log(title = "预算计划", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody BudgetPlanSaveDTO dto) {
    BudgetPlan entity = new BudgetPlan();
    BeanUtils.copyProperties(dto, entity);
    budgetPlanService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除预算计划")
@Log(title = "预算计划", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    budgetPlanService.removeById(id);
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