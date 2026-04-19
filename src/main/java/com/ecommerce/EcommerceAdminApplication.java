package com.ecommerce;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 电商后台管理系统启动类
 */
@SpringBootApplication(exclude = {
    org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration.class,
    org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration.class
})
@MapperScan("com.ecommerce.mapper")
public class EcommerceAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceAdminApplication.class, args);
        System.out.println("===========================================");
        System.out.println("   电商后台管理系统启动成功！");
        System.out.println("   API文档地址: http://localhost:8080/api/v1/doc.html");
        System.out.println("===========================================");
    }
}
