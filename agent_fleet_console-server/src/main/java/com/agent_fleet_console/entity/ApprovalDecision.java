package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批决策
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_decision")
public class ApprovalDecision extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 审批请求
     */
    private Long requestId;

    /**
     * 审批步骤
     */
    private Long stepId;

    /**
     * 决策结果
     */
    private String decision;

    /**
     * 决策理由
     */
    private String reason;

    /**
     * 决策人
     */
    private String decidedBy;

    /**
     * 决策时间
     */
    private LocalDateTime decidedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}