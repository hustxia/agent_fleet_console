package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RunLog 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_run_log:*）。
 */
@Component
public class RunLogApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /run_log/page", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/tree", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/options", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/bind-values", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/{id}", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/{id}/with-children", "agent_fleet_console_run_log:list");
        m.put("POST /run_log/export", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/import-template", "agent_fleet_console_run_log:list");
        m.put("GET /run_log/import/failed", "agent_fleet_console_run_log:list");
        m.put("POST /run_log", "agent_fleet_console_run_log:add");
        m.put("PUT /run_log", "agent_fleet_console_run_log:edit");
        m.put("POST /run_log/import", "agent_fleet_console_run_log:add");
        m.put("POST /run_log/save-with-children", "agent_fleet_console_run_log:edit");
        m.put("DELETE /run_log/{id}", "agent_fleet_console_run_log:remove");
        return m;
    }
}
