package com.agent_fleet_console.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 团队空间保存 DTO（新增/修改）
 */
@Data
public class TeamSpaceSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "空间编码长度不能超过64")
    private String spaceCode;
    @Size(max = 128, message = "空间名称长度不能超过128")
    private String spaceName;
    @Size(max = 64, message = "空间负责人长度不能超过64")
    private String owner;
    @Size(max = 512, message = "空间描述长度不能超过512")
    private String description;
    private Integer status;
    private Integer memberCount;
    private BigDecimal quotaLimit;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}