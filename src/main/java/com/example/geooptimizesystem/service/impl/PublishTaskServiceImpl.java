package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.PublishTask;
import com.example.geooptimizesystem.mapper.PublishTaskMapper;
import com.example.geooptimizesystem.service.PublishTaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublishTaskServiceImpl extends ServiceImpl<PublishTaskMapper, PublishTask> implements PublishTaskService {

    @Override
    public List<PublishTask> listByUser(Long userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<PublishTask> listByArticle(Long articleId) {
        return baseMapper.selectByArticleId(articleId);
    }
}
