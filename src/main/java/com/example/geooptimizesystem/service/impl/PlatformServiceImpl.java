package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.Platform;
import com.example.geooptimizesystem.mapper.PlatformMapper;
import com.example.geooptimizesystem.service.PlatformService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatformServiceImpl extends ServiceImpl<PlatformMapper, Platform> implements PlatformService {

    @Override
    public List<Platform> listByCategory(String category) {
        return baseMapper.selectByCategory(category);
    }
}
