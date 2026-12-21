package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AfTaskItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_af_task_item:*）。
 */
@Component
public class AfTaskItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /af_task_item/page", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/tree", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/options", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/bind-values", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/{id}", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/{id}/with-children", "agent_fleet_console_af_task_item:list");
        m.put("POST /af_task_item/export", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/import-template", "agent_fleet_console_af_task_item:list");
        m.put("GET /af_task_item/import/failed", "agent_fleet_console_af_task_item:list");
        m.put("POST /af_task_item", "agent_fleet_console_af_task_item:add");
        m.put("PUT /af_task_item", "agent_fleet_console_af_task_item:edit");
        m.put("POST /af_task_item/import", "agent_fleet_console_af_task_item:add");
        m.put("POST /af_task_item/save-with-children", "agent_fleet_console_af_task_item:edit");
        m.put("DELETE /af_task_item/{id}", "agent_fleet_console_af_task_item:remove");
        return m;
    }
}
