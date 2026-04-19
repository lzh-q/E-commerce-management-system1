package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.entity.SmsCoupon;
import com.ecommerce.service.SmsCouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 优惠券控制器
 */
@Tag(name = "优惠券管理")
@RestController
@RequestMapping("/marketing/coupon")
@RequiredArgsConstructor
public class SmsCouponController {
    
    private final SmsCouponService couponService;
    
    @Operation(summary = "分页查询优惠券列表")
    @GetMapping("/page")
    public Result<Page<SmsCoupon>> pageCoupons(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name) {
        Page<SmsCoupon> page = couponService.pageCoupons(pageNum, pageSize, name);
        return Result.success(page);
    }
    
    @Operation(summary = "新增优惠券")
    @PostMapping
    public Result<Void> addCoupon(@RequestBody SmsCoupon coupon) {
        couponService.addCoupon(coupon);
        return Result.success();
    }
    
    @Operation(summary = "更新优惠券")
    @PutMapping
    public Result<Void> updateCoupon(@RequestBody SmsCoupon coupon) {
        couponService.updateCoupon(coupon);
        return Result.success();
    }
    
    @Operation(summary = "删除优惠券")
    @DeleteMapping("/{id}")
    public Result<Void> deleteCoupon(@PathVariable Long id) {
        couponService.deleteCoupon(id);
        return Result.success();
    }
}
