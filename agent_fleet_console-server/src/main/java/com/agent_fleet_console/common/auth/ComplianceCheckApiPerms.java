package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ComplianceCheck 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_compliance_check:*）。
 */
@Component
public class ComplianceCheckApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /compliance_check/page", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/tree", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/options", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/bind-values", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/{id}", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/{id}/with-children", "agent_fleet_console_compliance_check:list");
        m.put("POST /compliance_check/export", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/import-template", "agent_fleet_console_compliance_check:list");
        m.put("GET /compliance_check/import/failed", "agent_fleet_console_compliance_check:list");
        m.put("POST /compliance_check", "agent_fleet_console_compliance_check:add");
        m.put("PUT /compliance_check", "agent_fleet_console_compliance_check:edit");
        m.put("POST /compliance_check/import", "agent_fleet_console_compliance_check:add");
        m.put("POST /compliance_check/save-with-children", "agent_fleet_console_compliance_check:edit");
        m.put("DELETE /compliance_check/{id}", "agent_fleet_console_compliance_check:remove");
        return m;
    }
}
