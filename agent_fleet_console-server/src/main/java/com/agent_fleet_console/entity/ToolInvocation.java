package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工具调用
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tool_invocation")
public class ToolInvocation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工具
     */
    private Long toolId;

    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 关联任务
     */
    private Long taskId;

    /**
     * 运行会话
     */
    private Long sessionId;

    /**
     * 调用参数
     */
    private String params;

    /**
     * 调用结果
     */
    private Integer resultStatus;

    /**
     * 耗时毫秒
     */
    private Integer durationMs;

    /**
     * 调用时间
     */
    private LocalDateTime invokedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}