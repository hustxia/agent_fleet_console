package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TaskBoard 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_task_board:*）。
 */
@Component
public class TaskBoardApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task_board/page", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/tree", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/options", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/bind-values", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/{id}", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/{id}/with-children", "agent_fleet_console_task_board:list");
        m.put("POST /task_board/export", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/import-template", "agent_fleet_console_task_board:list");
        m.put("GET /task_board/import/failed", "agent_fleet_console_task_board:list");
        m.put("POST /task_board", "agent_fleet_console_task_board:add");
        m.put("PUT /task_board", "agent_fleet_console_task_board:edit");
        m.put("POST /task_board/import", "agent_fleet_console_task_board:add");
        m.put("POST /task_board/save-with-children", "agent_fleet_console_task_board:edit");
        m.put("DELETE /task_board/{id}", "agent_fleet_console_task_board:remove");
        return m;
    }
}
