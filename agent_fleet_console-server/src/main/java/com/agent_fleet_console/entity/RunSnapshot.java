package com.agent_fleet_console.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_fleet_console.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 运行快照
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("run_snapshot")
public class RunSnapshot extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 运行会话
     */
    private Long sessionId;

    /**
     * 快照名称
     */
    private String snapshotName;

    /**
     * 快照类型
     */
    private String snapshotType;

    /**
     * 快照内容
     */
    private String content;

    /**
     * 大小字节
     */
    private Integer sizeBytes;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}