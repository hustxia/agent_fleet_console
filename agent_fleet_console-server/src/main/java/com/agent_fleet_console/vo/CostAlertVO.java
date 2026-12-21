package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 成本告警 VO
 */
@Data
public class CostAlertVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long planId;
    private String alertType;
    private BigDecimal threshold;
    private BigDecimal currentValue;
    private String alertLevel;
    private Integer status;
    private LocalDateTime triggeredAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}