<template>
  <div class="report-manage">
    <el-card>
      <template #header><span>举报管理</span></template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="状态"><el-select v-model="searchForm.status" placeholder="选择状态" clearable><el-option label="待处理" :value="0" /><el-option label="已处理" :value="1" /></el-select></el-form-item>
        <el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="reporterName" label="举报人" width="100" />
        <el-table-column prop="targetType" label="类型" width="80">
          <template #default="{ row }">{{ row.targetType === 'goods' ? '商品' : '帖子' }}</template>
        </el-table-column>
        <el-table-column prop="reason" label="原因" min-width="150" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }"><el-tag :type="row.status === 0 ? 'warning' : 'success'" size="small">{{ row.status === 0 ? '待处理' : '已处理' }}</el-tag></template>
        </el-table-column>
        <el-table-column prop="createTime" label="时间" width="170" />
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button v-if="row.status === 0" type="primary" link size="small" @click="handleProcess(row)">处理</el-button>
            <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)"><template #reference><el-button type="danger" link size="small">删除</el-button></template></el-popconfirm>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination v-model:current-page="pagination.page" v-model:page-size="pagination.size" :total="pagination.total" :page-sizes="[10,20,50]" layout="total,sizes,prev,pager,next,jumper" class="pagination" @change="loadData" />
    </el-card>

    <el-dialog v-model="dialogVisible" title="处理举报" width="450px">
      <el-form :model="processForm" label-width="80px">
        <el-form-item label="处理结果"><el-input v-model="processForm.result" type="textarea" rows="3" placeholder="请输入处理结果说明" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="submitProcess">提交</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const processForm = reactive({ id: null, result: '' })
const searchForm = reactive({ status: '' })
const pagination = reactive({ page: 1, size: 10, total: 0 })

async function loadData() {
  loading.value = true
  try {
    const res = await request.get('/api/admin/reports', { params: { page: pagination.page, size: pagination.size, ...searchForm } })
    if (res.data) { tableData.value = res.data.records || []; pagination.total = res.data.total || 0 }
  } catch (e) { console.error(e) }
  finally { loading.value = false }
}

function handleProcess(row) { processForm.id = row.id; processForm.result = ''; dialogVisible.value = true }

async function submitProcess() {
  try { await request.put(`/api/admin/reports/${processForm.id}/handle`, { result: processForm.result }); ElMessage.success('处理成功'); dialogVisible.value = false; loadData() }
  catch (e) { ElMessage.error('操作失败') }
}

async function handleDelete(id) {
  try { await request.delete(`/api/admin/reports/${id}`); ElMessage.success('删除成功'); loadData() }
  catch (e) { ElMessage.error('删除失败') }
}

onMounted(() => loadData())
</script>

<style scoped>.search-form{margin-bottom:20px}.pagination{margin-top:20px;display:flex;justify-content:flex-end}</style>
