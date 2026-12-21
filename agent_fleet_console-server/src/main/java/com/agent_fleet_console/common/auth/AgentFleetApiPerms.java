package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentFleet 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_agent_fleet:*）。
 */
@Component
public class AgentFleetApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_fleet/page", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/tree", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/options", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/bind-values", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/{id}", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/{id}/with-children", "agent_fleet_console_agent_fleet:list");
        m.put("POST /agent_fleet/export", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/import-template", "agent_fleet_console_agent_fleet:list");
        m.put("GET /agent_fleet/import/failed", "agent_fleet_console_agent_fleet:list");
        m.put("POST /agent_fleet", "agent_fleet_console_agent_fleet:add");
        m.put("PUT /agent_fleet", "agent_fleet_console_agent_fleet:edit");
        m.put("POST /agent_fleet/import", "agent_fleet_console_agent_fleet:add");
        m.put("POST /agent_fleet/save-with-children", "agent_fleet_console_agent_fleet:edit");
        m.put("DELETE /agent_fleet/{id}", "agent_fleet_console_agent_fleet:remove");
        return m;
    }
}
