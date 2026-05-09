import request from '@/utils/request'

export const userApi = {
  getList: (params) => request.get('/api/admin/users', { params }),
  updateStatus: (id, status) => request.put(`/api/admin/users/${id}/status`, { status }),
  delete: (id) => request.delete(`/api/admin/users/${id}`)
}

export const goodsApi = {
  getList: (params) => request.get('/api/admin/goods', { params }),
  updateStatus: (id, status) => request.put(`/api/admin/goods/${id}/status`, { status }),
  update: (id, data) => request.put(`/api/admin/goods/${id}`, data),
  delete: (id) => request.delete(`/api/admin/goods/${id}`)
}

export const orderApi = {
  getList: (params) => request.get('/api/admin/orders', { params }),
  getDetail: (id) => request.get(`/api/admin/orders/${id}`),
  updateStatus: (id, status) => request.put(`/api/admin/orders/${id}/status`, { status }),
  delete: (id) => request.delete(`/api/admin/orders/${id}`)
}

export const categoryApi = {
  getList: () => request.get('/api/category/list'),
  create: (data) => request.post('/api/category/add', data),
  update: (data) => request.put('/api/category/update', data),
  delete: (id) => request.delete(`/api/category/delete/${id}`)
}

export const schoolApi = {
  getList: () => request.get('/api/school/list'),
  create: (data) => request.post('/api/school/add', data),
  update: (data) => request.put('/api/school/update', data),
  delete: (id) => request.delete(`/api/school/delete/${id}`)
}

export const reportApi = {
  getList: (params) => request.get('/api/admin/reports', { params }),
  handle: (id, result) => request.put(`/api/admin/reports/${id}/handle`, { result })
}

export const postApi = {
  getList: (params) => request.get('/api/admin/posts', { params }),
  delete: (id) => request.delete(`/api/admin/posts/${id}`)
}

export const bannerApi = {
  getList: () => request.get('/api/banner/list'),
  create: (data) => request.post('/api/banner/add', data),
  update: (data) => request.put('/api/banner/update', data),
  delete: (id) => request.delete(`/api/banner/delete/${id}`)
}

export const statsApi = {
  getDashboard: () => request.get('/api/admin/stats/dashboard')
}

export const studyResourceApi = {
  getList: (params) => request.get('/api/study-resource/list', { params }),
  create: (data) => request.post('/api/study-resource', data),
  update: (data) => request.put('/api/study-resource', data),
  delete: (id) => request.delete(`/api/study-resource/${id}`),
  getCategories: () => request.get('/api/study-resource/categories')
}
