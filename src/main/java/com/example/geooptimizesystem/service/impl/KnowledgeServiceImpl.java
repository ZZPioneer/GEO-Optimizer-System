package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.Knowledge;
import com.example.geooptimizesystem.mapper.KnowledgeMapper;
import com.example.geooptimizesystem.service.KnowledgeService;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeServiceImpl extends ServiceImpl<KnowledgeMapper, Knowledge> implements KnowledgeService {
}
