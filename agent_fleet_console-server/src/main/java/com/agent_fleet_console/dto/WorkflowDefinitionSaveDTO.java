package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工作流定义保存 DTO（新增/修改）
 */
@Data
public class WorkflowDefinitionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "流程编码长度不能超过64")
    private String flowCode;
    @Size(max = 128, message = "流程名称长度不能超过128")
    private String flowName;
    private Long fleetId;
    @Size(max = 512, message = "流程说明长度不能超过512")
    private String description;
    private Integer status;
    private Integer nodeCount;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}