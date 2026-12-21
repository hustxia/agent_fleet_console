import request, { toPageData } from '@/utils/request'

// 成本告警接口：cost_alert（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCostAlertList(params) {
  return request({
    url: '/api/demo/cost_alert/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCostAlert(params) {
  return request({
    url: '/api/demo/cost_alert/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCostAlertDetail(id) {
  return request({
    url: `/api/demo/cost_alert/${id}`,
    method: 'get'
  })
}
export function createCostAlert(data) {
  return request({
    url: '/api/demo/cost_alert',
    method: 'post',
    data
  })
}
export function updateCostAlert(id, data) {
  return request({
    url: '/api/demo/cost_alert',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCostAlert(id) {
  return request({
    url: `/api/demo/cost_alert/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====