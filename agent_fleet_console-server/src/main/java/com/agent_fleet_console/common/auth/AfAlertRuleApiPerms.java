package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AfAlertRule 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_af_alert_rule:*）。
 */
@Component
public class AfAlertRuleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /af_alert_rule/page", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/tree", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/options", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/bind-values", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/{id}", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/{id}/with-children", "agent_fleet_console_af_alert_rule:list");
        m.put("POST /af_alert_rule/export", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/import-template", "agent_fleet_console_af_alert_rule:list");
        m.put("GET /af_alert_rule/import/failed", "agent_fleet_console_af_alert_rule:list");
        m.put("POST /af_alert_rule", "agent_fleet_console_af_alert_rule:add");
        m.put("PUT /af_alert_rule", "agent_fleet_console_af_alert_rule:edit");
        m.put("POST /af_alert_rule/import", "agent_fleet_console_af_alert_rule:add");
        m.put("POST /af_alert_rule/save-with-children", "agent_fleet_console_af_alert_rule:edit");
        m.put("DELETE /af_alert_rule/{id}", "agent_fleet_console_af_alert_rule:remove");
        return m;
    }
}
