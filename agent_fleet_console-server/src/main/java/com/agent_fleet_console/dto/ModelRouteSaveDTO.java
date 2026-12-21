package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 路由规则保存 DTO（新增/修改）
 */
@Data
public class ModelRouteSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "路由编码长度不能超过64")
    private String routeCode;
    @Size(max = 128, message = "路由名称长度不能超过128")
    private String routeName;
    @Size(max = 32, message = "匹配类型长度不能超过32")
    private String matchType;
    @Size(max = 128, message = "匹配值长度不能超过128")
    private String matchValue;
    private Long primaryEndpoint;
    private Long fallbackEndpoint;
    @Size(max = 32, message = "路由策略长度不能超过32")
    private String strategy;
    private Integer status;
    private Integer priority;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}