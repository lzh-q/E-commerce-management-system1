package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.common.ResultCode;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.LoginResponse;
import com.ecommerce.entity.SysUser;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.mapper.SysUserMapper;
import com.ecommerce.service.SysUserService;
import com.ecommerce.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.List;

/**
 * 系统用户Service实现
 */
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        // 查询用户
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, loginRequest.getUsername());
        SysUser user = this.getOne(wrapper);
        
        // 验证用户是否存在
        if (user == null) {
            throw new BusinessException(ResultCode.LOGIN_ERROR);
        }
        
        // 验证用户状态
        if (user.getStatus() == 0) {
            throw new BusinessException(ResultCode.ACCOUNT_DISABLED);
        }
        
        // 验证密码
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_ERROR);
        }
        
        // 生成Token
        String token = jwtUtils.generateToken(user.getUsername());
        
        // 构建响应（临时返回空权限和菜单，后续完善）
        List<String> permissions = Collections.singletonList("*:*:*");
        
        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .avatar(user.getAvatar())
                .permissions(permissions)
                .menus(Collections.emptyList())
                .build();
    }
    
    @Override
    public SysUser getUserInfo(Long userId) {
        SysUser user = this.getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        // 清除敏感信息
        user.setPassword(null);
        return user;
    }
    
    @Override
    public Page<SysUser> pageUsers(int pageNum, int pageSize, String username, Integer status) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(username)) {
            wrapper.like(SysUser::getUsername, username);
        }
        if (status != null) {
            wrapper.eq(SysUser::getStatus, status);
        }
        
        wrapper.orderByDesc(SysUser::getCreateTime);
        Page<SysUser> result = this.page(page, wrapper);
        
        // 清除密码字段
        result.getRecords().forEach(user -> user.setPassword(null));
        return result;
    }
    
    @Override
    public boolean addUser(SysUser user) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, user.getUsername());
        if (this.count(wrapper) > 0) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "用户名已存在");
        }
        
        // 加密密码
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            user.setPassword(passwordEncoder.encode("123456")); // 默认密码
        }
        
        return this.save(user);
    }
    
    @Override
    public boolean updateUser(SysUser user) {
        SysUser existingUser = this.getById(user.getId());
        if (existingUser == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        // 不允许修改用户名
        user.setUsername(existingUser.getUsername());
        
        // 如果传了密码则更新
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            user.setPassword(existingUser.getPassword());
        }
        
        return this.updateById(user);
    }
    
    @Override
    public boolean deleteUser(Long id) {
        return this.removeById(id);
    }
    
    @Override
    public boolean resetPassword(Long id, String newPassword) {
        SysUser user = this.getById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        return this.updateById(user);
    }
    
    @Override
    public void changePassword(Long userId, String oldPassword, String newPassword) {
        // 查询用户
        SysUser user = this.getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        // 验证旧密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "旧密码错误");
        }
        
        // 验证新密码长度
        if (newPassword == null || newPassword.length() < 6) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "新密码长度不能少于6位");
        }
        
        // 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        this.updateById(user);
    }
    
    @Override
    public boolean updateStatus(Long id, Integer status) {
        SysUser user = this.getById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        user.setStatus(status);
        return this.updateById(user);
    }
}
