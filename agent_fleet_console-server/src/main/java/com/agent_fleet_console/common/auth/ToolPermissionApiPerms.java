package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ToolPermission 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_tool_permission:*）。
 */
@Component
public class ToolPermissionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /tool_permission/page", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/tree", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/options", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/bind-values", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/{id}", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/{id}/with-children", "agent_fleet_console_tool_permission:list");
        m.put("POST /tool_permission/export", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/import-template", "agent_fleet_console_tool_permission:list");
        m.put("GET /tool_permission/import/failed", "agent_fleet_console_tool_permission:list");
        m.put("POST /tool_permission", "agent_fleet_console_tool_permission:add");
        m.put("PUT /tool_permission", "agent_fleet_console_tool_permission:edit");
        m.put("POST /tool_permission/import", "agent_fleet_console_tool_permission:add");
        m.put("POST /tool_permission/save-with-children", "agent_fleet_console_tool_permission:edit");
        m.put("DELETE /tool_permission/{id}", "agent_fleet_console_tool_permission:remove");
        return m;
    }
}
