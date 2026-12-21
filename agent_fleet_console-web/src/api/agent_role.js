import request, { toPageData } from '@/utils/request'

// 智能体角色接口：agent_role（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentRoleList(params) {
  return request({
    url: '/api/demo/agent_role/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentRole(params) {
  return request({
    url: '/api/demo/agent_role/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentRoleDetail(id) {
  return request({
    url: `/api/demo/agent_role/${id}`,
    method: 'get'
  })
}
export function createAgentRole(data) {
  return request({
    url: '/api/demo/agent_role',
    method: 'post',
    data
  })
}
export function updateAgentRole(id, data) {
  return request({
    url: '/api/demo/agent_role',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentRole(id) {
  return request({
    url: `/api/demo/agent_role/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====