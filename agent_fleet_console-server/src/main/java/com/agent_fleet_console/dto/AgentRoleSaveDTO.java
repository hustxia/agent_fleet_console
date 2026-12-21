package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体角色保存 DTO（新增/修改）
 */
@Data
public class AgentRoleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "角色编码长度不能超过64")
    private String roleCode;
    @Size(max = 128, message = "角色名称长度不能超过128")
    private String roleName;
    @Size(max = 32, message = "角色类型长度不能超过32")
    private String roleType;
    @Size(max = 512, message = "职责说明长度不能超过512")
    private String responsibility;
    @Size(max = 256, message = "权限范围长度不能超过256")
    private String permissionScope;
    private Integer status;
    private Integer priority;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}