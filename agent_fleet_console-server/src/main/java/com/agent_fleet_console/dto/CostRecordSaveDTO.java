package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 成本记录保存 DTO（新增/修改）
 */
@Data
public class CostRecordSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long memberId;
    private Long taskId;
    private Long modelId;
    @Size(max = 32, message = "成本类型长度不能超过32")
    private String costType;
    private Integer inputTokens;
    private Integer outputTokens;
    private BigDecimal unitPrice;
    private BigDecimal amount;
    private LocalDateTime costAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}