import request, { toPageData } from '@/utils/request'

// 运行日志接口：run_log（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRunLogList(params) {
  return request({
    url: '/api/demo/run_log/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRunLogOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/run_log/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRunLog(params) {
  return request({
    url: '/api/demo/run_log/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRunLogDetail(id) {
  return request({
    url: `/api/demo/run_log/${id}`,
    method: 'get'
  })
}
export function createRunLog(data) {
  return request({
    url: '/api/demo/run_log',
    method: 'post',
    data
  })
}
export function updateRunLog(id, data) {
  return request({
    url: '/api/demo/run_log',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRunLog(id) {
  return request({
    url: `/api/demo/run_log/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====