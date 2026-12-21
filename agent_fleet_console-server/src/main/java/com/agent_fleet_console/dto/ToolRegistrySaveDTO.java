package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工具注册表保存 DTO（新增/修改）
 */
@Data
public class ToolRegistrySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "工具编码长度不能超过64")
    private String toolCode;
    @Size(max = 128, message = "工具名称长度不能超过128")
    private String toolName;
    @Size(max = 32, message = "工具类型长度不能超过32")
    private String toolType;
    @Size(max = 512, message = "工具描述长度不能超过512")
    private String description;
    @Size(max = 256, message = "调用地址长度不能超过256")
    private String endpoint;
    @Size(max = 32, message = "鉴权方式长度不能超过32")
    private String authType;
    private Integer status;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    @Size(max = 64, message = "维护人长度不能超过64")
    private String owner;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}