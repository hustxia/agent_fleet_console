package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批步骤
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_step")
public class ApprovalStep extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 审批请求
     */
    private Long requestId;

    /**
     * 步骤序号
     */
    private Integer stepNo;

    /**
     * 步骤名称
     */
    private String stepName;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 审批动作
     */
    private String action;

    /**
     * 审批意见
     */
    private String comment;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 处理时间
     */
    private LocalDateTime actedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}