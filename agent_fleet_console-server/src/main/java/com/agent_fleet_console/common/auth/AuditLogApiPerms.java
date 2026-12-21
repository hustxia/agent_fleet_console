package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AuditLog 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_audit_log:*）。
 */
@Component
public class AuditLogApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /audit_log/page", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/tree", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/options", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/bind-values", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/{id}", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/{id}/with-children", "agent_fleet_console_audit_log:list");
        m.put("POST /audit_log/export", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/import-template", "agent_fleet_console_audit_log:list");
        m.put("GET /audit_log/import/failed", "agent_fleet_console_audit_log:list");
        m.put("POST /audit_log", "agent_fleet_console_audit_log:add");
        m.put("PUT /audit_log", "agent_fleet_console_audit_log:edit");
        m.put("POST /audit_log/import", "agent_fleet_console_audit_log:add");
        m.put("POST /audit_log/save-with-children", "agent_fleet_console_audit_log:edit");
        m.put("DELETE /audit_log/{id}", "agent_fleet_console_audit_log:remove");
        return m;
    }
}
