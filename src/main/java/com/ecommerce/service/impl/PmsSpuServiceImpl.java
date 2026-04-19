package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.PmsSpu;
import com.ecommerce.mapper.PmsSpuMapper;
import com.ecommerce.service.PmsSpuService;
import org.springframework.stereotype.Service;

/**
 * 商品SPU Service实现
 */
@Service
public class PmsSpuServiceImpl extends ServiceImpl<PmsSpuMapper, PmsSpu> implements PmsSpuService {
}
