import request, { toPageData } from '@/utils/request'

// 用量统计接口：model_usage（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getModelUsageList(params) {
  return request({
    url: '/api/demo/model_usage/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getModelUsageOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/model_usage/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportModelUsage(params) {
  return request({
    url: '/api/demo/model_usage/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getModelUsageDetail(id) {
  return request({
    url: `/api/demo/model_usage/${id}`,
    method: 'get'
  })
}
export function createModelUsage(data) {
  return request({
    url: '/api/demo/model_usage',
    method: 'post',
    data
  })
}
export function updateModelUsage(id, data) {
  return request({
    url: '/api/demo/model_usage',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteModelUsage(id) {
  return request({
    url: `/api/demo/model_usage/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====