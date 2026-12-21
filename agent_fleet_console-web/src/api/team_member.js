import request, { toPageData } from '@/utils/request'

// 团队成员接口：team_member（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTeamMemberList(params) {
  return request({
    url: '/api/demo/team_member/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTeamMember(params) {
  return request({
    url: '/api/demo/team_member/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTeamMemberDetail(id) {
  return request({
    url: `/api/demo/team_member/${id}`,
    method: 'get'
  })
}
export function createTeamMember(data) {
  return request({
    url: '/api/demo/team_member',
    method: 'post',
    data
  })
}
export function updateTeamMember(id, data) {
  return request({
    url: '/api/demo/team_member',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTeamMember(id) {
  return request({
    url: `/api/demo/team_member/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====