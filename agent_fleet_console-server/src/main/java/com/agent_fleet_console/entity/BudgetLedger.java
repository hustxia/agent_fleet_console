package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预算流水
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("budget_ledger")
public class BudgetLedger extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预算计划
     */
    private Long planId;

    /**
     * 流水类型
     */
    private String txnType;

    /**
     * 流水号
     */
    private String txnNo;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 变动后余额
     */
    private BigDecimal balanceAfter;

    /**
     * 关联智能体
     */
    private Long memberId;

    /**
     * 关联任务
     */
    private Long taskId;

    /**
     * 备注
     */
    private String remark;

    /**
     * 交易时间
     */
    private LocalDateTime txnAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}