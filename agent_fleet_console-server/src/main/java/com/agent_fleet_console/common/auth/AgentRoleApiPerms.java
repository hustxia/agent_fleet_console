package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentRole 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_agent_role:*）。
 */
@Component
public class AgentRoleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_role/page", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/tree", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/options", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/bind-values", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/{id}", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/{id}/with-children", "agent_fleet_console_agent_role:list");
        m.put("POST /agent_role/export", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/import-template", "agent_fleet_console_agent_role:list");
        m.put("GET /agent_role/import/failed", "agent_fleet_console_agent_role:list");
        m.put("POST /agent_role", "agent_fleet_console_agent_role:add");
        m.put("PUT /agent_role", "agent_fleet_console_agent_role:edit");
        m.put("POST /agent_role/import", "agent_fleet_console_agent_role:add");
        m.put("POST /agent_role/save-with-children", "agent_fleet_console_agent_role:edit");
        m.put("DELETE /agent_role/{id}", "agent_fleet_console_agent_role:remove");
        return m;
    }
}
