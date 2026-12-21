package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务检查点
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_checkpoint")
public class TaskCheckpoint extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务
     */
    private Long taskId;

    /**
     * 检查点名称
     */
    private String checkpointName;

    /**
     * 检查点类型
     */
    private String checkpointType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 检查结果
     */
    private String result;

    /**
     * 检查时间
     */
    private LocalDateTime checkedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}