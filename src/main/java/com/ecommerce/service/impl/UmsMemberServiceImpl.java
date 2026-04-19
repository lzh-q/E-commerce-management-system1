package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.common.ResultCode;
import com.ecommerce.entity.UmsMember;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.mapper.UmsMemberMapper;
import com.ecommerce.service.UmsMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 会员Service实现
 */
@Service
@RequiredArgsConstructor
public class UmsMemberServiceImpl extends ServiceImpl<UmsMemberMapper, UmsMember> implements UmsMemberService {
    
    @Override
    public Page<UmsMember> pageMembers(int pageNum, int pageSize, String mobile) {
        Page<UmsMember> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<UmsMember> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(mobile)) {
            wrapper.like(UmsMember::getMobile, mobile);
        }
        
        wrapper.orderByDesc(UmsMember::getCreateTime);
        return this.page(page, wrapper);
    }
    
    @Override
    public boolean updatePoints(Long id, Integer points) {
        UmsMember member = this.getById(id);
        if (member == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        member.setPoints(member.getPoints() + points);
        return this.updateById(member);
    }
    
    @Override
    public boolean updateBalance(Long id, java.math.BigDecimal balance) {
        UmsMember member = this.getById(id);
        if (member == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        member.setBalance(member.getBalance().add(balance));
        return this.updateById(member);
    }
    
    @Override
    public boolean updateStatus(Long id, Integer status) {
        UmsMember member = this.getById(id);
        if (member == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        member.setStatus(status);
        return this.updateById(member);
    }
}
