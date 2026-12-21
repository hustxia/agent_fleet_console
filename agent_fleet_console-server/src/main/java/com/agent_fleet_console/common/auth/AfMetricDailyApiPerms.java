package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AfMetricDaily 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_af_metric_daily:*）。
 */
@Component
public class AfMetricDailyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /af_metric_daily/page", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/tree", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/options", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/bind-values", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/{id}", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/{id}/with-children", "agent_fleet_console_af_metric_daily:list");
        m.put("POST /af_metric_daily/export", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/import-template", "agent_fleet_console_af_metric_daily:list");
        m.put("GET /af_metric_daily/import/failed", "agent_fleet_console_af_metric_daily:list");
        m.put("POST /af_metric_daily", "agent_fleet_console_af_metric_daily:add");
        m.put("PUT /af_metric_daily", "agent_fleet_console_af_metric_daily:edit");
        m.put("POST /af_metric_daily/import", "agent_fleet_console_af_metric_daily:add");
        m.put("POST /af_metric_daily/save-with-children", "agent_fleet_console_af_metric_daily:edit");
        m.put("DELETE /af_metric_daily/{id}", "agent_fleet_console_af_metric_daily:remove");
        return m;
    }
}
