package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 智能体舰队 VO
 */
@Data
public class AgentFleetVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String fleetCode;
    private String fleetName;
    private String owner;
    private String description;
    private Integer status;
    private Integer agentCount;
    private BigDecimal budgetLimit;
    private String timezone;
    private LocalDateTime establishedAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}