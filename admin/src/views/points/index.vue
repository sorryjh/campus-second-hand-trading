<template>
  <div class="points-manage">
    <el-row :gutter="20" class="stat-cards">
      <el-col :span="6">
        <el-card class="stat-card"><div class="stat-number">{{ stats.totalUsers || 0 }}</div><div class="stat-label">参与用户数</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card"><div class="stat-number">{{ stats.totalPoints || 0 }}</div><div class="stat-label">累计发放积分</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card"><div class="stat-number">{{ stats.todaySignin || 0 }}</div><div class="stat-label">今日签到人数</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card"><div class="stat-number">{{ stats.exchangeCount || 0 }}</div><div class="stat-label">兑换次数</div></el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top:20px">
      <template #header><span>积分排行榜 (TOP 10)</span></template>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column label="排名" width="80" type="index" />
        <el-table-column prop="nickname" label="用户昵称" min-width="150" />
        <el-table-column prop="totalPoints" label="总积分" width="100">
          <template #default="{ row }"><b style="color:#E6A23C">{{ row.totalPoints || 0 }}</b></template>
        </el-table-column>
        <el-table-column prop="continuousDays" label="连续签到" width="100" />
        <el-table-column prop="totalDays" label="累计签到" width="100" />
        <el-table-column prop="lastSigninDate" label="最后签到" width="170" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleView(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="积分详情" width="500px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="用户">{{ currentUser.nickname }}</el-descriptions-item>
        <el-descriptions-item label="总积分"><b>{{ currentUser.totalPoints || 0 }}</b></el-descriptions-item>
        <el-descriptions-item label="连续签到">{{ currentUser.continuousDays || 0 }}天</el-descriptions-item>
        <el-descriptions-item label="累计签到">{{ currentUser.totalDays || 0 }}天</el-descriptions-item>
        <el-descriptions-item label="最后签到">{{ currentUser.lastSigninDate || '未签到' }}</el-descriptions-item>
      </el-descriptions>
      <h4 style="margin-top:15px;">积分记录</h4>
      <el-table :data="pointLogs" size="small" stripe>
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }"><el-tag size="small" :type="row.points > 0 ? 'success' : 'danger'">{{ row.type }}</el-tag></template>
        </el-table-column>
        <el-table-column prop="points" label="积分变化" width="100">
          <template #default="{ row }">{{ row.points > 0 ? '+' : '' }}{{ row.points }}</template>
        </el-table-column>
        <el-table-column prop="description" label="备注" />
        <el-table-column prop="createTime" label="时间" width="170" />
      </el-table>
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
const currentUser = ref({})
const pointLogs = ref([])
const stats = reactive({ totalUsers: 0, totalPoints: 0, todaySignin: 0, exchangeCount: 0 })

async function loadData() {
  loading.value = true
  try {
    const res = await request.get('/api/points/rank')
    if (res.data) {
      tableData.value = Array.isArray(res.data) ? res.data : []
      stats.totalUsers = tableData.value.length
      const pointsList = tableData.value.map(u => u.totalPoints || 0)
      stats.totalPoints = pointsList.reduce((a, b) => a + b, 0)
    }
  } catch (e) { console.error(e) }
  finally { loading.value = false }
}

async function handleView(row) {
  currentUser.value = row
  try {
    const res = await request.get(`/api/points/logs/${row.userId}`)
    if (res.data) pointLogs.value = res.data
  } catch (e) {}
  dialogVisible.value = true
}

onMounted(() => loadData())
</script>

<style scoped>.stat-cards{margin-bottom:0}.stat-card{text-align:center}.stat-number{font-size:28px;font-weight:bold;color:#333;margin-bottom:5px}.stat-label{font-size:14px;color:#999}</style>
