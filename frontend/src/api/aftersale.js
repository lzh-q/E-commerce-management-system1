import request from '@/utils/request'

/**
 * 分页查询售后列表
 */
export function getAftersalePage(params) {
  return request({
    url: '/order/aftersale/page',
    method: 'get',
    params
  })
}

/**
 * 根据ID查询售后详情
 */
export function getAftersaleById(id) {
  return request({
    url: `/order/aftersale/${id}`,
    method: 'get'
  })
}

/**
 * 同意售后申请
 */
export function approveAftersale(id, data) {
  return request({
    url: `/order/aftersale/${id}/approve`,
    method: 'put',
    data
  })
}

/**
 * 拒绝售后申请
 */
export function rejectAftersale(id, data) {
  return request({
    url: `/order/aftersale/${id}/reject`,
    method: 'put',
    data
  })
}

/**
 * 完成售后
 */
export function completeAftersale(id) {
  return request({
    url: `/order/aftersale/${id}/complete`,
    method: 'put'
  })
}
