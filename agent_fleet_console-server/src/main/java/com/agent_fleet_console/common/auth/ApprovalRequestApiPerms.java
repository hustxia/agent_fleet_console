package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ApprovalRequest 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_approval_request:*）。
 */
@Component
public class ApprovalRequestApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval_request/page", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/tree", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/options", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/bind-values", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/{id}", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/{id}/with-children", "agent_fleet_console_approval_request:list");
        m.put("POST /approval_request/export", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/import-template", "agent_fleet_console_approval_request:list");
        m.put("GET /approval_request/import/failed", "agent_fleet_console_approval_request:list");
        m.put("POST /approval_request", "agent_fleet_console_approval_request:add");
        m.put("PUT /approval_request", "agent_fleet_console_approval_request:edit");
        m.put("POST /approval_request/import", "agent_fleet_console_approval_request:add");
        m.put("POST /approval_request/save-with-children", "agent_fleet_console_approval_request:edit");
        m.put("DELETE /approval_request/{id}", "agent_fleet_console_approval_request:remove");
        return m;
    }
}
