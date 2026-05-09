package com.example.geooptimizesystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.geooptimizesystem.entity.Platform;

import java.util.List;

public interface PlatformService extends IService<Platform> {

    List<Platform> listByCategory(String category);
}
