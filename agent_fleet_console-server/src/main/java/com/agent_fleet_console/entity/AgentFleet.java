package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体舰队
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_fleet")
public class AgentFleet extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 舰队编码
     */
    private String fleetCode;

    /**
     * 舰队名称
     */
    private String fleetName;

    /**
     * 负责人
     */
    private String owner;

    /**
     * 舰队描述
     */
    private String description;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 成员数
     */
    private Integer agentCount;

    /**
     * 预算上限
     */
    private BigDecimal budgetLimit;

    /**
     * 时区
     */
    private String timezone;

    /**
     * 创建时间
     */
    private LocalDateTime establishedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}