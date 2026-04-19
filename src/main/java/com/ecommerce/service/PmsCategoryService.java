package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecommerce.entity.PmsCategory;

import java.util.List;

/**
 * 商品分类服务接口
 */
public interface PmsCategoryService extends IService<PmsCategory> {
    
    /**
     * 获取分类树
     */
    List<PmsCategory> getCategoryTree();
    
    /**
     * 新增分类
     */
    boolean addCategory(PmsCategory category);
    
    /**
     * 更新分类
     */
    boolean updateCategory(PmsCategory category);
    
    /**
     * 删除分类
     */
    boolean deleteCategory(Long id);
}
