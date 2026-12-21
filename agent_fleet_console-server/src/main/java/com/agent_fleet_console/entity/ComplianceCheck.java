package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合规检查
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("compliance_check")
public class ComplianceCheck extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 检查编码
     */
    private String checkCode;

    /**
     * 检查名称
     */
    private String checkName;

    /**
     * 检查类型
     */
    private String checkType;

    /**
     * 检查对象
     */
    private String targetType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 发现的问题
     */
    private String finding;

    /**
     * 检查时间
     */
    private LocalDateTime checkedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}