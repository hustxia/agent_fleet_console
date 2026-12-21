import request, { toPageData } from '@/utils/request'

// 合规检查接口：compliance_check（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getComplianceCheckList(params) {
  return request({
    url: '/api/demo/compliance_check/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportComplianceCheck(params) {
  return request({
    url: '/api/demo/compliance_check/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getComplianceCheckDetail(id) {
  return request({
    url: `/api/demo/compliance_check/${id}`,
    method: 'get'
  })
}
export function createComplianceCheck(data) {
  return request({
    url: '/api/demo/compliance_check',
    method: 'post',
    data
  })
}
export function updateComplianceCheck(id, data) {
  return request({
    url: '/api/demo/compliance_check',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteComplianceCheck(id) {
  return request({
    url: `/api/demo/compliance_check/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====