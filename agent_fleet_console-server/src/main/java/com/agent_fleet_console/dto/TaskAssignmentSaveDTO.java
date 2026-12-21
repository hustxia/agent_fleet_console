package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 任务分派保存 DTO（新增/修改）
 */
@Data
public class TaskAssignmentSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long taskId;
    private Long memberId;
    @Size(max = 32, message = "分派方式长度不能超过32")
    private String assignType;
    private Integer status;
    private LocalDateTime assignedAt;
    private LocalDateTime acceptAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}