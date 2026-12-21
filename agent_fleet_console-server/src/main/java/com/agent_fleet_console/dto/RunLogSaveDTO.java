package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 运行日志保存 DTO（新增/修改）
 */
@Data
public class RunLogSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long sessionId;
    @Size(max = 16, message = "日志级别长度不能超过16")
    private String logLevel;
    @Size(max = 32, message = "日志类型长度不能超过32")
    private String logType;
    private String message;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    private LocalDateTime loggedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}