package com.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecommerce.entity.OmsOrderItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 订单商品明细Mapper
 */
@Mapper
public interface OmsOrderItemMapper extends BaseMapper<OmsOrderItem> {
    
    /**
     * 根据订单ID查询订单商品列表
     */
    List<OmsOrderItem> selectByOrderId(Long orderId);
}
