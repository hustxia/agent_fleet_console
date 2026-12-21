package com.agent_fleet_console.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工具注册表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tool_registry")
public class ToolRegistry extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工具编码
     */
    private String toolCode;

    /**
     * 工具名称
     */
    private String toolName;

    /**
     * 工具类型
     */
    private String toolType;

    /**
     * 工具描述
     */
    private String description;

    /**
     * 调用地址
     */
    private String endpoint;

    /**
     * 鉴权方式
     */
    private String authType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 版本
     */
    private String version;

    /**
     * 维护人
     */
    private String owner;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}