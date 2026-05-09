package com.example.geooptimizesystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("geo_workflows")
public class Workflow {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String brand;

    private String usp;

    private String rawContent;

    private Integer step;

    private String stepStatus;

    private String entitiesJson;

    private String resultContent;

    private Integer geoScore;

    private LocalDateTime completedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
