package com.example.geooptimizesystem.controller;

import com.example.geooptimizesystem.service.*;
import com.example.geooptimizesystem.entity.*;
import com.example.geooptimizesystem.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platforms")
public class PlatformController {

    @Autowired
    private PlatformService platformService;

    @GetMapping
    public ApiResponse<List<Platform>> list(
            @RequestParam(required = false) String category) {
        if (category != null && !category.isEmpty()) {
            return ApiResponse.success(platformService.listByCategory(category));
        }
        return ApiResponse.success(platformService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<Platform> getById(@PathVariable Long id) {
        return ApiResponse.success(platformService.getById(id));
    }
}
