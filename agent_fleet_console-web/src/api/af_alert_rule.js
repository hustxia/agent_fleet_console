import request, { toPageData } from '@/utils/request'

// 告警规则接口：af_alert_rule（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAfAlertRuleList(params) {
  return request({
    url: '/api/demo/af_alert_rule/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAfAlertRule(params) {
  return request({
    url: '/api/demo/af_alert_rule/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAfAlertRuleDetail(id) {
  return request({
    url: `/api/demo/af_alert_rule/${id}`,
    method: 'get'
  })
}
export function createAfAlertRule(data) {
  return request({
    url: '/api/demo/af_alert_rule',
    method: 'post',
    data
  })
}
export function updateAfAlertRule(id, data) {
  return request({
    url: '/api/demo/af_alert_rule',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAfAlertRule(id) {
  return request({
    url: `/api/demo/af_alert_rule/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
