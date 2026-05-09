<template>
  <div class="study-resource-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>资源管理</span>
          <el-button type="primary" @click="handleAdd">添加资源</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="搜索资源标题" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.category" placeholder="选择分类" clearable>
            <el-option v-for="cat in categoryOptions" :key="cat.value" :label="cat.label" :value="cat.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="选择状态" clearable>
            <el-option label="正常" :value="1" />
            <el-option label="已下架" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="资源标题" min-width="180" show-overflow-tooltip />
        <el-table-column label="分类" width="100">
          <template #default="{ row }">
            <el-tag>{{ getCategoryLabel(row.category) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="图片" width="80">
          <template #default="{ row }">
            <el-image
              v-if="row.images"
              :src="fixImageUrl(row.images.split(',')[0])"
              :preview-src-list="row.images.split(',').map(i => fixImageUrl(i))"
              style="width: 50px; height: 50px"
              fit="cover"
            />
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格" width="90">
          <template #default="{ row }">
            <b :style="{ color: row.price > 0 ? '#F56C6C' : '#67C23A' }">
              {{ row.price > 0 ? '¥' + row.price : '免费' }}
            </b>
          </template>
        </el-table-column>
        <el-table-column prop="viewCount" label="浏览" width="70" />
        <el-table-column prop="downloadCount" label="下载" width="70" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
              {{ row.status === 1 ? '正常' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="170" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button
              :type="row.status === 1 ? 'warning' : 'success'"
              link
              size="small"
              @click="handleToggleStatus(row)"
            >
              {{ row.status === 1 ? '下架' : '上架' }}
            </el-button>
            <el-popconfirm title="确定删除该资源？" @confirm="handleDelete(row.id)">
              <template #reference>
                <el-button type="danger" link size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="pagination.page"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next, jumper"
        class="pagination"
        @change="loadData"
      />
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="资源标题">
          <el-input v-model="formData.title" placeholder="请输入资源标题" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="formData.category" placeholder="选择分类">
            <el-option v-for="cat in categoryOptions" :key="cat.value" :label="cat.label" :value="cat.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="formData.description" type="textarea" :rows="4" placeholder="请输入资源描述" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="formData.price" :min="0" :precision="2" />
          <span style="margin-left: 10px; color: #999;">0表示免费</span>
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
            :action="uploadUrl"
            :headers="uploadHeaders"
            :on-success="handleUploadSuccess"
            :file-list="fileList"
            list-type="picture-card"
            :limit="3"
          >
            <el-icon><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="资源文件">
          <el-input v-model="formData.fileUrl" placeholder="资源文件URL" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="formData.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import request from '@/utils/request'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('添加资源')
const fileList = ref([])

const categoryOptions = [
  { value: 'notes', label: '课堂笔记' },
  { value: 'exam', label: '考试资料' },
  { value: 'textbook', label: '教材教辅' },
  { value: 'course', label: '网课资源' },
  { value: 'software', label: '软件工具' },
  { value: 'other', label: '其他资源' }
]

const searchForm = reactive({
  keyword: '',
  category: '',
  status: ''
})

const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const formData = reactive({
  id: null,
  title: '',
  category: '',
  description: '',
  price: 0,
  images: '',
  fileUrl: '',
  status: 1
})

const uploadUrl = computed(() => {
  return request.defaults.baseURL + '/api/study-resource/upload'
})

const uploadHeaders = computed(() => {
  const token = localStorage.getItem('token')
  return token ? { Authorization: `Bearer ${token}` } : {}
})

function getCategoryLabel(value) {
  const cat = categoryOptions.find(c => c.value === value)
  return cat ? cat.label : value
}

async function loadData() {
  loading.value = true
  try {
    const res = await request.get('/api/study-resource/list', {
      params: { page: pagination.page, size: pagination.size, ...searchForm }
    })
    if (res.data) {
      tableData.value = res.data.records || []
      pagination.total = res.data.total || 0
    }
  } catch (e) {
    console.error('加载资源列表失败', e)
  } finally {
    loading.value = false
  }
}

function resetSearch() {
  searchForm.keyword = ''
  searchForm.category = ''
  searchForm.status = ''
  loadData()
}

function handleAdd() {
  dialogTitle.value = '添加资源'
  formData.id = null
  formData.title = ''
  formData.category = ''
  formData.description = ''
  formData.price = 0
  formData.images = ''
  formData.fileUrl = ''
  formData.status = 1
  fileList.value = []
  dialogVisible.value = true
}

function handleEdit(row) {
  dialogTitle.value = '编辑资源'
  Object.assign(formData, {
    id: row.id,
    title: row.title,
    category: row.category,
    description: row.description,
    price: row.price,
    images: row.images || '',
    fileUrl: row.fileUrl || '',
    status: row.status
  })
  fileList.value = row.images ? row.images.split(',').map((url, i) => ({
    name: `image${i}`,
    url: fixImageUrl(url)
  })) : []
  dialogVisible.value = true
}

async function handleSubmit() {
  if (!formData.title) {
    ElMessage.warning('请输入资源标题')
    return
  }
  if (!formData.category) {
    ElMessage.warning('请选择分类')
    return
  }

  try {
    const data = { ...formData }
    if (formData.id) {
      await request.put('/api/study-resource', data)
      ElMessage.success('更新成功')
    } else {
      await request.post('/api/study-resource', data)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (e) {
    ElMessage.error('操作失败')
  }
}

async function handleToggleStatus(row) {
  try {
    await request.put('/api/study-resource', {
      id: row.id,
      status: row.status === 1 ? 0 : 1
    })
    ElMessage.success('操作成功')
    loadData()
  } catch (e) {
    ElMessage.error('操作失败')
  }
}

async function handleDelete(id) {
  try {
    await request.delete(`/api/study-resource/${id}`)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {
    ElMessage.error('删除失败')
  }
}

function handleUploadSuccess(response) {
  if (response.code === 200) {
    const url = response.data
    if (formData.images) {
      formData.images += ',' + url
    } else {
      formData.images = url
    }
    ElMessage.success('上传成功')
  } else {
    ElMessage.error('上传失败')
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
