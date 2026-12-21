package com.agent_fleet_console.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 告警规则保存 DTO（新增/修改）
 */
@Data
public class AfAlertRuleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "规则编码长度不能超过64")
    private String ruleCode;
    @Size(max = 128, message = "规则名称长度不能超过128")
    private String ruleName;
    @Size(max = 32, message = "指标类型长度不能超过32")
    private String metricType;
    @Size(max = 16, message = "比较符长度不能超过16")
    private String operator;
    private BigDecimal threshold;
    @Size(max = 16, message = "告警级别长度不能超过16")
    private String alertLevel;
    private Integer status;
    @Size(max = 64, message = "通知渠道长度不能超过64")
    private String channel;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
