package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TaskAssignment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_task_assignment:*）。
 */
@Component
public class TaskAssignmentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task_assignment/page", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/tree", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/options", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/bind-values", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/{id}", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/{id}/with-children", "agent_fleet_console_task_assignment:list");
        m.put("POST /task_assignment/export", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/import-template", "agent_fleet_console_task_assignment:list");
        m.put("GET /task_assignment/import/failed", "agent_fleet_console_task_assignment:list");
        m.put("POST /task_assignment", "agent_fleet_console_task_assignment:add");
        m.put("PUT /task_assignment", "agent_fleet_console_task_assignment:edit");
        m.put("POST /task_assignment/import", "agent_fleet_console_task_assignment:add");
        m.put("POST /task_assignment/save-with-children", "agent_fleet_console_task_assignment:edit");
        m.put("DELETE /task_assignment/{id}", "agent_fleet_console_task_assignment:remove");
        return m;
    }
}
