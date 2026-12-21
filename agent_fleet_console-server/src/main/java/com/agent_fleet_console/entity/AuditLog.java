package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审计日志
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("audit_log")
public class AuditLog extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 日志类型
     */
    private String logType;

    /**
     * 操作人
     */
    private String operator;

    /**
     * 目标类型
     */
    private String targetType;

    /**
     * 目标ID
     */
    private Long targetId;

    /**
     * 操作动作
     */
    private String action;

    /**
     * 操作详情
     */
    private String detail;

    /**
     * IP地址
     */
    private String ip;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 操作时间
     */
    private LocalDateTime operatedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}