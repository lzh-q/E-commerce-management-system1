package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.SysMenu;
import com.ecommerce.mapper.SysMenuMapper;
import com.ecommerce.service.SysMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 菜单Service实现
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {
    
    @Override
    public List<SysMenu> getMenuTree() {
        // 查询所有菜单
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> allMenus = this.list(wrapper);
        
        // 构建树形结构
        return buildTree(allMenus, 0L);
    }
    
    @Override
    public List<SysMenu> getMenuTreeByUserId(Long userId) {
        // 根据用户ID查询菜单
        List<SysMenu> menus = getBaseMapper().selectMenusByUserId(userId);
        
        // 构建树形结构
        return buildTree(menus, 0L);
    }
    
    @Override
    public boolean addMenu(SysMenu menu) {
        return this.save(menu);
    }
    
    @Override
    public boolean updateMenu(SysMenu menu) {
        return this.updateById(menu);
    }
    
    @Override
    public boolean deleteMenu(Long id) {
        // 检查是否有子菜单
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getParentId, id);
        long count = this.count(wrapper);
        if (count > 0) {
            throw new RuntimeException("存在子菜单，无法删除");
        }
        
        return this.removeById(id);
    }
    
    /**
     * 构建菜单树
     */
    private List<SysMenu> buildTree(List<SysMenu> menus, Long parentId) {
        return menus.stream()
                .filter(menu -> menu.getParentId().equals(parentId))
                .peek(menu -> menu.setChildren(buildTree(menus, menu.getId())))
                .collect(Collectors.toList());
    }
}
