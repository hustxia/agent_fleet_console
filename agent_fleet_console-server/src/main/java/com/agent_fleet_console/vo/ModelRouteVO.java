package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 路由规则 VO
 */
@Data
public class ModelRouteVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String routeCode;
    private String routeName;
    private String matchType;
    private String matchValue;
    private Long primaryEndpoint;
    private Long fallbackEndpoint;
    private String strategy;
    private Integer status;
    private Integer priority;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}