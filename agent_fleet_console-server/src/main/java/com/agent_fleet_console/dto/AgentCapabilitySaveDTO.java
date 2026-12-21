package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 能力声明保存 DTO（新增/修改）
 */
@Data
public class AgentCapabilitySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long memberId;
    @Size(max = 64, message = "能力编码长度不能超过64")
    private String capabilityCode;
    @Size(max = 128, message = "能力名称长度不能超过128")
    private String capabilityName;
    @Size(max = 32, message = "能力类型长度不能超过32")
    private String capabilityType;
    @Size(max = 512, message = "能力描述长度不能超过512")
    private String description;
    private Integer level;
    private Integer enabled;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}