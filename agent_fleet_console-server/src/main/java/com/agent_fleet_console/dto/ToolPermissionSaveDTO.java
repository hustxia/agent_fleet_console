package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工具权限保存 DTO（新增/修改）
 */
@Data
public class ToolPermissionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long toolId;
    private Long roleId;
    private Long memberId;
    @Size(max = 32, message = "权限类型长度不能超过32")
    private String permissionType;
    private Integer status;
    private LocalDateTime grantedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}