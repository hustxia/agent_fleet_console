package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CostAlert 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_cost_alert:*）。
 */
@Component
public class CostAlertApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cost_alert/page", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/tree", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/options", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/bind-values", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/{id}", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/{id}/with-children", "agent_fleet_console_cost_alert:list");
        m.put("POST /cost_alert/export", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/import-template", "agent_fleet_console_cost_alert:list");
        m.put("GET /cost_alert/import/failed", "agent_fleet_console_cost_alert:list");
        m.put("POST /cost_alert", "agent_fleet_console_cost_alert:add");
        m.put("PUT /cost_alert", "agent_fleet_console_cost_alert:edit");
        m.put("POST /cost_alert/import", "agent_fleet_console_cost_alert:add");
        m.put("POST /cost_alert/save-with-children", "agent_fleet_console_cost_alert:edit");
        m.put("DELETE /cost_alert/{id}", "agent_fleet_console_cost_alert:remove");
        return m;
    }
}
