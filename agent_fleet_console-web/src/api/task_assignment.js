import request, { toPageData } from '@/utils/request'

// 任务分派接口：task_assignment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTaskAssignmentList(params) {
  return request({
    url: '/api/demo/task_assignment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getTaskAssignmentOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/task_assignment/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportTaskAssignment(params) {
  return request({
    url: '/api/demo/task_assignment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTaskAssignmentDetail(id) {
  return request({
    url: `/api/demo/task_assignment/${id}`,
    method: 'get'
  })
}
export function createTaskAssignment(data) {
  return request({
    url: '/api/demo/task_assignment',
    method: 'post',
    data
  })
}
export function updateTaskAssignment(id, data) {
  return request({
    url: '/api/demo/task_assignment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTaskAssignment(id) {
  return request({
    url: `/api/demo/task_assignment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====