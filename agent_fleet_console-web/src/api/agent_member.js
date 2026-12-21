import request, { toPageData } from '@/utils/request'

// 智能体成员接口：agent_member（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentMemberList(params) {
  return request({
    url: '/api/demo/agent_member/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getAgentMemberOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/agent_member/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportAgentMember(params) {
  return request({
    url: '/api/demo/agent_member/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentMemberDetail(id) {
  return request({
    url: `/api/demo/agent_member/${id}`,
    method: 'get'
  })
}
export function createAgentMember(data) {
  return request({
    url: '/api/demo/agent_member',
    method: 'post',
    data
  })
}
export function updateAgentMember(id, data) {
  return request({
    url: '/api/demo/agent_member',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentMember(id) {
  return request({
    url: `/api/demo/agent_member/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====