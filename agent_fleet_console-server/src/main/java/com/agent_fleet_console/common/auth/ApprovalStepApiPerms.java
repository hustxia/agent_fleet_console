package com.agent_fleet_console.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ApprovalStep 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_fleet_console_approval_step:*）。
 */
@Component
public class ApprovalStepApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval_step/page", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/tree", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/options", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/bind-values", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/{id}", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/{id}/with-children", "agent_fleet_console_approval_step:list");
        m.put("POST /approval_step/export", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/import-template", "agent_fleet_console_approval_step:list");
        m.put("GET /approval_step/import/failed", "agent_fleet_console_approval_step:list");
        m.put("POST /approval_step", "agent_fleet_console_approval_step:add");
        m.put("PUT /approval_step", "agent_fleet_console_approval_step:edit");
        m.put("POST /approval_step/import", "agent_fleet_console_approval_step:add");
        m.put("POST /approval_step/save-with-children", "agent_fleet_console_approval_step:edit");
        m.put("DELETE /approval_step/{id}", "agent_fleet_console_approval_step:remove");
        return m;
    }
}
