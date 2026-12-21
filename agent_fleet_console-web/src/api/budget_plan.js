import request, { toPageData } from '@/utils/request'

// 预算计划接口：budget_plan（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getBudgetPlanList(params) {
  return request({
    url: '/api/demo/budget_plan/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportBudgetPlan(params) {
  return request({
    url: '/api/demo/budget_plan/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getBudgetPlanDetail(id) {
  return request({
    url: `/api/demo/budget_plan/${id}`,
    method: 'get'
  })
}
export function createBudgetPlan(data) {
  return request({
    url: '/api/demo/budget_plan',
    method: 'post',
    data
  })
}
export function updateBudgetPlan(id, data) {
  return request({
    url: '/api/demo/budget_plan',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteBudgetPlan(id) {
  return request({
    url: `/api/demo/budget_plan/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====