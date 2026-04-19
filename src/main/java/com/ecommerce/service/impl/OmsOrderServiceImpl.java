package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.OmsOrder;
import com.ecommerce.mapper.OmsOrderMapper;
import com.ecommerce.service.OmsOrderService;
import org.springframework.stereotype.Service;

/**
 * 订单Service实现
 */
@Service
public class OmsOrderServiceImpl extends ServiceImpl<OmsOrderMapper, OmsOrder> implements OmsOrderService {
}
