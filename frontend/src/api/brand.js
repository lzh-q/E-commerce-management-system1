import request from '@/utils/request'

/**
 * 分页查询品牌列表
 */
export function getBrandPage(params) {
  return request({
    url: '/goods/brand/page',
    method: 'get',
    params
  })
}

/**
 * 新增品牌
 */
export function addBrand(data) {
  return request({
    url: '/goods/brand',
    method: 'post',
    data
  })
}

/**
 * 更新品牌
 */
export function updateBrand(data) {
  return request({
    url: '/goods/brand',
    method: 'put',
    data
  })
}

/**
 * 删除品牌
 */
export function deleteBrand(id) {
  return request({
    url: `/goods/brand/${id}`,
    method: 'delete'
  })
}
