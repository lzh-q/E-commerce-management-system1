package com.ecommerce.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码生成工具（仅用于开发测试）
 */
public class PasswordGenerator {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 生成几个常用密码的哈希值
        String[] passwords = {"admin123", "123456", "password", "test123"};
        
        System.out.println("===== BCrypt密码哈希值 =====\n");
        for (String pwd : passwords) {
            String hash = encoder.encode(pwd);
            System.out.println("密码: " + pwd);
            System.out.println("哈希: " + hash);
            System.out.println();
        }
        
        System.out.println("===== SQL更新语句 =====\n");
        for (String pwd : passwords) {
            String hash = encoder.encode(pwd);
            System.out.println("-- 密码: " + pwd);
            System.out.println("UPDATE sys_user SET password = '" + hash + "' WHERE username = 'admin';");
            System.out.println();
        }
    }
}
