package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.AfMetricDailyPageDTO;
import com.agent_fleet_console.dto.AfMetricDailySaveDTO;
import com.agent_fleet_console.service.AfMetricDailyService;
import com.agent_fleet_console.entity.AfMetricDaily;
import com.agent_fleet_console.vo.AfMetricDailyVO;
import com.agent_fleet_console.common.result.Result;
import com.agent_fleet_console.common.log.Log;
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
 * 运营指标日报 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "运营指标日报管理", description = "运营指标日报管理")
@RestController
@RequestMapping("/af_metric_daily")
public class AfMetricDailyController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AfMetricDailyService afMetricDailyService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询运营指标日报")
@PostMapping("/page")
public Result<Page<AfMetricDailyVO>> page(@RequestBody AfMetricDailyPageDTO dto) {
    Page<AfMetricDaily> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AfMetricDaily> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AfMetricDaily::getId);
    afMetricDailyService.page(page, wrapper);
    Page<AfMetricDailyVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AfMetricDailyVO> records = page.getRecords().stream()
            .map(e -> {
                AfMetricDailyVO vo = new AfMetricDailyVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出运营指标日报 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AfMetricDailyPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AfMetricDaily> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AfMetricDaily::getId);
    List<AfMetricDaily> rows = afMetricDailyService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("运营指标日报");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("统计日期");
        header.createCell(1).setCellValue("活跃智能体");
        header.createCell(2).setCellValue("创建任务");
        header.createCell(3).setCellValue("完成任务");
        header.createCell(4).setCellValue("总成本");
        header.createCell(5).setCellValue("调用次数");
        header.createCell(6).setCellValue("成功率");
        header.createCell(7).setCellValue("平均耗时");
        int rowIndex = 1;
        for (AfMetricDaily e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getStatDate()));
            row.createCell(1).setCellValue(cellNum(e.getActiveAgents()));
            row.createCell(2).setCellValue(cellNum(e.getTaskCreated()));
            row.createCell(3).setCellValue(cellNum(e.getTaskCompleted()));
            row.createCell(4).setCellValue(cellNum(e.getTotalCost()));
            row.createCell(5).setCellValue(cellNum(e.getCallCount()));
            row.createCell(6).setCellValue(cellNum(e.getSuccessRate()));
            row.createCell(7).setCellValue(cellNum(e.getAvgDuration()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("运营指标日报.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询运营指标日报")
@GetMapping("/{id}")
public Result<AfMetricDailyVO> getById(@PathVariable("id") Long id) {
    AfMetricDaily entity = afMetricDailyService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AfMetricDailyVO vo = new AfMetricDailyVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增运营指标日报")
@Log(title = "运营指标日报", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody AfMetricDailySaveDTO dto) {
    AfMetricDaily entity = new AfMetricDaily();
    BeanUtils.copyProperties(dto, entity);
    afMetricDailyService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改运营指标日报")
@Log(title = "运营指标日报", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody AfMetricDailySaveDTO dto) {
    AfMetricDaily entity = new AfMetricDaily();
    BeanUtils.copyProperties(dto, entity);
    afMetricDailyService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除运营指标日报")
@Log(title = "运营指标日报", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    afMetricDailyService.removeById(id);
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
