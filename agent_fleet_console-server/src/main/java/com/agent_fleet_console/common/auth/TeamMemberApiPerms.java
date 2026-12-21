package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TeamMember 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_team_member:*）。
 */
@Component
public class TeamMemberApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /team_member/page", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/tree", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/options", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/bind-values", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/{id}", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/{id}/with-children", "agent_fleet_console_team_member:list");
        m.put("POST /team_member/export", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/import-template", "agent_fleet_console_team_member:list");
        m.put("GET /team_member/import/failed", "agent_fleet_console_team_member:list");
        m.put("POST /team_member", "agent_fleet_console_team_member:add");
        m.put("PUT /team_member", "agent_fleet_console_team_member:edit");
        m.put("POST /team_member/import", "agent_fleet_console_team_member:add");
        m.put("POST /team_member/save-with-children", "agent_fleet_console_team_member:edit");
        m.put("DELETE /team_member/{id}", "agent_fleet_console_team_member:remove");
        return m;
    }
}
