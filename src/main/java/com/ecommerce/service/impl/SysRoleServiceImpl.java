package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.common.ResultCode;
import com.ecommerce.entity.SysRole;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.mapper.SysRoleMapper;
import com.ecommerce.service.SysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 角色Service实现
 */
@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
    
    @Override
    public Page<SysRole> pageRoles(int pageNum, int pageSize, String roleName, Integer status) {
        Page<SysRole> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(roleName)) {
            wrapper.like(SysRole::getRoleName, roleName);
        }
        if (status != null) {
            wrapper.eq(SysRole::getStatus, status);
        }
        
        wrapper.orderByDesc(SysRole::getCreateTime);
        return this.page(page, wrapper);
    }
    
    @Override
    public boolean addRole(SysRole role) {
        // 检查角色编码是否已存在
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRole::getRoleCode, role.getRoleCode());
        if (this.count(wrapper) > 0) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "角色编码已存在");
        }
        
        return this.save(role);
    }
    
    @Override
    public boolean updateRole(SysRole role) {
        return this.updateById(role);
    }
    
    @Override
    public boolean deleteRole(Long id) {
        return this.removeById(id);
    }
    
    @Override
    @Transactional
    public boolean assignMenus(Long roleId, List<Long> menuIds) {
        // TODO: 实现角色菜单关联
        return true;
    }
    
    @Override
    public List<Long> getMenuIdsByRoleId(Long roleId) {
        // TODO: 查询角色的菜单ID列表
        return List.of();
    }
}
