package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 工作流运行 VO
 */
@Data
public class WorkflowRunVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long flowId;
    private String runNo;
    private Integer status;
    private String triggerType;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Integer durationSec;
    private String errorMessage;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}