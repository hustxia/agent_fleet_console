import request, { toPageData } from '@/utils/request'

// 工作流运行接口：workflow_run（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getWorkflowRunList(params) {
  return request({
    url: '/api/demo/workflow_run/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportWorkflowRun(params) {
  return request({
    url: '/api/demo/workflow_run/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getWorkflowRunDetail(id) {
  return request({
    url: `/api/demo/workflow_run/${id}`,
    method: 'get'
  })
}
export function createWorkflowRun(data) {
  return request({
    url: '/api/demo/workflow_run',
    method: 'post',
    data
  })
}
export function updateWorkflowRun(id, data) {
  return request({
    url: '/api/demo/workflow_run',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteWorkflowRun(id) {
  return request({
    url: `/api/demo/workflow_run/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====