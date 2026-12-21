package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审计日志保存 DTO（新增/修改）
 */
@Data
public class AuditLogSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "日志类型长度不能超过32")
    private String logType;
    @Size(max = 64, message = "操作人长度不能超过64")
    private String operator;
    @Size(max = 64, message = "目标类型长度不能超过64")
    private String targetType;
    private Long targetId;
    @Size(max = 128, message = "操作动作长度不能超过128")
    private String action;
    private String detail;
    @Size(max = 64, message = "IP地址长度不能超过64")
    private String ip;
    private Integer status;
    private LocalDateTime operatedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}