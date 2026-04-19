package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.PmsBrand;

/**
 * 品牌服务接口
 */
public interface PmsBrandService extends IService<PmsBrand> {
    
    Page<PmsBrand> pageBrands(int pageNum, int pageSize, String name);
    
    boolean addBrand(PmsBrand brand);
    
    boolean updateBrand(PmsBrand brand);
    
    boolean deleteBrand(Long id);
}
