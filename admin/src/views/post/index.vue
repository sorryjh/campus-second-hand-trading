<template>
  <div class="post-manage">
    <el-card>
      <template #header><span>帖子管理</span></template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="搜索标题/内容" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.type" placeholder="全部分类" clearable>
            <el-option v-for="t in typeOptions" :key="t.value" :label="t.label" :value="t.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="审核状态">
          <el-select v-model="searchForm.auditStatus" placeholder="全部状态" clearable>
            <el-option label="待审核" :value="0" />
            <el-option label="已通过" :value="1" />
            <el-option label="已拒绝" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
        <el-table-column prop="typeName" label="分类" width="100" />
        <el-table-column prop="username" label="作者" width="100" />
        <el-table-column prop="viewCount" label="浏览量" width="80" />
        <el-table-column prop="commentCount" label="评论数" width="80" />
        <el-table-column prop="auditStatus" label="审核状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusTagType(row.auditStatus)" size="small">{{ statusText(row.auditStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发布时间" width="170" />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleView(row)">查看</el-button>
            <el-button v-if="row.auditStatus !== 1" type="success" link size="small" @click="handleReview(row.id, 1)">通过</el-button>
            <el-button v-if="row.auditStatus !== 2" type="warning" link size="small" @click="handleReview(row.id, 2)">拒绝</el-button>
            <el-popconfirm title="确定删除该帖子？" @confirm="handleDelete(row.id)">
              <template #reference><el-button type="danger" link size="small">删除</el-button></template>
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

    <el-dialog v-model="dialogVisible" title="帖子详情" width="600px">
      <h3>{{ currentPost.title }}</h3>
      <p style="color: #999; margin: 10px 0;">
        作者：{{ currentPost.username }} | 分类：{{ currentPost.typeName }} | 审核状态：
        <el-tag :type="statusTagType(currentPost.auditStatus)" size="small">{{ statusText(currentPost.auditStatus) }}</el-tag>
        | 时间：{{ currentPost.createTime }}
      </p>
      <div style="padding: 15px; background: #f5f5f5; border-radius: 8px; line-height: 1.8; white-space: pre-wrap;">{{ currentPost.content }}</div>
      <div v-if="currentPost.location" style="margin-top: 12px; color: #1E88E5; font-size: 14px;">
        📍 {{ currentPost.location }}
      </div>
      <div v-if="currentPost.images" style="margin-top: 15px; display: flex; flex-wrap: wrap; gap: 10px;">
        <el-image
          v-for="(img, idx) in currentPost.images.split(',')"
          :key="idx"
          :src="fixImageUrl(img)"
          style="width: 120px; height: 120px; border-radius: 8px;"
          fit="cover"
          :preview-src-list="currentPost.images.split(',').map(i => fixImageUrl(i))"
          :initial-index="idx"
        />
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const currentPost = ref({})
const searchForm = reactive({ keyword: '', type: null, auditStatus: null })
const pagination = reactive({ page: 1, size: 10, total: 0 })

const typeOptions = [
  { value: 1, label: '失物招领' },
  { value: 2, label: '表白墙' },
  { value: 3, label: '兼职信息' },
  { value: 4, label: '社团招新' },
  { value: 5, label: '拼车回家' },
  { value: 6, label: '附近租房' },
  { value: 7, label: '学习搭子' },
  { value: 8, label: '其他' }
]

function statusText(status) {
  const map = { 0: '待审核', 1: '已通过', 2: '已拒绝' }
  return map[status] || '未知'
}

function statusTagType(status) {
  const map = { 0: 'warning', 1: 'success', 2: 'danger' }
  return map[status] || 'info'
}

async function loadData() {
  loading.value = true
  try {
    const params = { page: pagination.page, size: pagination.size }
    if (searchForm.keyword) params.keyword = searchForm.keyword
    if (searchForm.type !== null && searchForm.type !== '') params.type = searchForm.type
    if (searchForm.auditStatus !== null && searchForm.auditStatus !== '') params.auditStatus = searchForm.auditStatus

    const res = await request.get('/api/admin/posts', { params })
    if (res.data) {
      tableData.value = res.data.records || []
      pagination.total = res.data.total || 0
    }
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

function handleView(row) {
  currentPost.value = row
  dialogVisible.value = true
}

async function handleReview(id, auditStatus) {
  const action = auditStatus === 1 ? '通过' : '拒绝'
  try {
    await request.put(`/api/admin/posts/${id}/review`, null, { params: { auditStatus } })
    ElMessage.success(`审核${action}成功`)
    loadData()
  } catch (e) {
    ElMessage.error(`审核${action}失败`)
  }
}

async function handleDelete(id) {
  try {
    await request.delete(`/api/admin/posts/${id}`)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {
    ElMessage.error('删除失败')
  }
}

onMounted(() => loadData())
</script>

<style scoped>
.search-form {
  margin-bottom: 20px;
}
.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
