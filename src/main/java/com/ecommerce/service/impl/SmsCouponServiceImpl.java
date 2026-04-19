package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.SmsCoupon;
import com.ecommerce.mapper.SmsCouponMapper;
import com.ecommerce.service.SmsCouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 优惠券Service实现
 */
@Service
@RequiredArgsConstructor
public class SmsCouponServiceImpl extends ServiceImpl<SmsCouponMapper, SmsCoupon> implements SmsCouponService {
    
    @Override
    public Page<SmsCoupon> pageCoupons(int pageNum, int pageSize, String name) {
        Page<SmsCoupon> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SmsCoupon> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like(SmsCoupon::getName, name);
        }
        
        wrapper.orderByDesc(SmsCoupon::getCreateTime);
        return this.page(page, wrapper);
    }
    
    @Override
    public boolean addCoupon(SmsCoupon coupon) {
        coupon.setUsedCount(0);
        return this.save(coupon);
    }
    
    @Override
    public boolean updateCoupon(SmsCoupon coupon) {
        return this.updateById(coupon);
    }
    
    @Override
    public boolean deleteCoupon(Long id) {
        return this.removeById(id);
    }
}
