package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审批决策保存 DTO（新增/修改）
 */
@Data
public class ApprovalDecisionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long requestId;
    private Long stepId;
    @Size(max = 32, message = "决策结果长度不能超过32")
    private String decision;
    @Size(max = 512, message = "决策理由长度不能超过512")
    private String reason;
    @Size(max = 64, message = "决策人长度不能超过64")
    private String decidedBy;
    private LocalDateTime decidedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}