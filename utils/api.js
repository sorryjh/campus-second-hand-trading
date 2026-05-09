const { get, post } = require('./request')

const userApi = {
  login: (data) => post('/user/login', data),
  
  register: (data) => post('/user/register', data),
  
  getUserInfo: () => get('/user/info'),
  
  updateUserInfo: (data) => post('/user/update', data),
  
  wxLogin: (data) => post('/user/wxLogin', data)
}

const goodsApi = {
  getList: (params) => get('/goods/list', params),
  
  getDetail: (id) => get('/goods/detail/' + id),
  
  publish: (data) => post('/goods/publish', data),
  
  update: (data) => post('/goods/update', data),
  
  delete: (id) => get('/goods/delete/' + id),
  
  getMyGoods: (params) => get('/goods/my', params),
  
  search: (keyword) => get('/goods/search', { keyword })
}

const categoryApi = {
  getList: () => get('/category/list')
}

const schoolApi = {
  getList: () => get('/school/list')
}

const collectApi = {
  add: (goodsId) => post('/collect/add', { goodsId }),
  
  cancel: (goodsId) => post('/collect/cancel', { goodsId }),
  
  getList: () => get('/collect/list'),
  
  check: (goodsId) => get('/collect/check', { goodsId })
}

const commentApi = {
  getList: (goodsId) => get('/comment/list', { goodsId }),
  
  add: (data) => post('/comment/add', data)
}

const bannerApi = {
  getList: () => get('/banner/list')
}

const postApi = {
  getList: (params) => get('/post/list', params),
  
  getDetail: (id) => get('/post/detail/' + id),
  
  publish: (data) => post('/post/publish', data),
  
  delete: (id) => get('/post/delete/' + id)
}

const reportApi = {
  add: (data) => post('/report/add', data)
}

module.exports = {
  userApi,
  goodsApi,
  categoryApi,
  schoolApi,
  collectApi,
  commentApi,
  bannerApi,
  postApi,
  reportApi
}
