package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模型供应商保存 DTO（新增/修改）
 */
@Data
public class ModelProviderSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "供应商编码长度不能超过64")
    private String providerCode;
    @Size(max = 128, message = "供应商名称长度不能超过128")
    private String providerName;
    @Size(max = 32, message = "供应商类型长度不能超过32")
    private String providerType;
    @Size(max = 256, message = "接口地址长度不能超过256")
    private String apiBase;
    private Integer status;
    private Integer priority;
    @Size(max = 256, message = "备注长度不能超过256")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}