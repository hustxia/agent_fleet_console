package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成本记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cost_record")
public class CostRecord extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 关联任务
     */
    private Long taskId;

    /**
     * 模型端点
     */
    private Long modelId;

    /**
     * 成本类型
     */
    private String costType;

    /**
     * 输入令牌
     */
    private Integer inputTokens;

    /**
     * 输出令牌
     */
    private Integer outputTokens;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 发生时间
     */
    private LocalDateTime costAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}