package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CostRecord 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_cost_record:*）。
 */
@Component
public class CostRecordApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cost_record/page", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/tree", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/options", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/bind-values", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/{id}", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/{id}/with-children", "agent_fleet_console_cost_record:list");
        m.put("POST /cost_record/export", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/import-template", "agent_fleet_console_cost_record:list");
        m.put("GET /cost_record/import/failed", "agent_fleet_console_cost_record:list");
        m.put("POST /cost_record", "agent_fleet_console_cost_record:add");
        m.put("PUT /cost_record", "agent_fleet_console_cost_record:edit");
        m.put("POST /cost_record/import", "agent_fleet_console_cost_record:add");
        m.put("POST /cost_record/save-with-children", "agent_fleet_console_cost_record:edit");
        m.put("DELETE /cost_record/{id}", "agent_fleet_console_cost_record:remove");
        return m;
    }
}
