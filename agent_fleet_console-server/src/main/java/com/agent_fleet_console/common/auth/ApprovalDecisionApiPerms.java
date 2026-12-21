package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ApprovalDecision 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_approval_decision:*）。
 */
@Component
public class ApprovalDecisionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval_decision/page", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/tree", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/options", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/bind-values", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/{id}", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/{id}/with-children", "agent_fleet_console_approval_decision:list");
        m.put("POST /approval_decision/export", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/import-template", "agent_fleet_console_approval_decision:list");
        m.put("GET /approval_decision/import/failed", "agent_fleet_console_approval_decision:list");
        m.put("POST /approval_decision", "agent_fleet_console_approval_decision:add");
        m.put("PUT /approval_decision", "agent_fleet_console_approval_decision:edit");
        m.put("POST /approval_decision/import", "agent_fleet_console_approval_decision:add");
        m.put("POST /approval_decision/save-with-children", "agent_fleet_console_approval_decision:edit");
        m.put("DELETE /approval_decision/{id}", "agent_fleet_console_approval_decision:remove");
        return m;
    }
}
