package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.PmsBrand;
import com.ecommerce.mapper.PmsBrandMapper;
import com.ecommerce.service.PmsBrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 品牌Service实现
 */
@Service
@RequiredArgsConstructor
public class PmsBrandServiceImpl extends ServiceImpl<PmsBrandMapper, PmsBrand> implements PmsBrandService {
    
    @Override
    public Page<PmsBrand> pageBrands(int pageNum, int pageSize, String name) {
        Page<PmsBrand> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PmsBrand> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like(PmsBrand::getName, name);
        }
        
        wrapper.orderByAsc(PmsBrand::getSort);
        return this.page(page, wrapper);
    }
    
    @Override
    public boolean addBrand(PmsBrand brand) {
        return this.save(brand);
    }
    
    @Override
    public boolean updateBrand(PmsBrand brand) {
        return this.updateById(brand);
    }
    
    @Override
    public boolean deleteBrand(Long id) {
        return this.removeById(id);
    }
}
