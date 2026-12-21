package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审批步骤保存 DTO（新增/修改）
 */
@Data
public class ApprovalStepSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long requestId;
    private Integer stepNo;
    @Size(max = 128, message = "步骤名称长度不能超过128")
    private String stepName;
    @Size(max = 64, message = "审批人长度不能超过64")
    private String approver;
    @Size(max = 32, message = "审批动作长度不能超过32")
    private String action;
    @Size(max = 512, message = "审批意见长度不能超过512")
    private String comment;
    private Integer status;
    private LocalDateTime actedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}