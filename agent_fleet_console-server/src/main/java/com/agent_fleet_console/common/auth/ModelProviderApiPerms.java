package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ModelProvider 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_model_provider:*）。
 */
@Component
public class ModelProviderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /model_provider/page", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/tree", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/options", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/bind-values", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/{id}", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/{id}/with-children", "agent_fleet_console_model_provider:list");
        m.put("POST /model_provider/export", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/import-template", "agent_fleet_console_model_provider:list");
        m.put("GET /model_provider/import/failed", "agent_fleet_console_model_provider:list");
        m.put("POST /model_provider", "agent_fleet_console_model_provider:add");
        m.put("PUT /model_provider", "agent_fleet_console_model_provider:edit");
        m.put("POST /model_provider/import", "agent_fleet_console_model_provider:add");
        m.put("POST /model_provider/save-with-children", "agent_fleet_console_model_provider:edit");
        m.put("DELETE /model_provider/{id}", "agent_fleet_console_model_provider:remove");
        return m;
    }
}
