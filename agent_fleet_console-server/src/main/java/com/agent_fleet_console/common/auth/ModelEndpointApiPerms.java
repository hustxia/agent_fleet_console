package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ModelEndpoint 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_model_endpoint:*）。
 */
@Component
public class ModelEndpointApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /model_endpoint/page", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/tree", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/options", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/bind-values", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/{id}", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/{id}/with-children", "agent_fleet_console_model_endpoint:list");
        m.put("POST /model_endpoint/export", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/import-template", "agent_fleet_console_model_endpoint:list");
        m.put("GET /model_endpoint/import/failed", "agent_fleet_console_model_endpoint:list");
        m.put("POST /model_endpoint", "agent_fleet_console_model_endpoint:add");
        m.put("PUT /model_endpoint", "agent_fleet_console_model_endpoint:edit");
        m.put("POST /model_endpoint/import", "agent_fleet_console_model_endpoint:add");
        m.put("POST /model_endpoint/save-with-children", "agent_fleet_console_model_endpoint:edit");
        m.put("DELETE /model_endpoint/{id}", "agent_fleet_console_model_endpoint:remove");
        return m;
    }
}
