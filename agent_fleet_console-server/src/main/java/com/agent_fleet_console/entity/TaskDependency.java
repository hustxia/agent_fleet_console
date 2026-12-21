package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务依赖
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_dependency")
public class TaskDependency extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 当前任务
     */
    private Long taskId;

    /**
     * 依赖任务
     */
    private Long dependsOnId;

    /**
     * 依赖类型
     */
    private String depType;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}