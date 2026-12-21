package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 能力声明
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_capability")
public class AgentCapability extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 能力编码
     */
    private String capabilityCode;

    /**
     * 能力名称
     */
    private String capabilityName;

    /**
     * 能力类型
     */
    private String capabilityType;

    /**
     * 能力描述
     */
    private String description;

    /**
     * 能力等级
     */
    private Integer level;

    /**
     * 是否启用
     */
    private Integer enabled;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}