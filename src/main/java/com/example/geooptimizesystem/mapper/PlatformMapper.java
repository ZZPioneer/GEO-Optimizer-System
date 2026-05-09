package com.example.geooptimizesystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.geooptimizesystem.entity.Platform;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PlatformMapper extends BaseMapper<Platform> {

    @Select("SELECT * FROM geo_platforms WHERE status = 1 AND category = #{category} ORDER BY sort_order")
    List<Platform> selectByCategory(@Param("category") String category);
}
