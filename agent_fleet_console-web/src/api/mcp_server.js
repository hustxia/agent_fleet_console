import request, { toPageData } from '@/utils/request'

// MCP服务器接口：mcp_server（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMcpServerList(params) {
  return request({
    url: '/api/demo/mcp_server/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportMcpServer(params) {
  return request({
    url: '/api/demo/mcp_server/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMcpServerDetail(id) {
  return request({
    url: `/api/demo/mcp_server/${id}`,
    method: 'get'
  })
}
export function createMcpServer(data) {
  return request({
    url: '/api/demo/mcp_server',
    method: 'post',
    data
  })
}
export function updateMcpServer(id, data) {
  return request({
    url: '/api/demo/mcp_server',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMcpServer(id) {
  return request({
    url: `/api/demo/mcp_server/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====