import request from '@/utils/request'

/**
 * 分页查询订单列表
 */
export function getOrderPage(data) {
  return request({
    url: '/order/page',
    method: 'post',
    data
  })
}

/**
 * 根据ID查询订单详情
 */
export function getOrderById(id) {
  return request({
    url: `/order/${id}`,
    method: 'get'
  })
}

/**
 * 订单发货
 */
export function deliveryOrder(id) {
  return request({
    url: `/order/${id}/delivery`,
    method: 'put'
  })
}
