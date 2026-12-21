import request, { toPageData } from '@/utils/request'

// 工作流节点接口：workflow_node（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getWorkflowNodeList(params) {
  return request({
    url: '/api/demo/workflow_node/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getWorkflowNodeOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/workflow_node/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportWorkflowNode(params) {
  return request({
    url: '/api/demo/workflow_node/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getWorkflowNodeDetail(id) {
  return request({
    url: `/api/demo/workflow_node/${id}`,
    method: 'get'
  })
}
export function createWorkflowNode(data) {
  return request({
    url: '/api/demo/workflow_node',
    method: 'post',
    data
  })
}
export function updateWorkflowNode(id, data) {
  return request({
    url: '/api/demo/workflow_node',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteWorkflowNode(id) {
  return request({
    url: `/api/demo/workflow_node/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====