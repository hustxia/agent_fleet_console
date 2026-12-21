package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * WorkflowNode 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_workflow_node:*）。
 */
@Component
public class WorkflowNodeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /workflow_node/page", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/tree", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/options", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/bind-values", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/{id}", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/{id}/with-children", "agent_fleet_console_workflow_node:list");
        m.put("POST /workflow_node/export", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/import-template", "agent_fleet_console_workflow_node:list");
        m.put("GET /workflow_node/import/failed", "agent_fleet_console_workflow_node:list");
        m.put("POST /workflow_node", "agent_fleet_console_workflow_node:add");
        m.put("PUT /workflow_node", "agent_fleet_console_workflow_node:edit");
        m.put("POST /workflow_node/import", "agent_fleet_console_workflow_node:add");
        m.put("POST /workflow_node/save-with-children", "agent_fleet_console_workflow_node:edit");
        m.put("DELETE /workflow_node/{id}", "agent_fleet_console_workflow_node:remove");
        return m;
    }
}
