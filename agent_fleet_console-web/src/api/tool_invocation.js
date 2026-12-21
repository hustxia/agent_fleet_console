import request, { toPageData } from '@/utils/request'

// 工具调用接口：tool_invocation（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getToolInvocationList(params) {
  return request({
    url: '/api/demo/tool_invocation/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getToolInvocationOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/tool_invocation/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportToolInvocation(params) {
  return request({
    url: '/api/demo/tool_invocation/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getToolInvocationDetail(id) {
  return request({
    url: `/api/demo/tool_invocation/${id}`,
    method: 'get'
  })
}
export function createToolInvocation(data) {
  return request({
    url: '/api/demo/tool_invocation',
    method: 'post',
    data
  })
}
export function updateToolInvocation(id, data) {
  return request({
    url: '/api/demo/tool_invocation',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteToolInvocation(id) {
  return request({
    url: `/api/demo/tool_invocation/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====