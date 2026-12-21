import request, { toPageData } from '@/utils/request'

// 工作流定义接口：workflow_definition（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getWorkflowDefinitionList(params) {
  return request({
    url: '/api/demo/workflow_definition/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportWorkflowDefinition(params) {
  return request({
    url: '/api/demo/workflow_definition/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getWorkflowDefinitionDetail(id) {
  return request({
    url: `/api/demo/workflow_definition/${id}`,
    method: 'get'
  })
}
export function createWorkflowDefinition(data) {
  return request({
    url: '/api/demo/workflow_definition',
    method: 'post',
    data
  })
}
export function updateWorkflowDefinition(id, data) {
  return request({
    url: '/api/demo/workflow_definition',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteWorkflowDefinition(id) {
  return request({
    url: `/api/demo/workflow_definition/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====