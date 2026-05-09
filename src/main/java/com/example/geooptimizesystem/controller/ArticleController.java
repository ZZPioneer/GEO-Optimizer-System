package com.example.geooptimizesystem.controller;

import com.example.geooptimizesystem.dto.ApiResponse;
import com.example.geooptimizesystem.entity.Article;
import com.example.geooptimizesystem.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping
    public ApiResponse<List<Article>> list(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String status) {
        if (userId != null) {
            return ApiResponse.success(articleService.listByUser(userId));
        }
        if (status != null) {
            return ApiResponse.success(articleService.listByStatus(status));
        }
        return ApiResponse.success(articleService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<Article> getById(@PathVariable Long id) {
        return ApiResponse.success(articleService.getById(id));
    }

    @PostMapping
    public ApiResponse<Article> create(@RequestBody Article article) {
        articleService.save(article);
        return ApiResponse.success("创建成功", article);
    }

    @PutMapping("/{id}")
    public ApiResponse<Article> update(@PathVariable Long id, @RequestBody Article article) {
        article.setId(id);
        articleService.updateById(article);
        return ApiResponse.success("更新成功", article);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        articleService.removeById(id);
        return ApiResponse.success("删除成功", null);
    }
}
