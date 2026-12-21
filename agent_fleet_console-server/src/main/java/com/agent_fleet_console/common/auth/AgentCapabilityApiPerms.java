package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentCapability 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_agent_capability:*）。
 */
@Component
public class AgentCapabilityApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_capability/page", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/tree", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/options", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/bind-values", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/{id}", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/{id}/with-children", "agent_fleet_console_agent_capability:list");
        m.put("POST /agent_capability/export", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/import-template", "agent_fleet_console_agent_capability:list");
        m.put("GET /agent_capability/import/failed", "agent_fleet_console_agent_capability:list");
        m.put("POST /agent_capability", "agent_fleet_console_agent_capability:add");
        m.put("PUT /agent_capability", "agent_fleet_console_agent_capability:edit");
        m.put("POST /agent_capability/import", "agent_fleet_console_agent_capability:add");
        m.put("POST /agent_capability/save-with-children", "agent_fleet_console_agent_capability:edit");
        m.put("DELETE /agent_capability/{id}", "agent_fleet_console_agent_capability:remove");
        return m;
    }
}
