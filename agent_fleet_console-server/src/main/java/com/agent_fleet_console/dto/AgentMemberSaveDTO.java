package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体成员保存 DTO（新增/修改）
 */
@Data
public class AgentMemberSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long fleetId;
    @Size(max = 64, message = "智能体编码长度不能超过64")
    private String agentCode;
    @Size(max = 128, message = "智能体名称长度不能超过128")
    private String agentName;
    @Size(max = 32, message = "智能体类型长度不能超过32")
    private String agentType;
    private Long roleId;
    private Long modelId;
    private Integer status;
    private BigDecimal hourlyRate;
    private Integer maxTokens;
    private LocalDateTime lastActiveAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}