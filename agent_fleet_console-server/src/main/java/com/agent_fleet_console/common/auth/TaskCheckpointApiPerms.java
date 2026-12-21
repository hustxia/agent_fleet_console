package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TaskCheckpoint 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_task_checkpoint:*）。
 */
@Component
public class TaskCheckpointApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task_checkpoint/page", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/tree", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/options", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/bind-values", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/{id}", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/{id}/with-children", "agent_fleet_console_task_checkpoint:list");
        m.put("POST /task_checkpoint/export", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/import-template", "agent_fleet_console_task_checkpoint:list");
        m.put("GET /task_checkpoint/import/failed", "agent_fleet_console_task_checkpoint:list");
        m.put("POST /task_checkpoint", "agent_fleet_console_task_checkpoint:add");
        m.put("PUT /task_checkpoint", "agent_fleet_console_task_checkpoint:edit");
        m.put("POST /task_checkpoint/import", "agent_fleet_console_task_checkpoint:add");
        m.put("POST /task_checkpoint/save-with-children", "agent_fleet_console_task_checkpoint:edit");
        m.put("DELETE /task_checkpoint/{id}", "agent_fleet_console_task_checkpoint:remove");
        return m;
    }
}
