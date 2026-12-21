package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用量统计
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("model_usage")
public class ModelUsage extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模型端点
     */
    private Long endpointId;

    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 请求次数
     */
    private Integer requestCount;

    /**
     * 输入令牌
     */
    private Long inputTokens;

    /**
     * 输出令牌
     */
    private Long outputTokens;

    /**
     * 总费用
     */
    private BigDecimal totalCost;

    /**
     * 统计日期
     */
    private LocalDate statDate;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}