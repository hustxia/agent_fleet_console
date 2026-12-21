import request, { toPageData } from '@/utils/request'

// 模型端点接口：model_endpoint（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getModelEndpointList(params) {
  return request({
    url: '/api/demo/model_endpoint/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getModelEndpointOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/model_endpoint/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportModelEndpoint(params) {
  return request({
    url: '/api/demo/model_endpoint/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getModelEndpointDetail(id) {
  return request({
    url: `/api/demo/model_endpoint/${id}`,
    method: 'get'
  })
}
export function createModelEndpoint(data) {
  return request({
    url: '/api/demo/model_endpoint',
    method: 'post',
    data
  })
}
export function updateModelEndpoint(id, data) {
  return request({
    url: '/api/demo/model_endpoint',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteModelEndpoint(id) {
  return request({
    url: `/api/demo/model_endpoint/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====