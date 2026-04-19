import request from '@/utils/request'

/**
 * 获取分类树
 */
export function getCategoryTree() {
  return request({
    url: '/goods/category/tree',
    method: 'get'
  })
}

/**
 * 新增分类
 */
export function addCategory(data) {
  return request({
    url: '/goods/category',
    method: 'post',
    data
  })
}

/**
 * 更新分类
 */
export function updateCategory(data) {
  return request({
    url: '/goods/category',
    method: 'put',
    data
  })
}

/**
 * 删除分类
 */
export function deleteCategory(id) {
  return request({
    url: `/goods/category/${id}`,
    method: 'delete'
  })
}
