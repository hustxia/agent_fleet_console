package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 合规检查保存 DTO（新增/修改）
 */
@Data
public class ComplianceCheckSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "检查编码长度不能超过64")
    private String checkCode;
    @Size(max = 128, message = "检查名称长度不能超过128")
    private String checkName;
    @Size(max = 32, message = "检查类型长度不能超过32")
    private String checkType;
    @Size(max = 64, message = "检查对象长度不能超过64")
    private String targetType;
    private Integer status;
    @Size(max = 16, message = "风险等级长度不能超过16")
    private String riskLevel;
    @Size(max = 512, message = "发现的问题长度不能超过512")
    private String finding;
    private LocalDateTime checkedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}