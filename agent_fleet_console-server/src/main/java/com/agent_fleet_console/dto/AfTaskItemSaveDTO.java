package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 任务项保存 DTO（新增/修改）
 */
@Data
public class AfTaskItemSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long boardId;
    @Size(max = 64, message = "任务编码长度不能超过64")
    private String taskCode;
    @Size(max = 256, message = "任务标题长度不能超过256")
    private String title;
    private String description;
    @Size(max = 32, message = "任务类型长度不能超过32")
    private String taskType;
    private Integer priority;
    private Integer status;
    private Long assigneeId;
    private Integer progress;
    private BigDecimal estimateHours;
    private BigDecimal actualHours;
    private LocalDateTime dueAt;
    private LocalDateTime completedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
