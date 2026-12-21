package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RunSession 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_run_session:*）。
 */
@Component
public class RunSessionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /run_session/page", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/tree", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/options", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/bind-values", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/{id}", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/{id}/with-children", "agent_fleet_console_run_session:list");
        m.put("POST /run_session/export", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/import-template", "agent_fleet_console_run_session:list");
        m.put("GET /run_session/import/failed", "agent_fleet_console_run_session:list");
        m.put("POST /run_session", "agent_fleet_console_run_session:add");
        m.put("PUT /run_session", "agent_fleet_console_run_session:edit");
        m.put("POST /run_session/import", "agent_fleet_console_run_session:add");
        m.put("POST /run_session/save-with-children", "agent_fleet_console_run_session:edit");
        m.put("DELETE /run_session/{id}", "agent_fleet_console_run_session:remove");
        return m;
    }
}
