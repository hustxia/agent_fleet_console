package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * McpServer 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_mcp_server:*）。
 */
@Component
public class McpServerApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /mcp_server/page", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/tree", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/options", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/bind-values", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/{id}", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/{id}/with-children", "agent_fleet_console_mcp_server:list");
        m.put("POST /mcp_server/export", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/import-template", "agent_fleet_console_mcp_server:list");
        m.put("GET /mcp_server/import/failed", "agent_fleet_console_mcp_server:list");
        m.put("POST /mcp_server", "agent_fleet_console_mcp_server:add");
        m.put("PUT /mcp_server", "agent_fleet_console_mcp_server:edit");
        m.put("POST /mcp_server/import", "agent_fleet_console_mcp_server:add");
        m.put("POST /mcp_server/save-with-children", "agent_fleet_console_mcp_server:edit");
        m.put("DELETE /mcp_server/{id}", "agent_fleet_console_mcp_server:remove");
        return m;
    }
}
