package com.agent_fleet_console.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 运行会话保存 DTO（新增/修改）
 */
@Data
public class RunSessionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "会话编号长度不能超过64")
    private String sessionNo;
    private Long memberId;
    private Long taskId;
    @Size(max = 32, message = "运行环境类型长度不能超过32")
    private String runtimeType;
    private Integer status;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Integer durationSec;
    private Integer errorCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}