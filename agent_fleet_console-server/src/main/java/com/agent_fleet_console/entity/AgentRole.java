package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体角色
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_role")
public class AgentRole extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色类型
     */
    private String roleType;

    /**
     * 职责说明
     */
    private String responsibility;

    /**
     * 权限范围
     */
    private String permissionScope;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 优先级
     */
    private Integer priority;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}