package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工作流运行保存 DTO（新增/修改）
 */
@Data
public class WorkflowRunSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long flowId;
    @Size(max = 64, message = "运行编号长度不能超过64")
    private String runNo;
    private Integer status;
    @Size(max = 32, message = "触发方式长度不能超过32")
    private String triggerType;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Integer durationSec;
    @Size(max = 512, message = "错误信息长度不能超过512")
    private String errorMessage;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}