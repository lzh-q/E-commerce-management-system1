import request from '@/utils/request'

/**
 * 分页查询优惠券列表
 */
export function getCouponPage(params) {
  return request({
    url: '/marketing/coupon/page',
    method: 'get',
    params
  })
}

/**
 * 新增优惠券
 */
export function addCoupon(data) {
  return request({
    url: '/marketing/coupon',
    method: 'post',
    data
  })
}

/**
 * 更新优惠券
 */
export function updateCoupon(data) {
  return request({
    url: '/marketing/coupon',
    method: 'put',
    data
  })
}

/**
 * 删除优惠券
 */
export function deleteCoupon(id) {
  return request({
    url: `/marketing/coupon/${id}`,
    method: 'delete'
  })
}
