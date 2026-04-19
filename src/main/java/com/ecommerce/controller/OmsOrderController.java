package com.ecommerce.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.PageResult;
import com.ecommerce.common.Result;
import com.ecommerce.entity.OmsOrder;
import com.ecommerce.entity.OmsOrderItem;
import com.ecommerce.mapper.OmsOrderItemMapper;
import com.ecommerce.service.OmsOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单管理Controller
 */
@Tag(name = "订单管理", description = "订单相关接口")
@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OmsOrderController {
    
    private final OmsOrderService orderService;
    private final OmsOrderItemMapper orderItemMapper;
    
    @Operation(summary = "分页查询订单列表")
    @PostMapping("/page")
    public Result<PageResult<OmsOrder>> page(@RequestBody OrderQueryRequest request) {
        Page<OmsOrder> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<OmsOrder> wrapper = new LambdaQueryWrapper<>();
        
        // 条件查询
        if (request.getOrderSn() != null && !request.getOrderSn().isEmpty()) {
            wrapper.eq(OmsOrder::getOrderSn, request.getOrderSn());
        }
        if (request.getOrderStatus() != null) {
            wrapper.eq(OmsOrder::getOrderStatus, request.getOrderStatus());
        }
        if (request.getReceiverName() != null && !request.getReceiverName().isEmpty()) {
            wrapper.like(OmsOrder::getReceiverName, request.getReceiverName());
        }
        
        wrapper.orderByDesc(OmsOrder::getCreateTime);
        
        Page<OmsOrder> result = orderService.page(page, wrapper);
        PageResult<OmsOrder> pageResult = new PageResult<>(
                result.getRecords(),
                result.getTotal(),
                result.getCurrent(),
                result.getSize()
        );
        
        return Result.success(pageResult);
    }
    
    @Operation(summary = "根据ID查询订单详情")
    @GetMapping("/{id}")
    public Result<Map<String, Object>> getOrderDetail(@PathVariable Long id) {
        OmsOrder order = orderService.getById(id);
        List<OmsOrderItem> orderItems = orderItemMapper.selectByOrderId(id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("orderItems", orderItems);
        
        return Result.success(result);
    }
    
    @Operation(summary = "订单发货")
    @PutMapping("/{id}/delivery")
    public Result<Void> delivery(@PathVariable Long id) {
        OmsOrder order = new OmsOrder();
        order.setId(id);
        order.setOrderStatus(2); // 待收货
        order.setDeliveryTime(LocalDateTime.now());
        orderService.updateById(order);
        return Result.success("发货成功", null);
    }
    
    /**
     * 订单查询请求
     */
    @lombok.Data
    static class OrderQueryRequest {
        private Integer pageNum = 1;
        private Integer pageSize = 10;
        private String orderSn;
        private Integer orderStatus;
        private String receiverName;
    }
}
