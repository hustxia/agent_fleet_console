package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.ModelProviderPageDTO;
import com.agent_fleet_console.dto.ModelProviderSaveDTO;
import com.agent_fleet_console.service.ModelProviderService;
import com.agent_fleet_console.entity.ModelProvider;
import com.agent_fleet_console.vo.ModelProviderVO;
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
 * 模型供应商 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "模型供应商管理", description = "模型供应商管理")
@RestController
@RequestMapping("/model_provider")
public class ModelProviderController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ModelProviderService modelProviderService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询模型供应商")
@PostMapping("/page")
public Result<Page<ModelProviderVO>> page(@RequestBody ModelProviderPageDTO dto) {
    Page<ModelProvider> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<ModelProvider> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ModelProvider::getId);
    modelProviderService.page(page, wrapper);
    Page<ModelProviderVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ModelProviderVO> records = page.getRecords().stream()
            .map(e -> {
                ModelProviderVO vo = new ModelProviderVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出模型供应商 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ModelProviderPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<ModelProvider> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(ModelProvider::getId);
    List<ModelProvider> rows = modelProviderService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("模型供应商");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("供应商编码");
        header.createCell(1).setCellValue("供应商名称");
        header.createCell(2).setCellValue("供应商类型");
        header.createCell(3).setCellValue("接口地址");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("优先级");
        header.createCell(6).setCellValue("备注");
        int rowIndex = 1;
        for (ModelProvider e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getProviderCode()));
            row.createCell(1).setCellValue(cellText(e.getProviderName()));
            row.createCell(2).setCellValue(cellText(e.getProviderType()));
            row.createCell(3).setCellValue(cellText(e.getApiBase()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellNum(e.getPriority()));
            row.createCell(6).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("模型供应商.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询模型供应商")
@GetMapping("/{id}")
public Result<ModelProviderVO> getById(@PathVariable("id") Long id) {
    ModelProvider entity = modelProviderService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ModelProviderVO vo = new ModelProviderVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增模型供应商")
@Log(title = "模型供应商", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody ModelProviderSaveDTO dto) {
    ModelProvider entity = new ModelProvider();
    BeanUtils.copyProperties(dto, entity);
    modelProviderService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改模型供应商")
@Log(title = "模型供应商", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody ModelProviderSaveDTO dto) {
    ModelProvider entity = new ModelProvider();
    BeanUtils.copyProperties(dto, entity);
    modelProviderService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除模型供应商")
@Log(title = "模型供应商", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    modelProviderService.removeById(id);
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