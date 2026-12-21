import request, { toPageData } from '@/utils/request'

// 预算流水接口：budget_ledger（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getBudgetLedgerList(params) {
  return request({
    url: '/api/demo/budget_ledger/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getBudgetLedgerOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/budget_ledger/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportBudgetLedger(params) {
  return request({
    url: '/api/demo/budget_ledger/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getBudgetLedgerDetail(id) {
  return request({
    url: `/api/demo/budget_ledger/${id}`,
    method: 'get'
  })
}
export function createBudgetLedger(data) {
  return request({
    url: '/api/demo/budget_ledger',
    method: 'post',
    data
  })
}
export function updateBudgetLedger(id, data) {
  return request({
    url: '/api/demo/budget_ledger',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteBudgetLedger(id) {
  return request({
    url: `/api/demo/budget_ledger/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====