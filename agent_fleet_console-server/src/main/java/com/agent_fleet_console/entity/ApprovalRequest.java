package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_request")
public class ApprovalRequest extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 请求编号
     */
    private String requestNo;

    /**
     * 审批流程
     */
    private Long flowId;

    /**
     * 请求标题
     */
    private String title;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 申请金额
     */
    private BigDecimal amount;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 当前节点
     */
    private String currentNode;

    /**
     * 提交时间
     */
    private LocalDateTime submittedAt;

    /**
     * 完成时间
     */
    private LocalDateTime finishedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}