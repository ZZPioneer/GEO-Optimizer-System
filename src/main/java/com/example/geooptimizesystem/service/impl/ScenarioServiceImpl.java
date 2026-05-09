package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.Scenario;
import com.example.geooptimizesystem.mapper.ScenarioMapper;
import com.example.geooptimizesystem.service.ScenarioService;
import org.springframework.stereotype.Service;

@Service
public class ScenarioServiceImpl extends ServiceImpl<ScenarioMapper, Scenario> implements ScenarioService {
}
