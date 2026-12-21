package com.agent_fleet_console.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审批请求保存 DTO（新增/修改）
 */
@Data
public class ApprovalRequestSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "请求编号长度不能超过64")
    private String requestNo;
    private Long flowId;
    @Size(max = 256, message = "请求标题长度不能超过256")
    private String title;
    @Size(max = 64, message = "申请人长度不能超过64")
    private String applicant;
    private BigDecimal amount;
    private Integer status;
    @Size(max = 64, message = "当前节点长度不能超过64")
    private String currentNode;
    private LocalDateTime submittedAt;
    private LocalDateTime finishedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}