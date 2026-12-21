package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TeamSpace 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_team_space:*）。
 */
@Component
public class TeamSpaceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /team_space/page", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/tree", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/options", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/bind-values", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/{id}", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/{id}/with-children", "agent_fleet_console_team_space:list");
        m.put("POST /team_space/export", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/import-template", "agent_fleet_console_team_space:list");
        m.put("GET /team_space/import/failed", "agent_fleet_console_team_space:list");
        m.put("POST /team_space", "agent_fleet_console_team_space:add");
        m.put("PUT /team_space", "agent_fleet_console_team_space:edit");
        m.put("POST /team_space/import", "agent_fleet_console_team_space:add");
        m.put("POST /team_space/save-with-children", "agent_fleet_console_team_space:edit");
        m.put("DELETE /team_space/{id}", "agent_fleet_console_team_space:remove");
        return m;
    }
}
