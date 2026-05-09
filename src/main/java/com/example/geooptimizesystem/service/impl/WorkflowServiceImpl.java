package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.Workflow;
import com.example.geooptimizesystem.mapper.WorkflowMapper;
import com.example.geooptimizesystem.service.WorkflowService;
import org.springframework.stereotype.Service;

@Service
public class WorkflowServiceImpl extends ServiceImpl<WorkflowMapper, Workflow> implements WorkflowService {
}
