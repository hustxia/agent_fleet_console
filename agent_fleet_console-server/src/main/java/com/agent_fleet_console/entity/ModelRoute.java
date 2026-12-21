package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 路由规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("model_route")
public class ModelRoute extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 路由编码
     */
    private String routeCode;

    /**
     * 路由名称
     */
    private String routeName;

    /**
     * 匹配类型
     */
    private String matchType;

    /**
     * 匹配值
     */
    private String matchValue;

    /**
     * 主端点
     */
    private Long primaryEndpoint;

    /**
     * 备用端点
     */
    private Long fallbackEndpoint;

    /**
     * 路由策略
     */
    private String strategy;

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