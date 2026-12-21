package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体舰队保存 DTO（新增/修改）
 */
@Data
public class AgentFleetSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "舰队编码长度不能超过64")
    private String fleetCode;
    @Size(max = 128, message = "舰队名称长度不能超过128")
    private String fleetName;
    @Size(max = 64, message = "负责人长度不能超过64")
    private String owner;
    @Size(max = 512, message = "舰队描述长度不能超过512")
    private String description;
    private Integer status;
    private Integer agentCount;
    private BigDecimal budgetLimit;
    @Size(max = 32, message = "时区长度不能超过32")
    private String timezone;
    private LocalDateTime establishedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}