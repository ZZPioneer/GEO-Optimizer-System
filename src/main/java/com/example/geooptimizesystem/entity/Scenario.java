package com.example.geooptimizesystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("geo_scenarios")
public class Scenario {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String companyData;

    private String questionsJson;

    private String selectedIds;

    private String status;

    private LocalDateTime createdAt;
}
