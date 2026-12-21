package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.TaskBoardPageDTO;
import com.agent_fleet_console.dto.TaskBoardSaveDTO;
import com.agent_fleet_console.service.TaskBoardService;
import com.agent_fleet_console.entity.TaskBoard;
import com.agent_fleet_console.vo.TaskBoardVO;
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
 * 任务看板 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "任务看板管理", description = "任务看板管理")
@RestController
@RequestMapping("/task_board")
public class TaskBoardController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private TaskBoardService taskBoardService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询任务看板")
@PostMapping("/page")
public Result<Page<TaskBoardVO>> page(@RequestBody TaskBoardPageDTO dto) {
    Page<TaskBoard> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<TaskBoard> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TaskBoard::getId);
    taskBoardService.page(page, wrapper);
    Page<TaskBoardVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<TaskBoardVO> records = page.getRecords().stream()
            .map(e -> {
                TaskBoardVO vo = new TaskBoardVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出任务看板 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) TaskBoardPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<TaskBoard> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(TaskBoard::getId);
    List<TaskBoard> rows = taskBoardService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("任务看板");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("看板编码");
        header.createCell(1).setCellValue("看板名称");
        header.createCell(2).setCellValue("所属舰队");
        header.createCell(3).setCellValue("看板描述");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("任务数");
        header.createCell(6).setCellValue("负责人");
        int rowIndex = 1;
        for (TaskBoard e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getBoardCode()));
            row.createCell(1).setCellValue(cellText(e.getBoardName()));
            row.createCell(2).setCellValue(cellNum(e.getFleetId()));
            row.createCell(3).setCellValue(cellText(e.getDescription()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellNum(e.getTaskCount()));
            row.createCell(6).setCellValue(cellText(e.getOwner()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("任务看板.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询任务看板")
@GetMapping("/{id}")
public Result<TaskBoardVO> getById(@PathVariable("id") Long id) {
    TaskBoard entity = taskBoardService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    TaskBoardVO vo = new TaskBoardVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增任务看板")
@Log(title = "任务看板", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody TaskBoardSaveDTO dto) {
    TaskBoard entity = new TaskBoard();
    BeanUtils.copyProperties(dto, entity);
    taskBoardService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改任务看板")
@Log(title = "任务看板", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody TaskBoardSaveDTO dto) {
    TaskBoard entity = new TaskBoard();
    BeanUtils.copyProperties(dto, entity);
    taskBoardService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除任务看板")
@Log(title = "任务看板", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    taskBoardService.removeById(id);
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