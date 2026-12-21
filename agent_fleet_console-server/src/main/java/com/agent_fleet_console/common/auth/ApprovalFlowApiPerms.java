package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ApprovalFlow 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_approval_flow:*）。
 */
@Component
public class ApprovalFlowApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval_flow/page", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/tree", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/options", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/bind-values", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/{id}", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/{id}/with-children", "agent_fleet_console_approval_flow:list");
        m.put("POST /approval_flow/export", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/import-template", "agent_fleet_console_approval_flow:list");
        m.put("GET /approval_flow/import/failed", "agent_fleet_console_approval_flow:list");
        m.put("POST /approval_flow", "agent_fleet_console_approval_flow:add");
        m.put("PUT /approval_flow", "agent_fleet_console_approval_flow:edit");
        m.put("POST /approval_flow/import", "agent_fleet_console_approval_flow:add");
        m.put("POST /approval_flow/save-with-children", "agent_fleet_console_approval_flow:edit");
        m.put("DELETE /approval_flow/{id}", "agent_fleet_console_approval_flow:remove");
        return m;
    }
}
