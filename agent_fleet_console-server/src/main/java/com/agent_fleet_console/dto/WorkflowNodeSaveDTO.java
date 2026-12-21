package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工作流节点保存 DTO（新增/修改）
 */
@Data
public class WorkflowNodeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long flowId;
    @Size(max = 64, message = "节点编码长度不能超过64")
    private String nodeCode;
    @Size(max = 128, message = "节点名称长度不能超过128")
    private String nodeName;
    @Size(max = 32, message = "节点类型长度不能超过32")
    private String nodeType;
    private Long memberId;
    private String configJson;
    private Integer status;
    private Integer sortOrder;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}