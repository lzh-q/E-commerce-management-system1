package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.entity.PmsCategory;
import com.ecommerce.service.PmsCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品分类控制器
 */
@Tag(name = "商品分类管理")
@RestController
@RequestMapping("/goods/category")
@RequiredArgsConstructor
public class PmsCategoryController {
    
    private final PmsCategoryService categoryService;
    
    @Operation(summary = "获取分类树")
    @GetMapping("/tree")
    public Result<List<PmsCategory>> getCategoryTree() {
        List<PmsCategory> tree = categoryService.getCategoryTree();
        return Result.success(tree);
    }
    
    @Operation(summary = "新增分类")
    @PostMapping
    public Result<Void> addCategory(@RequestBody PmsCategory category) {
        categoryService.addCategory(category);
        return Result.success();
    }
    
    @Operation(summary = "更新分类")
    @PutMapping
    public Result<Void> updateCategory(@RequestBody PmsCategory category) {
        categoryService.updateCategory(category);
        return Result.success();
    }
    
    @Operation(summary = "删除分类")
    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return Result.success();
    }
}
