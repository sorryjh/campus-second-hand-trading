<template>
  <div class="order-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>订单管理</span>
          <div class="header-stats">
            <el-tag type="info">共 {{ pagination.total }} 条</el-tag>
          </div>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="订单号">
          <el-input v-model="searchForm.keyword" placeholder="搜索订单号/商品名/买家/卖家" clearable style="width: 280px" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="全部状态" clearable style="width: 140px">
            <el-option label="待付款" :value="0" />
            <el-option label="待发货" :value="1" />
            <el-option label="已完成" :value="2" />
            <el-option label="已取消" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">
            <el-icon><Search /></el-icon> 查询
          </el-button>
          <el-button @click="resetSearch">
            <el-icon><Refresh /></el-icon> 重置
          </el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe border style="width: 100%">
        <el-table-column prop="orderNo" label="订单号" width="170" show-overflow-tooltip />
        <el-table-column label="商品" min-width="200">
          <template #default="{ row }">
            <div class="goods-info">
              <el-image
                v-if="row.goodsImage"
                :src="fixImageUrl(row.goodsImage)"
                :preview-src-list="[fixImageUrl(row.goodsImage)]"
                fit="cover"
                class="goods-thumb"
                preview-teleported
              />
              <span class="goods-name">{{ row.goodsName }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="buyerName" label="买家" width="90" />
        <el-table-column prop="sellerName" label="卖家" width="90" />
        <el-table-column prop="price" label="金额" width="100" sortable>
          <template #default="{ row }">
            <span class="price">¥{{ (row.price || 0).toFixed(2) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusType(row.status)" size="small" effect="plain">
              {{ statusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" width="170" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleView(row)">详情</el-button>
            <el-dropdown @command="(cmd) => handleStatusChange(row, cmd)" v-if="row.status !== 2 && row.status !== 3">
              <el-button type="warning" link size="small">
                更改状态 <el-icon class="el-icon--right"><arrow-down /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item :command="0" v-if="row.status !== 0">待付款</el-dropdown-item>
                  <el-dropdown-item :command="1" v-if="row.status !== 1">待发货</el-dropdown-item>
                  <el-dropdown-item :command="2">已完成</el-dropdown-item>
                  <el-dropdown-item :command="3" divided>取消订单</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
            <el-popconfirm title="确定删除该订单？" @confirm="handleDelete(row.id)">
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
        @current-change="loadData"
        @size-change="loadData"
      />
    </el-card>

    <el-dialog v-model="dialogVisible" title="订单详情" width="600px" destroy-on-close>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="订单号" :span="2">{{ currentOrder.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="商品名称" :span="2">{{ currentOrder.goodsName }}</el-descriptions-item>
        <el-descriptions-item label="商品图片" :span="2">
          <el-image v-if="currentOrder.goodsImage" :src="fixImageUrl(currentOrder.goodsImage)" style="width: 100px; height: 100px; border-radius: 8px" fit="cover" />
        </el-descriptions-item>
        <el-descriptions-item label="成交金额">
          <span class="price">¥{{ (currentOrder.price || 0).toFixed(2) }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="statusType(currentOrder.status)">{{ statusText(currentOrder.status) }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="买家">{{ currentOrder.buyerName }}</el-descriptions-item>
        <el-descriptions-item label="卖家">{{ currentOrder.sellerName }}</el-descriptions-item>
        <el-descriptions-item label="联系方式" :span="2">{{ currentOrder.contactInfo || '-' }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ currentOrder.remark || '-' }}</el-descriptions-item>
        <el-descriptions-item label="下单时间">{{ currentOrder.createTime }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ currentOrder.updateTime }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { orderApi } from '@/api/index'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const currentOrder = ref({})

const searchForm = reactive({
  keyword: '',
  status: ''
})

const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

function statusText(status) {
  return ['待付款', '待发货', '已完成', '已取消'][status] || '未知'
}

function statusType(status) {
  return ['warning', 'primary', 'success', 'info'][status] || 'info'
}

async function loadData() {
  loading.value = true
  try {
    const params = {
      page: pagination.page,
      size: pagination.size
    }
    if (searchForm.keyword) params.keyword = searchForm.keyword
    if (searchForm.status !== '' && searchForm.status !== null) params.status = searchForm.status
    const res = await orderApi.getList(params)
    const pageData = res.data || res
    tableData.value = pageData.records || []
    pagination.total = pageData.total || 0
  } catch (e) {
    console.error('加载订单列表失败', e)
  } finally {
    loading.value = false
  }
}

function resetSearch() {
  searchForm.keyword = ''
  searchForm.status = ''
  pagination.page = 1
  loadData()
}

function handleView(row) {
  currentOrder.value = { ...row }
  dialogVisible.value = true
}

async function handleStatusChange(row, newStatus) {
  try {
    await orderApi.updateStatus(row.id, newStatus)
    ElMessage.success('状态更新成功')
    loadData()
  } catch (e) {
    ElMessage.error('状态更新失败')
  }
}

async function handleDelete(id) {
  try {
    await orderApi.delete(id)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.goods-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.goods-thumb {
  width: 48px;
  height: 48px;
  border-radius: 6px;
  flex-shrink: 0;
}

.goods-name {
  font-size: 13px;
  color: #333;
}

.price {
  color: #f56c6c;
  font-weight: 600;
  font-size: 14px;
}
</style>
