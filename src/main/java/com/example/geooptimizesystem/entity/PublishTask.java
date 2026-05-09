package com.example.geooptimizesystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("geo_publish_tasks")
public class PublishTask {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long articleId;

    private Long platformId;

    private Long userId;

    private String publishUrl;

    private String status;

    private String errorMsg;

    private LocalDateTime scheduledAt;

    private LocalDateTime finishedAt;

    private LocalDateTime createdAt;
}
