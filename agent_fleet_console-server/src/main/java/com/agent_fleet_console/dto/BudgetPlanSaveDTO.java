package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 预算计划保存 DTO（新增/修改）
 */
@Data
public class BudgetPlanSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "计划编码长度不能超过64")
    private String planCode;
    @Size(max = 128, message = "计划名称长度不能超过128")
    private String planName;
    private Long fleetId;
    @Size(max = 32, message = "周期类型长度不能超过32")
    private String periodType;
    private BigDecimal totalAmount;
    private BigDecimal usedAmount;
    @Size(max = 16, message = "币种长度不能超过16")
    private String currency;
    private Integer status;
    private LocalDate startDate;
    private LocalDate endDate;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}