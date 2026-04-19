package com.ecommerce.controller;

import com.ecommerce.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

/**
 * 数据统计控制器
 */
@Tag(name = "数据统计")
@RestController
@RequestMapping("/data")
@RequiredArgsConstructor
public class DataStatisticsController {
    
    @Operation(summary = "获取销售统计数据")
    @GetMapping("/sales/summary")
    public Result<Map<String, Object>> getSalesSummary(@RequestParam(required = false) String timeRange) {
        Map<String, Object> data = new HashMap<>();
        
        // TODO: 从数据库查询真实数据
        data.put("totalSales", new BigDecimal("123456.00"));
        data.put("totalOrders", 1234);
        data.put("avgOrderAmount", new BigDecimal("99.90"));
        data.put("conversionRate", 0.89);
        
        return Result.success(data);
    }
    
    @Operation(summary = "获取销售趋势数据")
    @GetMapping("/sales/trend")
    public Result<Map<String, Object>> getSalesTrend(@RequestParam(required = false) String timeRange) {
        Map<String, Object> data = new HashMap<>();
        
        // TODO: 从数据库查询真实数据
        List<String> dates = Arrays.asList("周一", "周二", "周三", "周四", "周五", "周六", "周日");
        List<BigDecimal> salesData = Arrays.asList(
            new BigDecimal("12000"), new BigDecimal("15000"), new BigDecimal("18000"),
            new BigDecimal("16000"), new BigDecimal("20000"), new BigDecimal("25000"),
            new BigDecimal("23000")
        );
        List<Integer> orderData = Arrays.asList(120, 150, 180, 160, 200, 250, 230);
        
        data.put("dates", dates);
        data.put("salesData", salesData);
        data.put("orderData", orderData);
        
        return Result.success(data);
    }
    
    @Operation(summary = "获取TOP商品排行")
    @GetMapping("/sales/top-products")
    public Result<List<Map<String, Object>>> getTopProducts(@RequestParam(defaultValue = "10") int limit) {
        List<Map<String, Object>> products = new ArrayList<>();
        
        // TODO: 从数据库查询真实数据
        Map<String, Object> product1 = new HashMap<>();
        product1.put("spuName", "小米13 Pro");
        product1.put("saleCount", 1234);
        product1.put("saleAmount", new BigDecimal("6169666.00"));
        products.add(product1);
        
        Map<String, Object> product2 = new HashMap<>();
        product2.put("spuName", "Redmi K60");
        product2.put("saleCount", 987);
        product2.put("saleAmount", new BigDecimal("2467530.00"));
        products.add(product2);
        
        Map<String, Object> product3 = new HashMap<>();
        product3.put("spuName", "小米平板6");
        product3.put("saleCount", 654);
        product3.put("saleAmount", new BigDecimal("1635000.00"));
        products.add(product3);
        
        return Result.success(products);
    }
}
