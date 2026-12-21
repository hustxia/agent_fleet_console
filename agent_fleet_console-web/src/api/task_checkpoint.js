import request, { toPageData } from '@/utils/request'

// 任务检查点接口：task_checkpoint（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTaskCheckpointList(params) {
  return request({
    url: '/api/demo/task_checkpoint/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getTaskCheckpointOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/task_checkpoint/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportTaskCheckpoint(params) {
  return request({
    url: '/api/demo/task_checkpoint/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTaskCheckpointDetail(id) {
  return request({
    url: `/api/demo/task_checkpoint/${id}`,
    method: 'get'
  })
}
export function createTaskCheckpoint(data) {
  return request({
    url: '/api/demo/task_checkpoint',
    method: 'post',
    data
  })
}
export function updateTaskCheckpoint(id, data) {
  return request({
    url: '/api/demo/task_checkpoint',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTaskCheckpoint(id) {
  return request({
    url: `/api/demo/task_checkpoint/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====