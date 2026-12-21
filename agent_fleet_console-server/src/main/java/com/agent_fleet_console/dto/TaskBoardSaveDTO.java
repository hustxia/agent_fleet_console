package com.agent_fleet_console.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 任务看板保存 DTO（新增/修改）
 */
@Data
public class TaskBoardSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "看板编码长度不能超过64")
    private String boardCode;
    @Size(max = 128, message = "看板名称长度不能超过128")
    private String boardName;
    private Long fleetId;
    @Size(max = 512, message = "看板描述长度不能超过512")
    private String description;
    private Integer status;
    private Integer taskCount;
    @Size(max = 64, message = "负责人长度不能超过64")
    private String owner;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}