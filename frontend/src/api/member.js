import request from '@/utils/request'

/**
 * 分页查询会员列表
 */
export function getMemberPage(params) {
  return request({
    url: '/member/page',
    method: 'get',
    params
  })
}

/**
 * 根据ID查询会员详情
 */
export function getMemberById(id) {
  return request({
    url: `/member/${id}`,
    method: 'get'
  })
}

/**
 * 调整积分
 */
export function updateMemberPoints(id, points) {
  return request({
    url: `/member/${id}/points`,
    method: 'put',
    params: { points }
  })
}

/**
 * 调整余额
 */
export function updateMemberBalance(id, amount) {
  return request({
    url: `/member/${id}/balance`,
    method: 'put',
    params: { amount }
  })
}

/**
 * 修改会员状态
 */
export function updateMemberStatus(id, status) {
  return request({
    url: `/member/${id}/status`,
    method: 'put',
    params: { status }
  })
}
