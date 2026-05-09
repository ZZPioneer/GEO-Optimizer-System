package com.example.geooptimizesystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.geooptimizesystem.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    @Select("SELECT * FROM geo_articles WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<Article> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM geo_articles WHERE status = #{status} ORDER BY created_at DESC")
    List<Article> selectByStatus(@Param("status") String status);
}
