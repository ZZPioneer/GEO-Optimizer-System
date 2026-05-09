package com.example.geooptimizesystem.controller;

import com.example.geooptimizesystem.dto.ApiResponse;
import com.example.geooptimizesystem.entity.*;
import com.example.geooptimizesystem.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GeneralController {

    @Autowired private PublishTaskService publishTaskService;
    @Autowired private GeoEntityService geoEntityService;
    @Autowired private KnowledgeService knowledgeService;
    @Autowired private FaqService faqService;
    @Autowired private WorkflowService workflowService;
    @Autowired private ScenarioService scenarioService;
    @Autowired private UserService userService;

    @GetMapping("/users")
    public ApiResponse<List<User>> listUsers() {
        return ApiResponse.success(userService.list());
    }

    @GetMapping("/tasks")
    public ApiResponse<List<PublishTask>> listTasks(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long articleId) {
        if (userId != null) return ApiResponse.success(publishTaskService.listByUser(userId));
        if (articleId != null) return ApiResponse.success(publishTaskService.listByArticle(articleId));
        return ApiResponse.success(publishTaskService.list());
    }

    @GetMapping("/entities")
    public ApiResponse<List<GeoEntity>> listEntities() {
        return ApiResponse.success(geoEntityService.list());
    }

    @GetMapping("/knowledge")
    public ApiResponse<List<Knowledge>> listKnowledge() {
        return ApiResponse.success(knowledgeService.list());
    }

    @GetMapping("/faq")
    public ApiResponse<List<Faq>> listFaq() {
        return ApiResponse.success(faqService.list());
    }

    @GetMapping("/workflows")
    public ApiResponse<List<Workflow>> listWorkflows() {
        return ApiResponse.success(workflowService.list());
    }

    @GetMapping("/scenarios")
    public ApiResponse<List<Scenario>> listScenarios() {
        return ApiResponse.success(scenarioService.list());
    }
}
