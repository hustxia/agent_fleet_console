import request, { toPageData } from '@/utils/request'

// 运营指标日报接口：af_metric_daily（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAfMetricDailyList(params) {
  return request({
    url: '/api/demo/af_metric_daily/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAfMetricDaily(params) {
  return request({
    url: '/api/demo/af_metric_daily/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAfMetricDailyDetail(id) {
  return request({
    url: `/api/demo/af_metric_daily/${id}`,
    method: 'get'
  })
}
export function createAfMetricDaily(data) {
  return request({
    url: '/api/demo/af_metric_daily',
    method: 'post',
    data
  })
}
export function updateAfMetricDaily(id, data) {
  return request({
    url: '/api/demo/af_metric_daily',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAfMetricDaily(id) {
  return request({
    url: `/api/demo/af_metric_daily/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
