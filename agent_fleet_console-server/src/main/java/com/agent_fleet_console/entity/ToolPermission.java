package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工具权限
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tool_permission")
public class ToolPermission extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工具
     */
    private Long toolId;

    /**
     * 角色
     */
    private Long roleId;

    /**
     * 智能体成员
     */
    private Long memberId;

    /**
     * 权限类型
     */
    private String permissionType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 授权时间
     */
    private LocalDateTime grantedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}