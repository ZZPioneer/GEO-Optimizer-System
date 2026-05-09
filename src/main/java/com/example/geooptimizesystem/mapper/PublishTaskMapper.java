package com.example.geooptimizesystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.geooptimizesystem.entity.PublishTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PublishTaskMapper extends BaseMapper<PublishTask> {

    @Select("SELECT * FROM geo_publish_tasks WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<PublishTask> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM geo_publish_tasks WHERE article_id = #{articleId} ORDER BY created_at DESC")
    List<PublishTask> selectByArticleId(@Param("articleId") Long articleId);
}
