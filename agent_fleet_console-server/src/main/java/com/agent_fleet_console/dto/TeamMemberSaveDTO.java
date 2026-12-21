package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 团队成员保存 DTO（新增/修改）
 */
@Data
public class TeamMemberSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long spaceId;
    @Size(max = 64, message = "用户名称长度不能超过64")
    private String userName;
    @Size(max = 32, message = "用户类型长度不能超过32")
    private String userType;
    @Size(max = 32, message = "角色长度不能超过32")
    private String role;
    private Integer status;
    private LocalDateTime joinedAt;
    private LocalDateTime lastLoginAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}