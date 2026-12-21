package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TaskDependency 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_task_dependency:*）。
 */
@Component
public class TaskDependencyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task_dependency/page", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/tree", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/options", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/bind-values", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/{id}", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/{id}/with-children", "agent_fleet_console_task_dependency:list");
        m.put("POST /task_dependency/export", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/import-template", "agent_fleet_console_task_dependency:list");
        m.put("GET /task_dependency/import/failed", "agent_fleet_console_task_dependency:list");
        m.put("POST /task_dependency", "agent_fleet_console_task_dependency:add");
        m.put("PUT /task_dependency", "agent_fleet_console_task_dependency:edit");
        m.put("POST /task_dependency/import", "agent_fleet_console_task_dependency:add");
        m.put("POST /task_dependency/save-with-children", "agent_fleet_console_task_dependency:edit");
        m.put("DELETE /task_dependency/{id}", "agent_fleet_console_task_dependency:remove");
        return m;
    }
}
