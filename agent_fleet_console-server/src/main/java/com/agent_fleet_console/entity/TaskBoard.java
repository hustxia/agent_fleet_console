package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务看板
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_board")
public class TaskBoard extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 看板编码
     */
    private String boardCode;

    /**
     * 看板名称
     */
    private String boardName;

    /**
     * 所属舰队
     */
    private Long fleetId;

    /**
     * 看板描述
     */
    private String description;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 任务数
     */
    private Integer taskCount;

    /**
     * 负责人
     */
    private String owner;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}