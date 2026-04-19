import request from '@/utils/request'

/**
 * 获取统计数据
 */
export function getDashboardStats() {
  return request({
    url: '/dashboard/stats',
    method: 'get'
  })
}

/**
 * 获取销售趋势数据
 */
export function getSalesTrend() {
  return request({
    url: '/dashboard/sales-trend',
    method: 'get'
  })
}
