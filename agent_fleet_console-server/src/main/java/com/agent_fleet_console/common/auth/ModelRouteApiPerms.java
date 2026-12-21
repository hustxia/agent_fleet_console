package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ModelRoute 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_model_route:*）。
 */
@Component
public class ModelRouteApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /model_route/page", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/tree", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/options", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/bind-values", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/{id}", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/{id}/with-children", "agent_fleet_console_model_route:list");
        m.put("POST /model_route/export", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/import-template", "agent_fleet_console_model_route:list");
        m.put("GET /model_route/import/failed", "agent_fleet_console_model_route:list");
        m.put("POST /model_route", "agent_fleet_console_model_route:add");
        m.put("PUT /model_route", "agent_fleet_console_model_route:edit");
        m.put("POST /model_route/import", "agent_fleet_console_model_route:add");
        m.put("POST /model_route/save-with-children", "agent_fleet_console_model_route:edit");
        m.put("DELETE /model_route/{id}", "agent_fleet_console_model_route:remove");
        return m;
    }
}
