package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 团队邀请
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("team_invitation")
public class TeamInvitation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属空间
     */
    private Long spaceId;

    /**
     * 邀请码
     */
    private String inviteCode;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 角色
     */
    private String role;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 过期时间
     */
    private LocalDateTime expireAt;

    /**
     * 邀请时间
     */
    private LocalDateTime invitedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}