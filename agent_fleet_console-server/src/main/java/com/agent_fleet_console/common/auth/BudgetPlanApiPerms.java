package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * BudgetPlan 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_budget_plan:*）。
 */
@Component
public class BudgetPlanApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /budget_plan/page", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/tree", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/options", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/bind-values", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/{id}", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/{id}/with-children", "agent_fleet_console_budget_plan:list");
        m.put("POST /budget_plan/export", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/import-template", "agent_fleet_console_budget_plan:list");
        m.put("GET /budget_plan/import/failed", "agent_fleet_console_budget_plan:list");
        m.put("POST /budget_plan", "agent_fleet_console_budget_plan:add");
        m.put("PUT /budget_plan", "agent_fleet_console_budget_plan:edit");
        m.put("POST /budget_plan/import", "agent_fleet_console_budget_plan:add");
        m.put("POST /budget_plan/save-with-children", "agent_fleet_console_budget_plan:edit");
        m.put("DELETE /budget_plan/{id}", "agent_fleet_console_budget_plan:remove");
        return m;
    }
}
