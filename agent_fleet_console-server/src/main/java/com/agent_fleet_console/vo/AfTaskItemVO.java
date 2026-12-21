package com.agent_fleet_console.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 任务项 VO
 */
@Data
public class AfTaskItemVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long boardId;
    private String taskCode;
    private String title;
    private String description;
    private String taskType;
    private Integer priority;
    private Integer status;
    private Long assigneeId;
    private Integer progress;
    private BigDecimal estimateHours;
    private BigDecimal actualHours;
    private LocalDateTime dueAt;
    private LocalDateTime completedAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
