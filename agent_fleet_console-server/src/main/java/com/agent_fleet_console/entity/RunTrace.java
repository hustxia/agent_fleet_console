package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 执行轨迹
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("run_trace")
public class RunTrace extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 运行会话
     */
    private Long sessionId;

    /**
     * 轨迹编号
     */
    private String traceNo;

    /**
     * 跨度名称
     */
    private String spanName;

    /**
     * 跨度类型
     */
    private String spanType;

    /**
     * 父跨度
     */
    private String parentSpan;

    /**
     * 耗时毫秒
     */
    private Integer durationMs;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 开始时间
     */
    private LocalDateTime startedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}