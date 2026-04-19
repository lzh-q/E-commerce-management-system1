package com.ecommerce.controller;

import com.ecommerce.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据统计Controller
 */
@Tag(name = "数据统计", description = "数据看板相关接口")
@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Operation(summary = "获取统计数据")
    @GetMapping("/stats")
    public Result<DashboardStats> getStats() {
        DashboardStats stats = new DashboardStats();
        
        // 商品总数
        Integer goodsCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM pms_spu WHERE is_deleted = 0", Integer.class);
        stats.setGoodsCount(goodsCount != null ? goodsCount : 0);
        
        // 订单总数
        Integer orderCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM oms_order WHERE is_deleted = 0", Integer.class);
        stats.setOrderCount(orderCount != null ? orderCount : 0);
        
        // 销售总额
        BigDecimal totalSales = jdbcTemplate.queryForObject(
            "SELECT COALESCE(SUM(pay_amount), 0) FROM oms_order WHERE is_deleted = 0", BigDecimal.class);
        stats.setTotalSales(totalSales != null ? totalSales : BigDecimal.ZERO);
        
        // 用户总数（会员数）
        Integer userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM ums_member WHERE is_deleted = 0", Integer.class);
        stats.setUserCount(userCount != null ? userCount : 0);
        
        return Result.success(stats);
    }
    
    @Operation(summary = "获取销售趋势数据")
    @GetMapping("/sales-trend")
    public Result<List<SalesTrend>> getSalesTrend() {
        String sql = "SELECT DATE(create_time) as date, SUM(pay_amount) as amount " +
                    "FROM oms_order " +
                    "WHERE is_deleted = 0 AND create_time >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                    "GROUP BY DATE(create_time) " +
                    "ORDER BY date";
        
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        
        return Result.success(rows.stream().map(row -> {
            SalesTrend trend = new SalesTrend();
            trend.setDate(row.get("date").toString());
            trend.setAmount(new BigDecimal(row.get("amount").toString()));
            return trend;
        }).toList());
    }
    
    @Data
    public static class DashboardStats {
        private Integer goodsCount;
        private Integer orderCount;
        private BigDecimal totalSales;
        private Integer userCount;
    }
    
    @Data
    public static class SalesTrend {
        private String date;
        private BigDecimal amount;
    }
}
