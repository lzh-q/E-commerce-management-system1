package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.UmsMember;

/**
 * 会员服务接口
 */
public interface UmsMemberService extends IService<UmsMember> {
    
    Page<UmsMember> pageMembers(int pageNum, int pageSize, String mobile);
    
    boolean updatePoints(Long id, Integer points);
    
    boolean updateBalance(Long id, java.math.BigDecimal balance);
    
    boolean updateStatus(Long id, Integer status);
}
