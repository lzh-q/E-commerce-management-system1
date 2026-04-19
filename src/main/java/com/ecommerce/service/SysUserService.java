package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.LoginResponse;
import com.ecommerce.entity.SysUser;

/**
 * 系统用户服务接口
 */
public interface SysUserService extends IService<SysUser> {
    
    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest loginRequest);
    
    /**
     * 获取用户信息
     */
    SysUser getUserInfo(Long userId);
    
    /**
     * 分页查询用户列表
     */
    Page<SysUser> pageUsers(int pageNum, int pageSize, String username, Integer status);
    
    /**
     * 新增用户
     */
    boolean addUser(SysUser user);
    
    /**
     * 更新用户
     */
    boolean updateUser(SysUser user);
    
    /**
     * 删除用户
     */
    boolean deleteUser(Long id);
    
    /**
     * 重置密码
     */
    boolean resetPassword(Long id, String newPassword);
    
    /**
     * 修改密码（需要验证旧密码）
     */
    void changePassword(Long userId, String oldPassword, String newPassword);
    
    /**
     * 修改用户状态
     */
    boolean updateStatus(Long id, Integer status);
}
