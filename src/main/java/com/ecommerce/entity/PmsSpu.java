package com.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品SPU实体
 */
@Data
@TableName("pms_spu")
public class PmsSpu implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 商品标题
     */
    private String name;
    
    /**
     * 副标题
     */
    private String subtitle;
    
    /**
     * 分类ID
     */
    private Long categoryId;
    
    /**
     * 品牌ID
     */
    private Long brandId;
    
    /**
     * 封面图片
     */
    private String coverImage;
    
    /**
     * 商品图片列表JSON
     */
    private String images;
    
    /**
     * 商品详情
     */
    private String description;
    
    /**
     * 上架状态 0:下架 1:上架
     */
    private Integer publishStatus;
    
    /**
     * 默认SKU ID
     */
    private Long defaultSkuId;
    
    /**
     * 最低价格
     */
    private BigDecimal minPrice;
    
    /**
     * 最高价格
     */
    private BigDecimal maxPrice;
    
    /**
     * 销量
     */
    private Integer saleCount;
    
    /**
     * 浏览量
     */
    private Integer viewCount;
    
    /**
     * 逻辑删除
     */
    @TableLogic
    private Integer isDeleted;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
