package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.entity.OmsOrderAftersale;
import com.ecommerce.service.OmsOrderAftersaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 售后管理Controller
 */
@Tag(name = "售后管理", description = "订单售后相关接口")
@RestController
@RequestMapping("/order/aftersale")
@RequiredArgsConstructor
public class OmsOrderAftersaleController {
    
    private final OmsOrderAftersaleService aftersaleService;
    
    @Operation(summary = "分页查询售后列表")
    @GetMapping("/page")
    public Result<Page<OmsOrderAftersale>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String orderSn,
            @RequestParam(required = false) Integer status) {
        Page<OmsOrderAftersale> page = aftersaleService.pageAftersales(pageNum, pageSize, orderSn, status);
        return Result.success(page);
    }
    
    @Operation(summary = "根据ID查询售后详情")
    @GetMapping("/{id}")
    public Result<OmsOrderAftersale> getById(@PathVariable Long id) {
        OmsOrderAftersale aftersale = aftersaleService.getById(id);
        return Result.success(aftersale);
    }
    
    @Operation(summary = "同意售后申请")
    @PutMapping("/{id}/approve")
    public Result<Void> approve(@PathVariable Long id, @RequestBody HandleRequest request) {
        aftersaleService.approveAftersale(id, request.getRemark());
        return Result.success();
    }
    
    @Operation(summary = "拒绝售后申请")
    @PutMapping("/{id}/reject")
    public Result<Void> reject(@PathVariable Long id, @RequestBody HandleRequest request) {
        aftersaleService.rejectAftersale(id, request.getRemark());
        return Result.success();
    }
    
    @Operation(summary = "完成售后")
    @PutMapping("/{id}/complete")
    public Result<Void> complete(@PathVariable Long id) {
        aftersaleService.completeAftersale(id);
        return Result.success();
    }
    
    /**
     * 处理请求
     */
    @Data
    public static class HandleRequest {
        private String remark;
    }
}
