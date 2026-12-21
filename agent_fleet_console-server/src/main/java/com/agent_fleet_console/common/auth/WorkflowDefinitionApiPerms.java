package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * WorkflowDefinition 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_workflow_definition:*）。
 */
@Component
public class WorkflowDefinitionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /workflow_definition/page", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/tree", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/options", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/bind-values", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/{id}", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/{id}/with-children", "agent_fleet_console_workflow_definition:list");
        m.put("POST /workflow_definition/export", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/import-template", "agent_fleet_console_workflow_definition:list");
        m.put("GET /workflow_definition/import/failed", "agent_fleet_console_workflow_definition:list");
        m.put("POST /workflow_definition", "agent_fleet_console_workflow_definition:add");
        m.put("PUT /workflow_definition", "agent_fleet_console_workflow_definition:edit");
        m.put("POST /workflow_definition/import", "agent_fleet_console_workflow_definition:add");
        m.put("POST /workflow_definition/save-with-children", "agent_fleet_console_workflow_definition:edit");
        m.put("DELETE /workflow_definition/{id}", "agent_fleet_console_workflow_definition:remove");
        return m;
    }
}
