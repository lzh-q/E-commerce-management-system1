import request from '@/utils/request'

/**
 * 获取销售统计数据
 */
export function getSalesSummary(timeRange) {
  return request({
    url: '/data/sales/summary',
    method: 'get',
    params: { timeRange }
  })
}

/**
 * 获取销售趋势数据
 */
export function getSalesTrend(timeRange) {
  return request({
    url: '/data/sales/trend',
    method: 'get',
    params: { timeRange }
  })
}

/**
 * 获取TOP商品排行
 */
export function getTopProducts(limit = 10) {
  return request({
    url: '/data/sales/top-products',
    method: 'get',
    params: { limit }
  })
}
