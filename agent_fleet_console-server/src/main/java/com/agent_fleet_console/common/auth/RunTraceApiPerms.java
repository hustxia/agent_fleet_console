package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RunTrace 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_run_trace:*）。
 */
@Component
public class RunTraceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /run_trace/page", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/tree", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/options", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/bind-values", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/{id}", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/{id}/with-children", "agent_fleet_console_run_trace:list");
        m.put("POST /run_trace/export", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/import-template", "agent_fleet_console_run_trace:list");
        m.put("GET /run_trace/import/failed", "agent_fleet_console_run_trace:list");
        m.put("POST /run_trace", "agent_fleet_console_run_trace:add");
        m.put("PUT /run_trace", "agent_fleet_console_run_trace:edit");
        m.put("POST /run_trace/import", "agent_fleet_console_run_trace:add");
        m.put("POST /run_trace/save-with-children", "agent_fleet_console_run_trace:edit");
        m.put("DELETE /run_trace/{id}", "agent_fleet_console_run_trace:remove");
        return m;
    }
}
