package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecommerce.entity.PmsCategory;
import com.ecommerce.mapper.PmsCategoryMapper;
import com.ecommerce.service.PmsCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品分类Service实现
 */
@Service
@RequiredArgsConstructor
public class PmsCategoryServiceImpl extends ServiceImpl<PmsCategoryMapper, PmsCategory> implements PmsCategoryService {
    
    @Override
    public List<PmsCategory> getCategoryTree() {
        LambdaQueryWrapper<PmsCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(PmsCategory::getSort);
        List<PmsCategory> allCategories = this.list(wrapper);
        
        return buildTree(allCategories, 0L);
    }
    
    @Override
    public boolean addCategory(PmsCategory category) {
        // 计算层级
        if (category.getParentId() == null || category.getParentId() == 0) {
            category.setLevel(1);
        } else {
            PmsCategory parent = this.getById(category.getParentId());
            if (parent != null) {
                category.setLevel(parent.getLevel() + 1);
            }
        }
        
        return this.save(category);
    }
    
    @Override
    public boolean updateCategory(PmsCategory category) {
        return this.updateById(category);
    }
    
    @Override
    public boolean deleteCategory(Long id) {
        // 检查是否有子分类
        LambdaQueryWrapper<PmsCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsCategory::getParentId, id);
        long count = this.count(wrapper);
        if (count > 0) {
            throw new RuntimeException("存在子分类，无法删除");
        }
        
        return this.removeById(id);
    }
    
    private List<PmsCategory> buildTree(List<PmsCategory> categories, Long parentId) {
        return categories.stream()
                .filter(cat -> cat.getParentId().equals(parentId))
                .peek(cat -> cat.setChildren(buildTree(categories, cat.getId())))
                .collect(Collectors.toList());
    }
}
