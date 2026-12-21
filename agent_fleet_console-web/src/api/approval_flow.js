import request, { toPageData } from '@/utils/request'

// 审批流程接口：approval_flow（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getApprovalFlowList(params) {
  return request({
    url: '/api/demo/approval_flow/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportApprovalFlow(params) {
  return request({
    url: '/api/demo/approval_flow/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getApprovalFlowDetail(id) {
  return request({
    url: `/api/demo/approval_flow/${id}`,
    method: 'get'
  })
}
export function createApprovalFlow(data) {
  return request({
    url: '/api/demo/approval_flow',
    method: 'post',
    data
  })
}
export function updateApprovalFlow(id, data) {
  return request({
    url: '/api/demo/approval_flow',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteApprovalFlow(id) {
  return request({
    url: `/api/demo/approval_flow/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====