package com.agent_fleet_console.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 告警规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("af_alert_rule")
public class AfAlertRule extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 规则编码
     */
    private String ruleCode;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 指标类型
     */
    private String metricType;

    /**
     * 比较符
     */
    private String operator;

    /**
     * 阈值
     */
    private BigDecimal threshold;

    /**
     * 告警级别
     */
    private String alertLevel;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 通知渠道
     */
    private String channel;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
