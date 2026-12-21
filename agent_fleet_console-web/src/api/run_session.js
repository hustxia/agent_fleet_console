import request, { toPageData } from '@/utils/request'

// 运行会话接口：run_session（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRunSessionList(params) {
  return request({
    url: '/api/demo/run_session/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRunSessionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/run_session/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRunSession(params) {
  return request({
    url: '/api/demo/run_session/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRunSessionDetail(id) {
  return request({
    url: `/api/demo/run_session/${id}`,
    method: 'get'
  })
}
export function createRunSession(data) {
  return request({
    url: '/api/demo/run_session',
    method: 'post',
    data
  })
}
export function updateRunSession(id, data) {
  return request({
    url: '/api/demo/run_session',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRunSession(id) {
  return request({
    url: `/api/demo/run_session/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====