package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用量统计保存 DTO（新增/修改）
 */
@Data
public class ModelUsageSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long endpointId;
    private Long memberId;
    private Integer requestCount;
    private Long inputTokens;
    private Long outputTokens;
    private BigDecimal totalCost;
    private LocalDate statDate;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}