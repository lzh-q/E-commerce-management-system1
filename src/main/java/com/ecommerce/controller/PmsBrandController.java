package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.entity.PmsBrand;
import com.ecommerce.service.PmsBrandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 品牌控制器
 */
@Tag(name = "品牌管理")
@RestController
@RequestMapping("/goods/brand")
@RequiredArgsConstructor
public class PmsBrandController {
    
    private final PmsBrandService brandService;
    
    @Operation(summary = "分页查询品牌列表")
    @GetMapping("/page")
    public Result<Page<PmsBrand>> pageBrands(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name) {
        Page<PmsBrand> page = brandService.pageBrands(pageNum, pageSize, name);
        return Result.success(page);
    }
    
    @Operation(summary = "新增品牌")
    @PostMapping
    public Result<Void> addBrand(@RequestBody PmsBrand brand) {
        brandService.addBrand(brand);
        return Result.success();
    }
    
    @Operation(summary = "更新品牌")
    @PutMapping
    public Result<Void> updateBrand(@RequestBody PmsBrand brand) {
        brandService.updateBrand(brand);
        return Result.success();
    }
    
    @Operation(summary = "删除品牌")
    @DeleteMapping("/{id}")
    public Result<Void> deleteBrand(@PathVariable Long id) {
        brandService.deleteBrand(id);
        return Result.success();
    }
}
