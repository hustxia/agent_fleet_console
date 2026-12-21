package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentMember 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_agent_member:*）。
 */
@Component
public class AgentMemberApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_member/page", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/tree", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/options", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/bind-values", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/{id}", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/{id}/with-children", "agent_fleet_console_agent_member:list");
        m.put("POST /agent_member/export", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/import-template", "agent_fleet_console_agent_member:list");
        m.put("GET /agent_member/import/failed", "agent_fleet_console_agent_member:list");
        m.put("POST /agent_member", "agent_fleet_console_agent_member:add");
        m.put("PUT /agent_member", "agent_fleet_console_agent_member:edit");
        m.put("POST /agent_member/import", "agent_fleet_console_agent_member:add");
        m.put("POST /agent_member/save-with-children", "agent_fleet_console_agent_member:edit");
        m.put("DELETE /agent_member/{id}", "agent_fleet_console_agent_member:remove");
        return m;
    }
}
