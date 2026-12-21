package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * MCP服务器保存 DTO（新增/修改）
 */
@Data
public class McpServerSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "服务器编码长度不能超过64")
    private String serverCode;
    @Size(max = 128, message = "服务器名称长度不能超过128")
    private String serverName;
    @Size(max = 256, message = "服务地址长度不能超过256")
    private String serverUrl;
    @Size(max = 32, message = "传输类型长度不能超过32")
    private String transportType;
    private Integer toolCount;
    private Integer status;
    @Size(max = 32, message = "健康状态长度不能超过32")
    private String healthStatus;
    private LocalDateTime lastCheckAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}