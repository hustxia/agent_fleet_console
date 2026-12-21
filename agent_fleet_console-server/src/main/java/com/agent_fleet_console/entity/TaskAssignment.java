package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务分派
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_assignment")
public class TaskAssignment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务
     */
    private Long taskId;

    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 分派方式
     */
    private String assignType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 分派时间
     */
    private LocalDateTime assignedAt;

    /**
     * 接受时间
     */
    private LocalDateTime acceptAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}