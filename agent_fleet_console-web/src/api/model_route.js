import request, { toPageData } from '@/utils/request'

// 路由规则接口：model_route（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getModelRouteList(params) {
  return request({
    url: '/api/demo/model_route/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportModelRoute(params) {
  return request({
    url: '/api/demo/model_route/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getModelRouteDetail(id) {
  return request({
    url: `/api/demo/model_route/${id}`,
    method: 'get'
  })
}
export function createModelRoute(data) {
  return request({
    url: '/api/demo/model_route',
    method: 'post',
    data
  })
}
export function updateModelRoute(id, data) {
  return request({
    url: '/api/demo/model_route',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteModelRoute(id) {
  return request({
    url: `/api/demo/model_route/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====