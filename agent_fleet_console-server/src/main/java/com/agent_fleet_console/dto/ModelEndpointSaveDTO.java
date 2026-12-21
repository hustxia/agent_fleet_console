package com.agent_fleet_console.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模型端点保存 DTO（新增/修改）
 */
@Data
public class ModelEndpointSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long providerId;
    @Size(max = 64, message = "端点编码长度不能超过64")
    private String endpointCode;
    @Size(max = 128, message = "模型名称长度不能超过128")
    private String modelName;
    @Size(max = 32, message = "模型类型长度不能超过32")
    private String modelType;
    private Integer contextWindow;
    private Integer maxTokens;
    private BigDecimal priceInput;
    private BigDecimal priceOutput;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}