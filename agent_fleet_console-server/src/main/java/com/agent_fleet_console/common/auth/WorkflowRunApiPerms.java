package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * WorkflowRun 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_workflow_run:*）。
 */
@Component
public class WorkflowRunApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /workflow_run/page", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/tree", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/options", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/bind-values", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/{id}", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/{id}/with-children", "agent_fleet_console_workflow_run:list");
        m.put("POST /workflow_run/export", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/import-template", "agent_fleet_console_workflow_run:list");
        m.put("GET /workflow_run/import/failed", "agent_fleet_console_workflow_run:list");
        m.put("POST /workflow_run", "agent_fleet_console_workflow_run:add");
        m.put("PUT /workflow_run", "agent_fleet_console_workflow_run:edit");
        m.put("POST /workflow_run/import", "agent_fleet_console_workflow_run:add");
        m.put("POST /workflow_run/save-with-children", "agent_fleet_console_workflow_run:edit");
        m.put("DELETE /workflow_run/{id}", "agent_fleet_console_workflow_run:remove");
        return m;
    }
}
