import request, { toPageData } from '@/utils/request'

// 运行快照接口：run_snapshot（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRunSnapshotList(params) {
  return request({
    url: '/api/demo/run_snapshot/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRunSnapshotOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/run_snapshot/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRunSnapshot(params) {
  return request({
    url: '/api/demo/run_snapshot/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRunSnapshotDetail(id) {
  return request({
    url: `/api/demo/run_snapshot/${id}`,
    method: 'get'
  })
}
export function createRunSnapshot(data) {
  return request({
    url: '/api/demo/run_snapshot',
    method: 'post',
    data
  })
}
export function updateRunSnapshot(id, data) {
  return request({
    url: '/api/demo/run_snapshot',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRunSnapshot(id) {
  return request({
    url: `/api/demo/run_snapshot/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====