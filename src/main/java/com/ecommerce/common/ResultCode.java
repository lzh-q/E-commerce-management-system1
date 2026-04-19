package com.ecommerce.common;

import lombok.Getter;

/**
 * 响应状态码枚举
 */
@Getter
public enum ResultCode {
    
    /**
     * 成功
     */
    SUCCESS(200, "操作成功"),
    
    /**
     * 失败
     */
    ERROR(500, "操作失败"),
    
    /**
     * 参数校验失败
     */
    VALIDATE_FAILED(400, "参数校验失败"),
    
    /**
     * 未授权
     */
    UNAUTHORIZED(401, "未授权，请先登录"),
    
    /**
     * 无权限
     */
    FORBIDDEN(403, "无权限访问"),
    
    /**
     * 资源不存在
     */
    NOT_FOUND(404, "资源不存在"),
    
    /**
     * 用户名或密码错误
     */
    LOGIN_ERROR(401, "用户名或密码错误"),
    
    /**
     * 账号已禁用
     */
    ACCOUNT_DISABLED(403, "账号已禁用"),
    
    /**
     * Token过期
     */
    TOKEN_EXPIRED(401, "Token已过期，请重新登录"),
    
    /**
     * Token无效
     */
    TOKEN_INVALID(401, "Token无效");
    
    private final Integer code;
    private final String message;
    
    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
