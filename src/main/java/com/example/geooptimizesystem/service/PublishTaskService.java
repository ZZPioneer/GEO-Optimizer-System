package com.example.geooptimizesystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.geooptimizesystem.entity.PublishTask;

import java.util.List;

public interface PublishTaskService extends IService<PublishTask> {

    List<PublishTask> listByUser(Long userId);

    List<PublishTask> listByArticle(Long articleId);
}
