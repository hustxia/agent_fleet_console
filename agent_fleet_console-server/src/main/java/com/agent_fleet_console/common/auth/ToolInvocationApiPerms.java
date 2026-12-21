package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ToolInvocation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_tool_invocation:*）。
 */
@Component
public class ToolInvocationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /tool_invocation/page", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/tree", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/options", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/bind-values", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/{id}", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/{id}/with-children", "agent_fleet_console_tool_invocation:list");
        m.put("POST /tool_invocation/export", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/import-template", "agent_fleet_console_tool_invocation:list");
        m.put("GET /tool_invocation/import/failed", "agent_fleet_console_tool_invocation:list");
        m.put("POST /tool_invocation", "agent_fleet_console_tool_invocation:add");
        m.put("PUT /tool_invocation", "agent_fleet_console_tool_invocation:edit");
        m.put("POST /tool_invocation/import", "agent_fleet_console_tool_invocation:add");
        m.put("POST /tool_invocation/save-with-children", "agent_fleet_console_tool_invocation:edit");
        m.put("DELETE /tool_invocation/{id}", "agent_fleet_console_tool_invocation:remove");
        return m;
    }
}
