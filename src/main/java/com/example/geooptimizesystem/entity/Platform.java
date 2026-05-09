package com.example.geooptimizesystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("geo_platforms")
public class Platform {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String category;

    private String url;

    private String icon;

    private Integer embeddable;

    private String color;

    private Integer sortOrder;

    private Integer status;

    private LocalDateTime createdAt;
}
