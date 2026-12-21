import request, { toPageData } from '@/utils/request'

// 成本记录接口：cost_record（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCostRecordList(params) {
  return request({
    url: '/api/demo/cost_record/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getCostRecordOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/cost_record/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportCostRecord(params) {
  return request({
    url: '/api/demo/cost_record/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCostRecordDetail(id) {
  return request({
    url: `/api/demo/cost_record/${id}`,
    method: 'get'
  })
}
export function createCostRecord(data) {
  return request({
    url: '/api/demo/cost_record',
    method: 'post',
    data
  })
}
export function updateCostRecord(id, data) {
  return request({
    url: '/api/demo/cost_record',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCostRecord(id) {
  return request({
    url: `/api/demo/cost_record/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====