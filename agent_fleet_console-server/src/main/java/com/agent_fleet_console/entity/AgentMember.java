package com.agent_fleet_console.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体成员
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_member")
public class AgentMember extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属舰队
     */
    private Long fleetId;

    /**
     * 智能体编码
     */
    private String agentCode;

    /**
     * 智能体名称
     */
    private String agentName;

    /**
     * 智能体类型
     */
    private String agentType;

    /**
     * 角色
     */
    private Long roleId;

    /**
     * 主模型
     */
    private Long modelId;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 小时费率
     */
    private BigDecimal hourlyRate;

    /**
     * 最大令牌数
     */
    private Integer maxTokens;

    /**
     * 最后活跃时间
     */
    private LocalDateTime lastActiveAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}