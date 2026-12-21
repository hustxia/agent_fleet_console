import request, { toPageData } from '@/utils/request'

// 智能体舰队接口：agent_fleet（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentFleetList(params) {
  return request({
    url: '/api/demo/agent_fleet/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentFleet(params) {
  return request({
    url: '/api/demo/agent_fleet/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentFleetDetail(id) {
  return request({
    url: `/api/demo/agent_fleet/${id}`,
    method: 'get'
  })
}
export function createAgentFleet(data) {
  return request({
    url: '/api/demo/agent_fleet',
    method: 'post',
    data
  })
}
export function updateAgentFleet(id, data) {
  return request({
    url: '/api/demo/agent_fleet',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentFleet(id) {
  return request({
    url: `/api/demo/agent_fleet/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====