package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.SysRole;

import java.util.List;

/**
 * 角色服务接口
 */
public interface SysRoleService extends IService<SysRole> {
    
    /**
     * 分页查询角色列表
     */
    Page<SysRole> pageRoles(int pageNum, int pageSize, String roleName, Integer status);
    
    /**
     * 新增角色
     */
    boolean addRole(SysRole role);
    
    /**
     * 更新角色
     */
    boolean updateRole(SysRole role);
    
    /**
     * 删除角色
     */
    boolean deleteRole(Long id);
    
    /**
     * 分配菜单权限
     */
    boolean assignMenus(Long roleId, List<Long> menuIds);
    
    /**
     * 查询角色的菜单ID列表
     */
    List<Long> getMenuIdsByRoleId(Long roleId);
}
