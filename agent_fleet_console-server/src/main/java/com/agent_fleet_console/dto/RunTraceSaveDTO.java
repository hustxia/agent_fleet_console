package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 执行轨迹保存 DTO（新增/修改）
 */
@Data
public class RunTraceSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long sessionId;
    @Size(max = 64, message = "轨迹编号长度不能超过64")
    private String traceNo;
    @Size(max = 128, message = "跨度名称长度不能超过128")
    private String spanName;
    @Size(max = 32, message = "跨度类型长度不能超过32")
    private String spanType;
    @Size(max = 64, message = "父跨度长度不能超过64")
    private String parentSpan;
    private Integer durationMs;
    private Integer status;
    private LocalDateTime startedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}