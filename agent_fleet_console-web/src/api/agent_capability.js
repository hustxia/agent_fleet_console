import request, { toPageData } from '@/utils/request'

// 能力声明接口：agent_capability（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentCapabilityList(params) {
  return request({
    url: '/api/demo/agent_capability/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getAgentCapabilityOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/agent_capability/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportAgentCapability(params) {
  return request({
    url: '/api/demo/agent_capability/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentCapabilityDetail(id) {
  return request({
    url: `/api/demo/agent_capability/${id}`,
    method: 'get'
  })
}
export function createAgentCapability(data) {
  return request({
    url: '/api/demo/agent_capability',
    method: 'post',
    data
  })
}
export function updateAgentCapability(id, data) {
  return request({
    url: '/api/demo/agent_capability',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentCapability(id) {
  return request({
    url: `/api/demo/agent_capability/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====