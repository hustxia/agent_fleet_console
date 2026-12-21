package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * BudgetLedger 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_budget_ledger:*）。
 */
@Component
public class BudgetLedgerApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /budget_ledger/page", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/tree", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/options", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/bind-values", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/{id}", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/{id}/with-children", "agent_fleet_console_budget_ledger:list");
        m.put("POST /budget_ledger/export", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/import-template", "agent_fleet_console_budget_ledger:list");
        m.put("GET /budget_ledger/import/failed", "agent_fleet_console_budget_ledger:list");
        m.put("POST /budget_ledger", "agent_fleet_console_budget_ledger:add");
        m.put("PUT /budget_ledger", "agent_fleet_console_budget_ledger:edit");
        m.put("POST /budget_ledger/import", "agent_fleet_console_budget_ledger:add");
        m.put("POST /budget_ledger/save-with-children", "agent_fleet_console_budget_ledger:edit");
        m.put("DELETE /budget_ledger/{id}", "agent_fleet_console_budget_ledger:remove");
        return m;
    }
}
