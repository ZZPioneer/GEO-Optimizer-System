package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.Article;
import com.example.geooptimizesystem.mapper.ArticleMapper;
import com.example.geooptimizesystem.service.ArticleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    @Override
    public List<Article> listByUser(Long userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<Article> listByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }
}
