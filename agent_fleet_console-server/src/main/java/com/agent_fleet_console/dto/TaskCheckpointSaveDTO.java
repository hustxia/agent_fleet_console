package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 任务检查点保存 DTO（新增/修改）
 */
@Data
public class TaskCheckpointSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long taskId;
    @Size(max = 128, message = "检查点名称长度不能超过128")
    private String checkpointName;
    @Size(max = 32, message = "检查点类型长度不能超过32")
    private String checkpointType;
    private Integer status;
    @Size(max = 512, message = "检查结果长度不能超过512")
    private String result;
    private LocalDateTime checkedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}