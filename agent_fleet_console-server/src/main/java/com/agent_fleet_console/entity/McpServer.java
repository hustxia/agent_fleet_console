package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * MCP服务器
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("mcp_server")
public class McpServer extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 服务器编码
     */
    private String serverCode;

    /**
     * 服务器名称
     */
    private String serverName;

    /**
     * 服务地址
     */
    private String serverUrl;

    /**
     * 传输类型
     */
    private String transportType;

    /**
     * 工具数量
     */
    private Integer toolCount;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 健康状态
     */
    private String healthStatus;

    /**
     * 最后检查时间
     */
    private LocalDateTime lastCheckAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}