import request, { toPageData } from '@/utils/request'

// 任务看板接口：task_board（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTaskBoardList(params) {
  return request({
    url: '/api/demo/task_board/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTaskBoard(params) {
  return request({
    url: '/api/demo/task_board/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTaskBoardDetail(id) {
  return request({
    url: `/api/demo/task_board/${id}`,
    method: 'get'
  })
}
export function createTaskBoard(data) {
  return request({
    url: '/api/demo/task_board',
    method: 'post',
    data
  })
}
export function updateTaskBoard(id, data) {
  return request({
    url: '/api/demo/task_board',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTaskBoard(id) {
  return request({
    url: `/api/demo/task_board/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====