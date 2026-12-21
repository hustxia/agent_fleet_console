package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 团队邀请保存 DTO（新增/修改）
 */
@Data
public class TeamInvitationSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long spaceId;
    @Size(max = 64, message = "邀请码长度不能超过64")
    private String inviteCode;
    @Size(max = 128, message = "邮箱长度不能超过128")
    private String email;
    @Size(max = 32, message = "角色长度不能超过32")
    private String role;
    private Integer status;
    private LocalDateTime expireAt;
    private LocalDateTime invitedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}