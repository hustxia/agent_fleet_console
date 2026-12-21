import request, { toPageData } from '@/utils/request'

// 任务项接口：af_task_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAfTaskItemList(params) {
  return request({
    url: '/api/demo/af_task_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAfTaskItem(params) {
  return request({
    url: '/api/demo/af_task_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAfTaskItemDetail(id) {
  return request({
    url: `/api/demo/af_task_item/${id}`,
    method: 'get'
  })
}
export function createAfTaskItem(data) {
  return request({
    url: '/api/demo/af_task_item',
    method: 'post',
    data
  })
}
export function updateAfTaskItem(id, data) {
  return request({
    url: '/api/demo/af_task_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAfTaskItem(id) {
  return request({
    url: `/api/demo/af_task_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
