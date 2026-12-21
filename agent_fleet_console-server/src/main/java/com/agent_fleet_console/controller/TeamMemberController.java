package com.agent_fleet_console.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_fleet_console.dto.TeamMemberPageDTO;
import com.agent_fleet_console.dto.TeamMemberSaveDTO;
import com.agent_fleet_console.service.TeamMemberService;
import com.agent_fleet_console.entity.TeamMember;
import com.agent_fleet_console.vo.TeamMemberVO;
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
 * 团队成员 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "团队成员管理", description = "团队成员管理")
@RestController
@RequestMapping("/team_member")
public class TeamMemberController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private TeamMemberService teamMemberService;
    @Autowired
    private com.agent_fleet_console.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询团队成员")
@PostMapping("/page")
public Result<Page<TeamMemberVO>> page(@RequestBody TeamMemberPageDTO dto) {
    Page<TeamMember> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<TeamMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TeamMember::getId);
    teamMemberService.page(page, wrapper);
    Page<TeamMemberVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<TeamMemberVO> records = page.getRecords().stream()
            .map(e -> {
                TeamMemberVO vo = new TeamMemberVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出团队成员 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) TeamMemberPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<TeamMember> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(TeamMember::getId);
    List<TeamMember> rows = teamMemberService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("团队成员");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("所属空间");
        header.createCell(1).setCellValue("用户名称");
        header.createCell(2).setCellValue("用户类型");
        header.createCell(3).setCellValue("角色");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("加入时间");
        header.createCell(6).setCellValue("最后登录时间");
        int rowIndex = 1;
        for (TeamMember e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getSpaceId()));
            row.createCell(1).setCellValue(cellText(e.getUserName()));
            row.createCell(2).setCellValue(cellText(e.getUserType()));
            row.createCell(3).setCellValue(cellText(e.getRole()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getJoinedAt()));
            row.createCell(6).setCellValue(cellText(e.getLastLoginAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("团队成员.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询团队成员")
@GetMapping("/{id}")
public Result<TeamMemberVO> getById(@PathVariable("id") Long id) {
    TeamMember entity = teamMemberService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    TeamMemberVO vo = new TeamMemberVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增团队成员")
@Log(title = "团队成员", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody TeamMemberSaveDTO dto) {
    TeamMember entity = new TeamMember();
    BeanUtils.copyProperties(dto, entity);
    teamMemberService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改团队成员")
@Log(title = "团队成员", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody TeamMemberSaveDTO dto) {
    TeamMember entity = new TeamMember();
    BeanUtils.copyProperties(dto, entity);
    teamMemberService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除团队成员")
@Log(title = "团队成员", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    teamMemberService.removeById(id);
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