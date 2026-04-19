package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.common.ResultCode;
import com.ecommerce.entity.OmsOrderAftersale;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.mapper.OmsOrderAftersaleMapper;
import com.ecommerce.service.OmsOrderAftersaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

/**
 * 售后订单Service实现
 */
@Service
@RequiredArgsConstructor
public class OmsOrderAftersaleServiceImpl extends ServiceImpl<OmsOrderAftersaleMapper, OmsOrderAftersale> implements OmsOrderAftersaleService {
    
    @Override
    public Page<OmsOrderAftersale> pageAftersales(int pageNum, int pageSize, String orderSn, Integer status) {
        Page<OmsOrderAftersale> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OmsOrderAftersale> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(orderSn)) {
            wrapper.like(OmsOrderAftersale::getOrderSn, orderSn);
        }
        if (status != null) {
            wrapper.eq(OmsOrderAftersale::getStatus, status);
        }
        
        wrapper.orderByDesc(OmsOrderAftersale::getCreateTime);
        return this.page(page, wrapper);
    }
    
    @Override
    public boolean approveAftersale(Long id, String remark) {
        OmsOrderAftersale aftersale = this.getById(id);
        if (aftersale == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        if (aftersale.getStatus() != 0) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "该售后申请已处理");
        }
        
        aftersale.setStatus(1); // 已同意
        aftersale.setHandleRemark(remark);
        aftersale.setHandleTime(LocalDateTime.now());
        return this.updateById(aftersale);
    }
    
    @Override
    public boolean rejectAftersale(Long id, String remark) {
        OmsOrderAftersale aftersale = this.getById(id);
        if (aftersale == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        if (aftersale.getStatus() != 0) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "该售后申请已处理");
        }
        
        aftersale.setStatus(2); // 已拒绝
        aftersale.setHandleRemark(remark);
        aftersale.setHandleTime(LocalDateTime.now());
        return this.updateById(aftersale);
    }
    
    @Override
    public boolean completeAftersale(Long id) {
        OmsOrderAftersale aftersale = this.getById(id);
        if (aftersale == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        
        if (aftersale.getStatus() != 1) {
            throw new BusinessException(ResultCode.ERROR.getCode(), "只有已同意的售后才能完成");
        }
        
        aftersale.setStatus(3); // 已完成
        return this.updateById(aftersale);
    }
}
