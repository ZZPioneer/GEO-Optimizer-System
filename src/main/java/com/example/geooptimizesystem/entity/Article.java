package com.example.geooptimizesystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("geo_articles")
public class Article {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String title;

    private String content;

    private String keywords;

    private String category;

    private String sourceType;

    private Integer optimized;

    private Integer seoScore;

    private Integer geoScore;

    private Integer wordCount;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
