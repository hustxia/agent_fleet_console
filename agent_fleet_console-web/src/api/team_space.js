import request, { toPageData } from '@/utils/request'

// 团队空间接口：team_space（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTeamSpaceList(params) {
  return request({
    url: '/api/demo/team_space/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTeamSpace(params) {
  return request({
    url: '/api/demo/team_space/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTeamSpaceDetail(id) {
  return request({
    url: `/api/demo/team_space/${id}`,
    method: 'get'
  })
}
export function createTeamSpace(data) {
  return request({
    url: '/api/demo/team_space',
    method: 'post',
    data
  })
}
export function updateTeamSpace(id, data) {
  return request({
    url: '/api/demo/team_space',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTeamSpace(id) {
  return request({
    url: `/api/demo/team_space/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====