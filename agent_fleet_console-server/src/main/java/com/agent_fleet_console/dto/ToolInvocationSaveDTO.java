package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工具调用保存 DTO（新增/修改）
 */
@Data
public class ToolInvocationSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long toolId;
    private Long memberId;
    private Long taskId;
    private Long sessionId;
    private String params;
    private Integer resultStatus;
    private Integer durationMs;
    private LocalDateTime invokedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}