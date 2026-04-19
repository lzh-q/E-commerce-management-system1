package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.entity.UmsMember;
import com.ecommerce.service.UmsMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * 会员控制器
 */
@Tag(name = "会员管理")
@RestController
@RequestMapping("/member")
@RequiredArgsConstructor
public class UmsMemberController {
    
    private final UmsMemberService memberService;
    
    @Operation(summary = "分页查询会员列表")
    @GetMapping("/page")
    public Result<Page<UmsMember>> pageMembers(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String mobile) {
        Page<UmsMember> page = memberService.pageMembers(pageNum, pageSize, mobile);
        return Result.success(page);
    }
    
    @Operation(summary = "根据ID查询会员详情")
    @GetMapping("/{id}")
    public Result<UmsMember> getMember(@PathVariable Long id) {
        UmsMember member = memberService.getById(id);
        return Result.success(member);
    }
    
    @Operation(summary = "调整积分")
    @PutMapping("/{id}/points")
    public Result<Void> updatePoints(@PathVariable Long id, @RequestParam Integer points) {
        memberService.updatePoints(id, points);
        return Result.success();
    }
    
    @Operation(summary = "调整余额")
    @PutMapping("/{id}/balance")
    public Result<Void> updateBalance(@PathVariable Long id, @RequestParam BigDecimal amount) {
        memberService.updateBalance(id, amount);
        return Result.success();
    }
    
    @Operation(summary = "修改会员状态")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        memberService.updateStatus(id, status);
        return Result.success();
    }
}
