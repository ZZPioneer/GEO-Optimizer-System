package com.example.geooptimizesystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.geooptimizesystem.entity.Article;

import java.util.List;

public interface ArticleService extends IService<Article> {

    List<Article> listByUser(Long userId);

    List<Article> listByStatus(String status);
}
