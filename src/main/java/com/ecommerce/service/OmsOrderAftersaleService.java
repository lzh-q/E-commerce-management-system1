package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.OmsOrderAftersale;

/**
 * 售后订单服务接口
 */
public interface OmsOrderAftersaleService extends IService<OmsOrderAftersale> {
    
    Page<OmsOrderAftersale> pageAftersales(int pageNum, int pageSize, String orderSn, Integer status);
    
    boolean approveAftersale(Long id, String remark);
    
    boolean rejectAftersale(Long id, String remark);
    
    boolean completeAftersale(Long id);
}
