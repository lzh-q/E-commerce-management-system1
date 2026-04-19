package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.entity.SysUser;
import com.ecommerce.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 系统用户控制器
 */
@Tag(name = "系统用户管理")
@RestController
@RequestMapping("/system/user")
@RequiredArgsConstructor
public class SysUserController {
    
    private final SysUserService sysUserService;
    
    @Operation(summary = "分页查询用户列表")
    @GetMapping("/page")
    public Result<Page<SysUser>> pageUsers(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) Integer status) {
        Page<SysUser> page = sysUserService.pageUsers(pageNum, pageSize, username, status);
        return Result.success(page);
    }
    
    @Operation(summary = "根据ID查询用户")
    @GetMapping("/{id}")
    public Result<SysUser> getUser(@PathVariable Long id) {
        SysUser user = sysUserService.getUserInfo(id);
        return Result.success(user);
    }
    
    @Operation(summary = "新增用户")
    @PostMapping
    public Result<Void> addUser(@RequestBody SysUser user) {
        sysUserService.addUser(user);
        return Result.success();
    }
    
    @Operation(summary = "更新用户")
    @PutMapping
    public Result<Void> updateUser(@RequestBody SysUser user) {
        sysUserService.updateUser(user);
        return Result.success();
    }
    
    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        sysUserService.deleteUser(id);
        return Result.success();
    }
    
    @Operation(summary = "重置密码")
    @PutMapping("/{id}/reset-password")
    public Result<Void> resetPassword(@PathVariable Long id, @RequestParam String newPassword) {
        sysUserService.resetPassword(id, newPassword);
        return Result.success();
    }
    
    @Operation(summary = "修改用户状态")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysUserService.updateStatus(id, status);
        return Result.success();
    }
}
