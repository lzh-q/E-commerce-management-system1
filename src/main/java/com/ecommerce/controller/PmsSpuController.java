package com.ecommerce.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.PageResult;
import com.ecommerce.common.Result;
import com.ecommerce.entity.PmsSpu;
import com.ecommerce.service.PmsSpuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品管理Controller
 */
@Tag(name = "商品管理", description = "商品SPU相关接口")
@RestController
@RequestMapping("/goods/spu")
@RequiredArgsConstructor
public class PmsSpuController {
    
    private final PmsSpuService spuService;
    
    @Operation(summary = "分页查询商品列表")
    @PostMapping("/page")
    public Result<PageResult<PmsSpu>> page(@RequestBody SpuQueryRequest request) {
        Page<PmsSpu> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<PmsSpu> wrapper = new LambdaQueryWrapper<>();
        
        // 条件查询
        if (request.getName() != null && !request.getName().isEmpty()) {
            wrapper.like(PmsSpu::getName, request.getName());
        }
        if (request.getCategoryId() != null) {
            wrapper.eq(PmsSpu::getCategoryId, request.getCategoryId());
        }
        if (request.getPublishStatus() != null) {
            wrapper.eq(PmsSpu::getPublishStatus, request.getPublishStatus());
        }
        
        wrapper.orderByDesc(PmsSpu::getCreateTime);
        
        Page<PmsSpu> result = spuService.page(page, wrapper);
        PageResult<PmsSpu> pageResult = new PageResult<>(
                result.getRecords(),
                result.getTotal(),
                result.getCurrent(),
                result.getSize()
        );
        
        return Result.success(pageResult);
    }
    
    @Operation(summary = "根据ID查询商品详情")
    @GetMapping("/{id}")
    public Result<PmsSpu> getById(@PathVariable Long id) {
        PmsSpu spu = spuService.getById(id);
        return Result.success(spu);
    }
    
    @Operation(summary = "新增商品")
    @PostMapping
    public Result<Void> add(@RequestBody PmsSpu spu) {
        spuService.save(spu);
        return Result.success("新增成功", null);
    }
    
    @Operation(summary = "更新商品")
    @PutMapping
    public Result<Void> update(@RequestBody PmsSpu spu) {
        spuService.updateById(spu);
        return Result.success("更新成功", null);
    }
    
    @Operation(summary = "删除商品")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        spuService.removeById(id);
        return Result.success("删除成功", null);
    }
    
    @Operation(summary = "商品上下架")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody StatusRequest request) {
        // 先查询完整的商品信息
        PmsSpu spu = spuService.getById(id);
        if (spu == null) {
            return Result.error("商品不存在");
        }
        
        // 只修改状态字段
        spu.setPublishStatus(request.getPublishStatus());
        boolean success = spuService.updateById(spu);
        
        if (success) {
            return Result.success();
        } else {
            return Result.error("操作失败");
        }
    }
    
    /**
     * 商品查询请求
     */
    @lombok.Data
    static class SpuQueryRequest {
        private Integer pageNum = 1;
        private Integer pageSize = 10;
        private String name;
        private Long categoryId;
        private Integer publishStatus;
    }
    
    /**
     * 状态更新请求
     */
    @lombok.Data
    static class StatusRequest {
        private Integer publishStatus;
    }
}
