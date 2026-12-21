package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TeamInvitation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_team_invitation:*）。
 */
@Component
public class TeamInvitationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /team_invitation/page", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/tree", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/options", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/bind-values", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/{id}", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/{id}/with-children", "agent_fleet_console_team_invitation:list");
        m.put("POST /team_invitation/export", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/import-template", "agent_fleet_console_team_invitation:list");
        m.put("GET /team_invitation/import/failed", "agent_fleet_console_team_invitation:list");
        m.put("POST /team_invitation", "agent_fleet_console_team_invitation:add");
        m.put("PUT /team_invitation", "agent_fleet_console_team_invitation:edit");
        m.put("POST /team_invitation/import", "agent_fleet_console_team_invitation:add");
        m.put("POST /team_invitation/save-with-children", "agent_fleet_console_team_invitation:edit");
        m.put("DELETE /team_invitation/{id}", "agent_fleet_console_team_invitation:remove");
        return m;
    }
}
