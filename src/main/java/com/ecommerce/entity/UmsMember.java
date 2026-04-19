package com.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员实体
 */
@Data
@TableName("ums_member")
public class UmsMember implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 会员昵称
     */
    private String nickname;
    
    /**
     * 手机号
     */
    private String mobile;
    
    /**
     * 头像
     */
    private String avatar;
    
    /**
     * 性别 0:未知 1:男 2:女
     */
    private Integer gender;
    
    /**
     * 积分
     */
    private Integer points;
    
    /**
     * 余额
     */
    private BigDecimal balance;
    
    /**
     * 状态 1:正常 0:禁用
     */
    private Integer status;
    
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
