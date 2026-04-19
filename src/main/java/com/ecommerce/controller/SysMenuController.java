package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.entity.SysMenu;
import com.ecommerce.service.SysMenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单控制器
 */
@Tag(name = "菜单管理")
@RestController
@RequestMapping("/system/menu")
@RequiredArgsConstructor
public class SysMenuController {
    
    private final SysMenuService sysMenuService;
    
    @Operation(summary = "获取菜单树")
    @GetMapping("/tree")
    public Result<List<SysMenu>> getMenuTree() {
        List<SysMenu> menuTree = sysMenuService.getMenuTree();
        return Result.success(menuTree);
    }
    
    @Operation(summary = "根据用户ID获取菜单树")
    @GetMapping("/user/{userId}")
    public Result<List<SysMenu>> getMenuTreeByUserId(@PathVariable Long userId) {
        List<SysMenu> menuTree = sysMenuService.getMenuTreeByUserId(userId);
        return Result.success(menuTree);
    }
    
    @Operation(summary = "新增菜单")
    @PostMapping
    public Result<Void> addMenu(@RequestBody SysMenu menu) {
        sysMenuService.addMenu(menu);
        return Result.success();
    }
    
    @Operation(summary = "更新菜单")
    @PutMapping
    public Result<Void> updateMenu(@RequestBody SysMenu menu) {
        sysMenuService.updateMenu(menu);
        return Result.success();
    }
    
    @Operation(summary = "删除菜单")
    @DeleteMapping("/{id}")
    public Result<Void> deleteMenu(@PathVariable Long id) {
        sysMenuService.deleteMenu(id);
        return Result.success();
    }
}
