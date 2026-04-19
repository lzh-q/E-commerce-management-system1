package com.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 售后订单实体
 */
@Data
@TableName("oms_order_aftersale")
public class OmsOrderAftersale implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 订单号
     */
    private String orderSn;
    
    /**
     * 订单ID
     */
    private Long orderId;
    
    /**
     * 商品SPU ID
     */
    private Long spuId;
    
    /**
     * 商品名称
     */
    private String spuName;
    
    /**
     * 退款金额
     */
    private BigDecimal refundAmount;
    
    /**
     * 退款原因
     */
    private String reason;
    
    /**
     * 退款说明
     */
    private String description;
    
    /**
     * 凭证图片JSON
     */
    private String evidenceImages;
    
    /**
     * 状态 0:申请中 1:已同意 2:已拒绝 3:已完成
     */
    private Integer status;
    
    /**
     * 处理备注
     */
    private String handleRemark;
    
    /**
     * 处理时间
     */
    private LocalDateTime handleTime;
    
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
