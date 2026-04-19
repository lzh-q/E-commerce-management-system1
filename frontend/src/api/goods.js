import request from '@/utils/request'

/**
 * 分页查询商品列表
 */
export function getSpuPage(data) {
  return request({
    url: '/goods/spu/page',
    method: 'post',
    data
  })
}

/**
 * 根据ID查询商品详情
 */
export function getSpuById(id) {
  return request({
    url: `/goods/spu/${id}`,
    method: 'get'
  })
}

/**
 * 新增商品
 */
export function addSpu(data) {
  return request({
    url: '/goods/spu',
    method: 'post',
    data
  })
}

/**
 * 更新商品
 */
export function updateSpu(data) {
  return request({
    url: '/goods/spu',
    method: 'put',
    data
  })
}

/**
 * 删除商品
 */
export function deleteSpu(id) {
  return request({
    url: `/goods/spu/${id}`,
    method: 'delete'
  })
}

/**
 * 商品上下架
 */
export function updateSpuStatus(id, data) {
  return request({
    url: `/goods/spu/${id}/status`,
    method: 'put',
    data
  })
}
