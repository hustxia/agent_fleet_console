package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ToolRegistry 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_tool_registry:*）。
 */
@Component
public class ToolRegistryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /tool_registry/page", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/tree", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/options", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/bind-values", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/{id}", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/{id}/with-children", "agent_fleet_console_tool_registry:list");
        m.put("POST /tool_registry/export", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/import-template", "agent_fleet_console_tool_registry:list");
        m.put("GET /tool_registry/import/failed", "agent_fleet_console_tool_registry:list");
        m.put("POST /tool_registry", "agent_fleet_console_tool_registry:add");
        m.put("PUT /tool_registry", "agent_fleet_console_tool_registry:edit");
        m.put("POST /tool_registry/import", "agent_fleet_console_tool_registry:add");
        m.put("POST /tool_registry/save-with-children", "agent_fleet_console_tool_registry:edit");
        m.put("DELETE /tool_registry/{id}", "agent_fleet_console_tool_registry:remove");
        return m;
    }
}
