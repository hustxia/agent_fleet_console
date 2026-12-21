package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 运营指标日报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("af_metric_daily")
public class AfMetricDaily extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 活跃智能体
     */
    private Integer activeAgents;

    /**
     * 创建任务
     */
    private Integer taskCreated;

    /**
     * 完成任务
     */
    private Integer taskCompleted;

    /**
     * 总成本
     */
    private BigDecimal totalCost;

    /**
     * 调用次数
     */
    private Integer callCount;

    /**
     * 成功率
     */
    private BigDecimal successRate;

    /**
     * 平均耗时
     */
    private Integer avgDuration;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
