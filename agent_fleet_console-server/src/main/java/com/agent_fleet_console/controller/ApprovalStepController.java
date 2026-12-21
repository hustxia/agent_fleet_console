package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.ApprovalStepPageDTO;
import com.agent_fleet_console.dto.ApprovalStepSaveDTO;
import com.agent_fleet_console.service.ApprovalStepService;
import com.agent_fleet_console.entity.ApprovalStep;
import com.agent_fleet_console.vo.ApprovalStepVO;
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
 * 审批步骤 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "审批步骤管理", description = "审批步骤管理")
@RestController
@RequestMapping("/approval_step")
public class ApprovalStepController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ApprovalStepService approvalStepService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询审批步骤")
@PostMapping("/page")
public Result<Page<ApprovalStepVO>> page(@RequestBody ApprovalStepPageDTO dto) {
    Page<ApprovalStep> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<ApprovalStep> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ApprovalStep::getId);
    approvalStepService.page(page, wrapper);
    Page<ApprovalStepVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ApprovalStepVO> records = page.getRecords().stream()
            .map(e -> {
                ApprovalStepVO vo = new ApprovalStepVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出审批步骤 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ApprovalStepPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<ApprovalStep> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(ApprovalStep::getId);
    List<ApprovalStep> rows = approvalStepService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("审批步骤");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("审批请求");
        header.createCell(1).setCellValue("步骤序号");
        header.createCell(2).setCellValue("步骤名称");
        header.createCell(3).setCellValue("审批人");
        header.createCell(4).setCellValue("审批动作");
        header.createCell(5).setCellValue("审批意见");
        header.createCell(6).setCellValue("状态");
        header.createCell(7).setCellValue("处理时间");
        int rowIndex = 1;
        for (ApprovalStep e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getRequestId()));
            row.createCell(1).setCellValue(cellNum(e.getStepNo()));
            row.createCell(2).setCellValue(cellText(e.getStepName()));
            row.createCell(3).setCellValue(cellText(e.getApprover()));
            row.createCell(4).setCellValue(cellText(e.getAction()));
            row.createCell(5).setCellValue(cellText(e.getComment()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(6).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(7).setCellValue(cellText(e.getActedAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("审批步骤.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询审批步骤")
@GetMapping("/{id}")
public Result<ApprovalStepVO> getById(@PathVariable("id") Long id) {
    ApprovalStep entity = approvalStepService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ApprovalStepVO vo = new ApprovalStepVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增审批步骤")
@Log(title = "审批步骤", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody ApprovalStepSaveDTO dto) {
    ApprovalStep entity = new ApprovalStep();
    BeanUtils.copyProperties(dto, entity);
    approvalStepService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改审批步骤")
@Log(title = "审批步骤", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody ApprovalStepSaveDTO dto) {
    ApprovalStep entity = new ApprovalStep();
    BeanUtils.copyProperties(dto, entity);
    approvalStepService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除审批步骤")
@Log(title = "审批步骤", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    approvalStepService.removeById(id);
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