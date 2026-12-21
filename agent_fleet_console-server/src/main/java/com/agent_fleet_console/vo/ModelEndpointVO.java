package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 模型端点 VO
 */
@Data
public class ModelEndpointVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long providerId;
    private String endpointCode;
    private String modelName;
    private String modelType;
    private Integer contextWindow;
    private Integer maxTokens;
    private BigDecimal priceInput;
    private BigDecimal priceOutput;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}