package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RunSnapshot 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_run_snapshot:*）。
 */
@Component
public class RunSnapshotApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /run_snapshot/page", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/tree", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/options", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/bind-values", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/{id}", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/{id}/with-children", "agent_fleet_console_run_snapshot:list");
        m.put("POST /run_snapshot/export", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/import-template", "agent_fleet_console_run_snapshot:list");
        m.put("GET /run_snapshot/import/failed", "agent_fleet_console_run_snapshot:list");
        m.put("POST /run_snapshot", "agent_fleet_console_run_snapshot:add");
        m.put("PUT /run_snapshot", "agent_fleet_console_run_snapshot:edit");
        m.put("POST /run_snapshot/import", "agent_fleet_console_run_snapshot:add");
        m.put("POST /run_snapshot/save-with-children", "agent_fleet_console_run_snapshot:edit");
        m.put("DELETE /run_snapshot/{id}", "agent_fleet_console_run_snapshot:remove");
        return m;
    }
}
