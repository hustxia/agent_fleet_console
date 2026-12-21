package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ModelUsage 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_model_usage:*）。
 */
@Component
public class ModelUsageApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /model_usage/page", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/tree", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/options", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/bind-values", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/{id}", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/{id}/with-children", "agent_fleet_console_model_usage:list");
        m.put("POST /model_usage/export", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/import-template", "agent_fleet_console_model_usage:list");
        m.put("GET /model_usage/import/failed", "agent_fleet_console_model_usage:list");
        m.put("POST /model_usage", "agent_fleet_console_model_usage:add");
        m.put("PUT /model_usage", "agent_fleet_console_model_usage:edit");
        m.put("POST /model_usage/import", "agent_fleet_console_model_usage:add");
        m.put("POST /model_usage/save-with-children", "agent_fleet_console_model_usage:edit");
        m.put("DELETE /model_usage/{id}", "agent_fleet_console_model_usage:remove");
        return m;
    }
}
