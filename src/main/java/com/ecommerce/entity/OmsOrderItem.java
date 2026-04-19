package com.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 订单商品明细实体
 */
@Data
@TableName("oms_order_item")
public class OmsOrderItem implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 订单ID
     */
    private Long orderId;
    
    /**
     * 订单号
     */
    private String orderSn;
    
    /**
     * 商品SPU ID
     */
    private Long spuId;
    
    /**
     * 商品SKU ID
     */
    private Long skuId;
    
    /**
     * 商品名称
     */
    private String spuName;
    
    /**
     * SKU规格
     */
    private String skuSpecs;
    
    /**
     * SKU图片
     */
    private String skuImage;
    
    /**
     * 商品价格
     */
    private java.math.BigDecimal price;
    
    /**
     * 购买数量
     */
    private Integer quantity;
    
    /**
     * 小计金额
     */
    private java.math.BigDecimal totalAmount;
    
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
