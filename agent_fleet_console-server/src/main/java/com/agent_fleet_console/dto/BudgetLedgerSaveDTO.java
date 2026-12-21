package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 预算流水保存 DTO（新增/修改）
 */
@Data
public class BudgetLedgerSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long planId;
    @Size(max = 32, message = "流水类型长度不能超过32")
    private String txnType;
    @Size(max = 64, message = "流水号长度不能超过64")
    private String txnNo;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    private Long memberId;
    private Long taskId;
    @Size(max = 256, message = "备注长度不能超过256")
    private String remark;
    private LocalDateTime txnAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}