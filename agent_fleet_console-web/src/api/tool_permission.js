import request, { toPageData } from '@/utils/request'

// 工具权限接口：tool_permission（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getToolPermissionList(params) {
  return request({
    url: '/api/demo/tool_permission/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getToolPermissionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/tool_permission/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportToolPermission(params) {
  return request({
    url: '/api/demo/tool_permission/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getToolPermissionDetail(id) {
  return request({
    url: `/api/demo/tool_permission/${id}`,
    method: 'get'
  })
}
export function createToolPermission(data) {
  return request({
    url: '/api/demo/tool_permission',
    method: 'post',
    data
  })
}
export function updateToolPermission(id, data) {
  return request({
    url: '/api/demo/tool_permission',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteToolPermission(id) {
  return request({
    url: `/api/demo/tool_permission/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====