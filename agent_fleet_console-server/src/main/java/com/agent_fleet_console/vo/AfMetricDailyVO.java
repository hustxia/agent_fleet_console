package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 运营指标日报 VO
 */
@Data
public class AfMetricDailyVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private LocalDate statDate;
    private Integer activeAgents;
    private Integer taskCreated;
    private Integer taskCompleted;
    private BigDecimal totalCost;
    private Integer callCount;
    private BigDecimal successRate;
    private Integer avgDuration;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
