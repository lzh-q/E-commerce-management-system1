package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.SysMenu;

import java.util.List;

/**
 * 菜单服务接口
 */
public interface SysMenuService extends IService<SysMenu> {
    
    /**
     * 获取菜单树
     */
    List<SysMenu> getMenuTree();
    
    /**
     * 根据用户ID获取菜单树
     */
    List<SysMenu> getMenuTreeByUserId(Long userId);
    
    /**
     * 新增菜单
     */
    boolean addMenu(SysMenu menu);
    
    /**
     * 更新菜单
     */
    boolean updateMenu(SysMenu menu);
    
    /**
     * 删除菜单
     */
    boolean deleteMenu(Long id);
}
