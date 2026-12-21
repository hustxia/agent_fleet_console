package com.agent_fleet_console.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 团队空间
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("team_space")
public class TeamSpace extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 空间编码
     */
    private String spaceCode;

    /**
     * 空间名称
     */
    private String spaceName;

    /**
     * 空间负责人
     */
    private String owner;

    /**
     * 空间描述
     */
    private String description;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 成员数
     */
    private Integer memberCount;

    /**
     * 配额上限
     */
    private BigDecimal quotaLimit;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}