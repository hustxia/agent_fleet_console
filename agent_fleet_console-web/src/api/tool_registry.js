import request, { toPageData } from '@/utils/request'

// 工具注册表接口：tool_registry（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getToolRegistryList(params) {
  return request({
    url: '/api/demo/tool_registry/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportToolRegistry(params) {
  return request({
    url: '/api/demo/tool_registry/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getToolRegistryDetail(id) {
  return request({
    url: `/api/demo/tool_registry/${id}`,
    method: 'get'
  })
}
export function createToolRegistry(data) {
  return request({
    url: '/api/demo/tool_registry',
    method: 'post',
    data
  })
}
export function updateToolRegistry(id, data) {
  return request({
    url: '/api/demo/tool_registry',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteToolRegistry(id) {
  return request({
    url: `/api/demo/tool_registry/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====