import request, { toPageData } from '@/utils/request'

// 审计日志接口：audit_log（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAuditLogList(params) {
  return request({
    url: '/api/demo/audit_log/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAuditLog(params) {
  return request({
    url: '/api/demo/audit_log/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAuditLogDetail(id) {
  return request({
    url: `/api/demo/audit_log/${id}`,
    method: 'get'
  })
}
export function createAuditLog(data) {
  return request({
    url: '/api/demo/audit_log',
    method: 'post',
    data
  })
}
export function updateAuditLog(id, data) {
  return request({
    url: '/api/demo/audit_log',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAuditLog(id) {
  return request({
    url: `/api/demo/audit_log/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====