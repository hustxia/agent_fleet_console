package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成本告警
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cost_alert")
public class CostAlert extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预算计划
     */
    private Long planId;

    /**
     * 告警类型
     */
    private String alertType;

    /**
     * 阈值
     */
    private BigDecimal threshold;

    /**
     * 当前值
     */
    private BigDecimal currentValue;

    /**
     * 告警级别
     */
    private String alertLevel;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 触发时间
     */
    private LocalDateTime triggeredAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}