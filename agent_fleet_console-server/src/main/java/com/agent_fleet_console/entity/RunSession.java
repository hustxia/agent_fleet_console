package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 运行会话
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("run_session")
public class RunSession extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 会话编号
     */
    private String sessionNo;

    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 关联任务
     */
    private Long taskId;

    /**
     * 运行环境类型
     */
    private String runtimeType;

    /**
     * 状态
     */
    private Integer status;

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
     * 错误数
     */
    private Integer errorCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}