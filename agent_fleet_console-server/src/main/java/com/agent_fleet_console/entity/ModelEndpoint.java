package com.agent_fleet_console.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模型端点
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("model_endpoint")
public class ModelEndpoint extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属供应商
     */
    private Long providerId;

    /**
     * 端点编码
     */
    private String endpointCode;

    /**
     * 模型名称
     */
    private String modelName;

    /**
     * 模型类型
     */
    private String modelType;

    /**
     * 上下文长度
     */
    private Integer contextWindow;

    /**
     * 最大输出
     */
    private Integer maxTokens;

    /**
     * 输入单价
     */
    private BigDecimal priceInput;

    /**
     * 输出单价
     */
    private BigDecimal priceOutput;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}