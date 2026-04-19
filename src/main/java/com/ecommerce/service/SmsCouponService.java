package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.SmsCoupon;

/**
 * 优惠券服务接口
 */
public interface SmsCouponService extends IService<SmsCoupon> {
    
    Page<SmsCoupon> pageCoupons(int pageNum, int pageSize, String name);
    
    boolean addCoupon(SmsCoupon coupon);
    
    boolean updateCoupon(SmsCoupon coupon);
    
    boolean deleteCoupon(Long id);
}
