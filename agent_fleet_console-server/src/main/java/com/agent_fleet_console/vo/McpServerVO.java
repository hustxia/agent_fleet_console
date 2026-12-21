package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * MCP服务器 VO
 */
@Data
public class McpServerVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String serverCode;
    private String serverName;
    private String serverUrl;
    private String transportType;
    private Integer toolCount;
    private Integer status;
    private String healthStatus;
    private LocalDateTime lastCheckAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}