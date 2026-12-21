package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预算计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("budget_plan")
public class BudgetPlan extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 计划编码
     */
    private String planCode;

    /**
     * 计划名称
     */
    private String planName;

    /**
     * 所属舰队
     */
    private Long fleetId;

    /**
     * 周期类型
     */
    private String periodType;

    /**
     * 预算总额
     */
    private BigDecimal totalAmount;

    /**
     * 已用金额
     */
    private BigDecimal usedAmount;

    /**
     * 币种
     */
    private String currency;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}