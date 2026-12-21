package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批流程
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_flow")
public class ApprovalFlow extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 流程编码
     */
    private String flowCode;

    /**
     * 流程名称
     */
    private String flowName;

    /**
     * 流程类型
     */
    private String flowType;

    /**
     * 流程说明
     */
    private String description;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 节点数
     */
    private Integer nodeCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}