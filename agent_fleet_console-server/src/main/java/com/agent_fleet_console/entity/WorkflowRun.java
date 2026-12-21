package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工作流运行
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("workflow_run")
public class WorkflowRun extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工作流
     */
    private Long flowId;

    /**
     * 运行编号
     */
    private String runNo;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 触发方式
     */
    private String triggerType;

    /**
     * 开始时间
     */
    private LocalDateTime startAt;

    /**
     * 结束时间
     */
    private LocalDateTime endAt;

    /**
     * 持续秒数
     */
    private Integer durationSec;

    /**
     * 错误信息
     */
    private String errorMessage;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}