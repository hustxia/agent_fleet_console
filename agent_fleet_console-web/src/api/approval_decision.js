import request, { toPageData } from '@/utils/request'

// 审批决策接口：approval_decision（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getApprovalDecisionList(params) {
  return request({
    url: '/api/demo/approval_decision/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getApprovalDecisionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/approval_decision/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportApprovalDecision(params) {
  return request({
    url: '/api/demo/approval_decision/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getApprovalDecisionDetail(id) {
  return request({
    url: `/api/demo/approval_decision/${id}`,
    method: 'get'
  })
}
export function createApprovalDecision(data) {
  return request({
    url: '/api/demo/approval_decision',
    method: 'post',
    data
  })
}
export function updateApprovalDecision(id, data) {
  return request({
    url: '/api/demo/approval_decision',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteApprovalDecision(id) {
  return request({
    url: `/api/demo/approval_decision/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====