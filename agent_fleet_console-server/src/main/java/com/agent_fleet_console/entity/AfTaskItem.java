package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("af_task_item")
public class AfTaskItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属看板
     */
    private Long boardId;

    /**
     * 任务编码
     */
    private String taskCode;

    /**
     * 任务标题
     */
    private String title;

    /**
     * 任务详情
     */
    private String description;

    /**
     * 任务类型
     */
    private String taskType;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 执行智能体
     */
    private Long assigneeId;

    /**
     * 进度百分比
     */
    private Integer progress;

    /**
     * 预估工时
     */
    private BigDecimal estimateHours;

    /**
     * 实际工时
     */
    private BigDecimal actualHours;

    /**
     * 截止时间
     */
    private LocalDateTime dueAt;

    /**
     * 完成时间
     */
    private LocalDateTime completedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
