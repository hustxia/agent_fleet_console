package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 运行日志
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("run_log")
public class RunLog extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 运行会话
     */
    private Long sessionId;

    /**
     * 日志级别
     */
    private String logLevel;

    /**
     * 日志类型
     */
    private String logType;

    /**
     * 日志内容
     */
    private String message;

    /**
     * 来源
     */
    private String source;

    /**
     * 记录时间
     */
    private LocalDateTime loggedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}