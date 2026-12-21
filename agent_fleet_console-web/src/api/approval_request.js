import request, { toPageData } from '@/utils/request'

// 审批请求接口：approval_request（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getApprovalRequestList(params) {
  return request({
    url: '/api/demo/approval_request/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportApprovalRequest(params) {
  return request({
    url: '/api/demo/approval_request/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getApprovalRequestDetail(id) {
  return request({
    url: `/api/demo/approval_request/${id}`,
    method: 'get'
  })
}
export function createApprovalRequest(data) {
  return request({
    url: '/api/demo/approval_request',
    method: 'post',
    data
  })
}
export function updateApprovalRequest(id, data) {
  return request({
    url: '/api/demo/approval_request',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteApprovalRequest(id) {
  return request({
    url: `/api/demo/approval_request/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====