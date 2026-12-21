import request, { toPageData } from '@/utils/request'

// 执行轨迹接口：run_trace（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRunTraceList(params) {
  return request({
    url: '/api/demo/run_trace/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRunTraceOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/run_trace/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRunTrace(params) {
  return request({
    url: '/api/demo/run_trace/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRunTraceDetail(id) {
  return request({
    url: `/api/demo/run_trace/${id}`,
    method: 'get'
  })
}
export function createRunTrace(data) {
  return request({
    url: '/api/demo/run_trace',
    method: 'post',
    data
  })
}
export function updateRunTrace(id, data) {
  return request({
    url: '/api/demo/run_trace',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRunTrace(id) {
  return request({
    url: `/api/demo/run_trace/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====