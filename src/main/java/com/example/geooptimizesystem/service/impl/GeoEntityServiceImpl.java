package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.GeoEntity;
import com.example.geooptimizesystem.mapper.GeoEntityMapper;
import com.example.geooptimizesystem.service.GeoEntityService;
import org.springframework.stereotype.Service;

@Service
public class GeoEntityServiceImpl extends ServiceImpl<GeoEntityMapper, GeoEntity> implements GeoEntityService {
}
