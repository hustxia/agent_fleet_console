package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 运营指标日报保存 DTO（新增/修改）
 */
@Data
public class AfMetricDailySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private LocalDate statDate;
    private Integer activeAgents;
    private Integer taskCreated;
    private Integer taskCompleted;
    private BigDecimal totalCost;
    private Integer callCount;
    private BigDecimal successRate;
    private Integer avgDuration;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
