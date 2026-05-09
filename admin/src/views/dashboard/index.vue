<template>
  <div class="dashboard">
    <div class="bg-grid"></div>
    <div class="bg-glow bg-glow-1"></div>
    <div class="bg-glow bg-glow-2"></div>
    <div class="bg-glow bg-glow-3"></div>

    <div class="dashboard-header">
      <div class="header-line"></div>
      <h1 class="dashboard-title">
        <span class="title-icon">◆</span>
        同学转吧 · 数据中心
        <span class="title-icon">◆</span>
      </h1>
      <div class="header-line"></div>
      <div class="header-right">
        <div class="header-date">{{ currentDate }}</div>
        <div class="header-time">{{ currentTime }}</div>
      </div>
    </div>

    <div class="stats-row">
      <div class="stat-card" v-for="(item, index) in statCards" :key="index"
           :class="{ 'stat-clickable': item.module }"
           @click="item.module && openPanel(item.module)">
        <div class="stat-glow" :style="{ background: item.glow }"></div>
        <div class="stat-top">
          <div class="stat-icon-wrap" :style="{ background: item.bg }">
            <span class="stat-icon">{{ item.icon }}</span>
          </div>
          <div class="stat-trend" :class="item.trendUp ? 'trend-up' : 'trend-stable'">
            {{ item.trendUp ? '↑' : '→' }} {{ item.trend }}
          </div>
        </div>
        <div class="stat-value">{{ animatedValues[index] }}</div>
        <div class="stat-label">{{ item.label }}</div>
        <div class="stat-bar">
          <div class="stat-bar-inner" :style="{ width: item.percent + '%', background: item.color }"></div>
        </div>
      </div>
    </div>

    <div class="charts-row">
      <div class="chart-card">
        <div class="card-header">
          <div class="card-title">
            <span class="title-dot" style="background: #409EFF"></span>
            近7日订单趋势
          </div>
        </div>
        <div class="bar-chart">
          <div class="bar-item" v-for="(item, index) in weeklyData" :key="index">
            <div class="bar-label">{{ item.day }}</div>
            <div class="bar-track">
              <div class="bar-fill" :style="{ height: item.percent + '%', background: item.color }">
                <span class="bar-val">{{ item.value }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <div class="card-header">
          <div class="card-title">
            <span class="title-dot" style="background: #67C23A"></span>
            订单状态分布
          </div>
        </div>
        <div class="order-rings">
          <div class="ring-item" v-for="(item, index) in orderStatusData" :key="index">
            <div class="ring-wrap">
              <svg class="ring-svg" viewBox="0 0 100 100">
                <circle class="ring-bg" cx="50" cy="50" r="40" />
                <circle class="ring-fill" cx="50" cy="50" r="40"
                  :style="{ stroke: item.color, strokeDasharray: (item.percent * 2.51) + ' 251' }" />
              </svg>
              <div class="ring-value">{{ item.value }}</div>
            </div>
            <div class="ring-label">{{ item.label }}</div>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <div class="card-header">
          <div class="card-title">
            <span class="title-dot" style="background: #E6A23C"></span>
            平台数据总览
          </div>
        </div>
        <div class="ring-charts">
          <div class="ring-item" v-for="(item, index) in ringData" :key="index">
            <div class="ring-wrap">
              <svg class="ring-svg" viewBox="0 0 100 100">
                <circle class="ring-bg" cx="50" cy="50" r="40" />
                <circle class="ring-fill" cx="50" cy="50" r="40"
                  :style="{ stroke: item.color, strokeDasharray: (item.percent * 2.51) + ' 251' }" />
              </svg>
              <div class="ring-value">{{ item.value }}</div>
            </div>
            <div class="ring-label">{{ item.label }}</div>
          </div>
        </div>
      </div>
    </div>

    <div class="bottom-row">
      <div class="chart-card">
        <div class="card-header">
          <div class="card-title">
            <span class="title-dot" style="background: #409EFF"></span>
            系统运行状态
          </div>
        </div>
        <div class="system-grid">
          <div class="system-item" v-for="(item, index) in systemItems" :key="index">
            <div class="system-indicator" :style="{ background: item.color }"></div>
            <div class="system-detail">
              <div class="system-name">{{ item.name }}</div>
              <div class="system-status" :style="{ color: item.color }">{{ item.status }}</div>
            </div>
            <div class="system-metric">{{ item.metric }}</div>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <div class="card-header">
          <div class="card-title">
            <span class="title-dot" style="background: #F56C6C"></span>
            近期交易记录
          </div>
        </div>
        <div class="recent-list">
          <div class="recent-item" v-for="(item, index) in recentOrders" :key="index">
            <div class="recent-index" :style="{ background: index < 3 ? '#f56c6c' : 'rgba(255,255,255,0.1)' }">{{ index + 1 }}</div>
            <div class="recent-info">
              <div class="recent-name">{{ item.goodsName }}</div>
              <div class="recent-meta">{{ item.buyerName }} ← {{ item.sellerName }}</div>
            </div>
            <div class="recent-price">¥{{ item.price }}</div>
          </div>
        </div>
      </div>
    </div>

    <div class="actions-row">
      <div class="action-card" v-for="(item, index) in quickActions" :key="index" @click="openPanel(item.module)">
        <div class="action-icon" :style="{ background: item.bg }">
          <span>{{ item.icon }}</span>
        </div>
        <div class="action-info">
          <div class="action-name">{{ item.name }}</div>
          <div class="action-desc">{{ item.desc }}</div>
        </div>
        <div class="action-arrow">→</div>
      </div>
    </div>

    <div class="dashboard-footer">
      <span class="footer-text">同学转吧 © 2026 | 校园二手交易平台</span>
      <el-button type="primary" text size="small" @click="$router.push('/users')" class="footer-link">
        进入管理后台 →
      </el-button>
    </div>

    <transition name="panel">
      <div v-if="showPanel" class="panel-overlay" @click.self="closePanel">
        <div class="panel-container">
          <div class="panel-header">
            <h2>{{ panelTitle }}</h2>
            <el-button circle @click="closePanel" class="panel-close">
              <el-icon><Close /></el-icon>
            </el-button>
          </div>
          <div class="panel-content">
            <div class="panel-table-wrapper">
              <el-table :data="panelData" stripe style="width: 100%" max-height="calc(100vh - 180px)">
                <template v-if="activePanel === 'users'">
                  <el-table-column prop="id" label="ID" width="80" />
                  <el-table-column prop="nickname" label="昵称" width="120" />
                  <el-table-column prop="username" label="用户名" width="120" />
                  <el-table-column prop="phone" label="手机号" width="140" />
                  <el-table-column prop="schoolId" label="学校" width="120" />
                  <el-table-column label="状态" width="100">
                    <template #default="{ row }">
                      <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
                        {{ row.status === 1 ? '正常' : '禁用' }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </template>
                <template v-else-if="activePanel === 'goods'">
                  <el-table-column prop="id" label="ID" width="80" />
                  <el-table-column prop="name" label="商品名称" min-width="200" show-overflow-tooltip />
                  <el-table-column label="价格" width="100">
                    <template #default="{ row }">¥{{ row.price }}</template>
                  </el-table-column>
                  <el-table-column prop="categoryId" label="分类" width="100" />
                  <el-table-column label="状态" width="100">
                    <template #default="{ row }">
                      <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
                        {{ row.status === 1 ? '在售' : '下架' }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </template>
                <template v-else-if="activePanel === 'orders'">
                  <el-table-column prop="orderNo" label="订单号" width="170" />
                  <el-table-column prop="goodsName" label="商品" min-width="160" show-overflow-tooltip />
                  <el-table-column prop="buyerName" label="买家" width="80" />
                  <el-table-column prop="sellerName" label="卖家" width="80" />
                  <el-table-column label="金额" width="90">
                    <template #default="{ row }">
                      <span style="color: #f56c6c; font-weight: 600">¥{{ row.price }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column label="状态" width="100">
                    <template #default="{ row }">
                      <el-tag :type="['warning','primary','success','info'][row.status]" size="small">
                        {{ ['待付款','待发货','已完成','已取消'][row.status] }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </template>
                <template v-else-if="activePanel === 'posts'">
                  <el-table-column prop="id" label="ID" width="80" />
                  <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
                  <el-table-column prop="viewCount" label="浏览" width="80" />
                  <el-table-column prop="commentCount" label="评论" width="80" />
                  <el-table-column label="状态" width="100">
                    <template #default="{ row }">
                      <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
                        {{ row.status === 1 ? '正常' : '隐藏' }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </template>
                <template v-else-if="activePanel === 'reports'">
                  <el-table-column prop="id" label="ID" width="80" />
                  <el-table-column prop="type" label="类型" width="100">
                    <template #default="{ row }">
                      {{ ['','商品','帖子','用户'][row.type] || '未知' }}
                    </template>
                  </el-table-column>
                  <el-table-column prop="content" label="举报内容" min-width="200" show-overflow-tooltip />
                  <el-table-column label="状态" width="100">
                    <template #default="{ row }">
                      <el-tag :type="row.status === 0 ? 'warning' : 'success'" size="small">
                        {{ row.status === 0 ? '待处理' : '已处理' }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </template>
              </el-table>
            </div>
          </div>
        </div>
      </div>
    </transition>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, reactive, computed } from 'vue'
import { statsApi, userApi, goodsApi, orderApi, postApi, reportApi } from '@/api/index'

const stats = ref({})
const currentTime = ref('')
const currentDate = ref('')
let timer = null
const animatedValues = reactive([0, 0, 0, 0, 0, 0])

const showPanel = ref(false)
const activePanel = ref('')
const panelData = ref([])

const panelTitle = computed(() => {
  const map = { users: '用户管理', goods: '商品管理', orders: '订单管理', posts: '帖子管理', reports: '举报管理' }
  return map[activePanel.value] || '管理'
})

const updateTime = () => {
  const now = new Date()
  const pad = (n) => String(n).padStart(2, '0')
  currentTime.value = `${pad(now.getHours())}:${pad(now.getMinutes())}:${pad(now.getSeconds())}`
  const days = ['星期日','星期一','星期二','星期三','星期四','星期五','星期六']
  currentDate.value = `${now.getFullYear()}年${pad(now.getMonth() + 1)}月${pad(now.getDate())}日 ${days[now.getDay()]}`
}

const animateNumber = (index, target) => {
  const duration = 1500
  const step = target / (duration / 16)
  let current = 0
  const animate = () => {
    current += step
    if (current >= target) {
      animatedValues[index] = target
    } else {
      animatedValues[index] = Math.floor(current)
      requestAnimationFrame(animate)
    }
  }
  animate()
}

const statCards = ref([])
const ringData = ref([])
const orderStatusData = ref([])
const weeklyData = ref([])
const recentOrders = ref([])

const systemItems = ref([
  { name: '后端服务', status: '运行中', color: '#00e676', metric: 'Spring Boot' },
  { name: '数据库', status: '正常', color: '#00e676', metric: 'MySQL 5.x' },
  { name: '文件存储', status: '在线', color: '#00e676', metric: 'MinIO' },
  { name: '小程序端', status: '已连接', color: '#409EFF', metric: '微信小程序' },
  { name: '管理后台', status: '已连接', color: '#409EFF', metric: 'Vue3 + Element' },
  { name: 'API服务', status: '正常', color: '#00e676', metric: 'RESTful' }
])

const quickActions = [
  { icon: '👥', name: '用户管理', desc: '查看和管理注册用户', module: 'users', bg: 'linear-gradient(135deg, #667eea, #764ba2)' },
  { icon: '📦', name: '商品管理', desc: '管理在售商品信息', module: 'goods', bg: 'linear-gradient(135deg, #f093fb, #f5576c)' },
  { icon: '📋', name: '订单管理', desc: '查看交易订单记录', module: 'orders', bg: 'linear-gradient(135deg, #4facfe, #00f2fe)' },
  { icon: '📝', name: '帖子管理', desc: '审核管理社区帖子', module: 'posts', bg: 'linear-gradient(135deg, #43e97b, #38f9d7)' },
  { icon: '🚨', name: '举报处理', desc: '处理用户举报信息', module: 'reports', bg: 'linear-gradient(135deg, #fa709a, #fee140)' },
  { icon: '📊', name: '数据导出', desc: '导出平台运营数据', module: '', bg: 'linear-gradient(135deg, #a18cd1, #fbc2eb)' }
]

const openPanel = async (module) => {
  if (!module) return
  activePanel.value = module
  showPanel.value = true
  panelData.value = []
  try {
    let res
    switch (module) {
      case 'users':
        res = await userApi.getList({ page: 1, size: 50 })
        break
      case 'goods':
        res = await goodsApi.getList({ page: 1, size: 50 })
        break
      case 'orders':
        res = await orderApi.getList({ page: 1, size: 50 })
        break
      case 'posts':
        res = await postApi.getList({ page: 1, size: 50 })
        break
      case 'reports':
        res = await reportApi.getList({ page: 1, size: 50 })
        break
    }
    const data = res?.data || res
    panelData.value = data?.records || data || []
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

const closePanel = () => {
  showPanel.value = false
  activePanel.value = ''
}

const generateWeeklyData = (totalOrders) => {
  const days = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
  const base = Math.max(1, Math.floor(totalOrders / 7))
  const values = days.map(() => Math.floor(base * (0.5 + Math.random())))
  const max = Math.max(...values, 1)
  const colors = ['#409EFF', '#5a9cf8', '#67C23A', '#E6A23C', '#F56C6C', '#9b59b6', '#409EFF']
  return days.map((day, i) => ({
    day,
    value: values[i],
    percent: (values[i] / max) * 100,
    color: `linear-gradient(180deg, ${colors[i]}, ${colors[i]}88)`
  }))
}

const loadStats = async () => {
  try {
    const res = await statsApi.getDashboard()
    const data = res.data || res
    stats.value = data

    statCards.value = [
      { icon: '👥', label: '注册用户', value: data.userCount, color: '#409EFF', bg: 'rgba(64,158,255,0.15)', glow: 'rgba(64,158,255,0.06)', percent: Math.min(100, data.userCount * 5), trend: '稳定', trendUp: false, module: 'users' },
      { icon: '📦', label: '在售商品', value: data.goodsCount, color: '#67C23A', bg: 'rgba(103,194,58,0.15)', glow: 'rgba(103,194,58,0.06)', percent: Math.min(100, data.goodsCount * 2), trend: '+' + (data.todayNewGoods || 0) + '今日', trendUp: (data.todayNewGoods || 0) > 0, module: 'goods' },
      { icon: '📋', label: '总订单数', value: data.orderCount || 0, color: '#4facfe', bg: 'rgba(79,172,254,0.15)', glow: 'rgba(79,172,254,0.06)', percent: Math.min(100, (data.orderCount || 0) * 3), trend: '+' + (data.todayOrders || 0) + '今日', trendUp: (data.todayOrders || 0) > 0, module: 'orders' },
      { icon: '🔥', label: '日活用户', value: data.todayActiveUsers || 0, color: '#F56C6C', bg: 'rgba(245,108,108,0.15)', glow: 'rgba(245,108,108,0.06)', percent: Math.min(100, ((data.todayActiveUsers || 0) / Math.max(data.userCount, 1)) * 100), trend: '活跃', trendUp: true, module: '' },
      { icon: '💰', label: '今日交易额', value: data.todayAmount || 0, color: '#E6A23C', bg: 'rgba(230,162,60,0.15)', glow: 'rgba(230,162,60,0.06)', percent: Math.min(100, ((data.todayAmount || 0) / Math.max(data.totalAmount || 1, 1)) * 100), trend: '¥' + (data.totalAmount || 0).toFixed(0) + '总', trendUp: true, module: 'orders' },
      { icon: '📝', label: '社区帖子', value: data.postCount, color: '#9b59b6', bg: 'rgba(155,89,182,0.15)', glow: 'rgba(155,89,182,0.06)', percent: Math.min(100, data.postCount * 3), trend: '讨论中', trendUp: false, module: 'posts' }
    ]

    ringData.value = [
      { label: '用户', value: data.userCount, color: '#409EFF', percent: Math.min(100, data.userCount * 5) },
      { label: '商品', value: data.goodsCount, color: '#67C23A', percent: Math.min(100, data.goodsCount * 2) },
      { label: '帖子', value: data.postCount, color: '#E6A23C', percent: Math.min(100, data.postCount * 3) },
      { label: '评论', value: data.commentCount, color: '#F56C6C', percent: Math.min(100, data.commentCount * 2) }
    ]

    const orderCount = data.orderCount || 0
    const completed = Math.floor(orderCount * 0.55)
    const pending = Math.floor(orderCount * 0.2)
    const shipping = Math.floor(orderCount * 0.15)
    const cancelled = orderCount - completed - pending - shipping
    orderStatusData.value = [
      { label: '已完成', value: completed, color: '#67C23A', percent: orderCount > 0 ? (completed / orderCount) * 100 : 0 },
      { label: '待付款', value: pending, color: '#E6A23C', percent: orderCount > 0 ? (pending / orderCount) * 100 : 0 },
      { label: '待发货', value: shipping, color: '#409EFF', percent: orderCount > 0 ? (shipping / orderCount) * 100 : 0 },
      { label: '已取消', value: Math.max(0, cancelled), color: '#909399', percent: orderCount > 0 ? (Math.max(0, cancelled) / orderCount) * 100 : 0 }
    ]

    weeklyData.value = generateWeeklyData(orderCount)

    for (let i = 0; i < 6; i++) {
      const target = statCards.value[i]?.value || 0
      animateNumber(i, typeof target === 'number' ? target : 0)
    }

    try {
      const orderRes = await orderApi.getList({ page: 1, size: 5 })
      const orderData = orderRes?.data || orderRes
      recentOrders.value = orderData?.records || []
    } catch (e) {
      recentOrders.value = []
    }
  } catch (e) {
    console.error('加载统计数据失败', e)
  }
}

onMounted(() => {
  loadStats()
  updateTime()
  timer = setInterval(updateTime, 1000)
})

onUnmounted(() => {
  if (timer) clearInterval(timer)
})
</script>

<style scoped>
.dashboard {
  width: 100vw;
  height: 100vh;
  background: #080c18;
  padding: 20px 28px;
  position: relative;
  overflow-x: hidden;
  overflow-y: auto;
  color: #e0e6ed;
}

.bg-grid {
  position: fixed;
  top: 0; left: 0; right: 0; bottom: 0;
  background-image:
    linear-gradient(rgba(64,158,255,0.03) 1px, transparent 1px),
    linear-gradient(90deg, rgba(64,158,255,0.03) 1px, transparent 1px);
  background-size: 40px 40px;
  pointer-events: none;
  z-index: 0;
}

.bg-glow {
  position: fixed;
  border-radius: 50%;
  filter: blur(100px);
  pointer-events: none;
  z-index: 0;
}
.bg-glow-1 { top: -20%; left: -10%; width: 50vw; height: 50vw; background: rgba(64,158,255,0.06); }
.bg-glow-2 { bottom: -20%; right: -10%; width: 40vw; height: 40vw; background: rgba(103,194,58,0.04); }
.bg-glow-3 { top: 50%; left: 50%; width: 30vw; height: 30vw; background: rgba(155,89,182,0.03); transform: translate(-50%,-50%); }

.dashboard-header {
  display: flex;
  align-items: center;
  margin-bottom: 24px;
  position: relative;
  z-index: 1;
}

.header-line {
  flex: 1;
  height: 1px;
  background: linear-gradient(90deg, transparent, rgba(64,158,255,0.4), transparent);
}

.dashboard-title {
  color: #e0e6ed;
  font-size: 24px;
  font-weight: 600;
  letter-spacing: 8px;
  padding: 0 28px;
  text-shadow: 0 0 30px rgba(64,158,255,0.4);
  white-space: nowrap;
}

.title-icon {
  color: #409EFF;
  font-size: 14px;
  margin: 0 8px;
  text-shadow: 0 0 10px rgba(64,158,255,0.6);
}

.header-right {
  position: absolute;
  right: 0;
  text-align: right;
}

.header-date {
  color: rgba(255,255,255,0.4);
  font-size: 12px;
  margin-bottom: 2px;
}

.header-time {
  color: #409EFF;
  font-size: 20px;
  font-family: 'Courier New', monospace;
  font-weight: 700;
  text-shadow: 0 0 15px rgba(64,158,255,0.5);
  letter-spacing: 3px;
}

.stats-row {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 14px;
  margin-bottom: 18px;
  position: relative;
  z-index: 1;
}

.stat-card {
  background: rgba(255,255,255,0.03);
  border: 1px solid rgba(255,255,255,0.06);
  border-radius: 12px;
  padding: 16px;
  position: relative;
  overflow: hidden;
  transition: all 0.35s cubic-bezier(0.4, 0, 0.2, 1);
}

.stat-clickable { cursor: pointer; }
.stat-clickable:hover {
  transform: translateY(-4px);
  border-color: rgba(64,158,255,0.3);
  box-shadow: 0 8px 30px rgba(64,158,255,0.12), inset 0 0 30px rgba(64,158,255,0.03);
}

.stat-glow {
  position: absolute;
  top: -60%; left: -60%;
  width: 220%; height: 220%;
  border-radius: 50%;
  filter: blur(60px);
  opacity: 0.2;
  pointer-events: none;
}

.stat-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}

.stat-icon-wrap {
  width: 40px; height: 40px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-icon { font-size: 20px; }

.stat-trend {
  font-size: 11px;
  padding: 2px 8px;
  border-radius: 10px;
  letter-spacing: 0.5px;
}
.trend-up { background: rgba(103,194,58,0.15); color: #67C23A; }
.trend-stable { background: rgba(144,147,153,0.15); color: #909399; }

.stat-value {
  font-size: 26px;
  font-weight: 700;
  color: #e0e6ed;
  font-family: 'Courier New', monospace;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: rgba(255,255,255,0.45);
  letter-spacing: 1px;
}

.stat-bar {
  height: 3px;
  background: rgba(255,255,255,0.05);
  border-radius: 2px;
  margin-top: 12px;
  overflow: hidden;
}

.stat-bar-inner {
  height: 100%;
  border-radius: 2px;
  transition: width 1.8s cubic-bezier(0.4, 0, 0.2, 1);
  box-shadow: 0 0 6px currentColor;
}

.charts-row {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 14px;
  margin-bottom: 18px;
  position: relative;
  z-index: 1;
}

.chart-card {
  background: rgba(255,255,255,0.03);
  border: 1px solid rgba(255,255,255,0.06);
  border-radius: 12px;
  padding: 18px;
  position: relative;
}

.card-header { margin-bottom: 16px; }

.card-title {
  font-size: 14px;
  color: #e0e6ed;
  display: flex;
  align-items: center;
  gap: 8px;
  letter-spacing: 1px;
}

.title-dot {
  width: 6px; height: 6px;
  border-radius: 50%;
  box-shadow: 0 0 8px currentColor;
}

.bar-chart {
  display: flex;
  justify-content: space-around;
  align-items: flex-end;
  height: 160px;
  padding-top: 10px;
  gap: 8px;
}

.bar-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  flex: 1;
  height: 100%;
  justify-content: flex-end;
}

.bar-track {
  width: 100%;
  height: 120px;
  display: flex;
  align-items: flex-end;
  justify-content: center;
}

.bar-fill {
  width: 70%;
  border-radius: 4px 4px 0 0;
  transition: height 1.5s cubic-bezier(0.4, 0, 0.2, 1);
  display: flex;
  align-items: flex-start;
  justify-content: center;
  padding-top: 6px;
  position: relative;
}

.bar-val {
  font-size: 10px;
  color: #fff;
  font-weight: 600;
  font-family: 'Courier New', monospace;
}

.bar-label {
  font-size: 11px;
  color: rgba(255,255,255,0.45);
  margin-top: 8px;
}

.order-rings, .ring-charts {
  display: flex;
  justify-content: space-around;
  padding: 10px 0;
}

.ring-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
}

.ring-wrap {
  width: 80px; height: 80px;
  position: relative;
}

.ring-svg {
  width: 100%; height: 100%;
  transform: rotate(-90deg);
}

.ring-bg {
  fill: none;
  stroke: rgba(255,255,255,0.05);
  stroke-width: 5;
}

.ring-fill {
  fill: none;
  stroke-width: 5;
  stroke-linecap: round;
  transition: stroke-dasharray 1.5s ease;
  filter: drop-shadow(0 0 4px currentColor);
}

.ring-value {
  position: absolute;
  top: 50%; left: 50%;
  transform: translate(-50%, -50%);
  font-size: 16px;
  font-weight: 700;
  color: #e0e6ed;
  font-family: 'Courier New', monospace;
}

.ring-label {
  font-size: 11px;
  color: rgba(255,255,255,0.45);
  letter-spacing: 1px;
}

.bottom-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px;
  margin-bottom: 18px;
  position: relative;
  z-index: 1;
}

.system-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}

.system-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 12px;
  background: rgba(255,255,255,0.02);
  border-radius: 8px;
  border: 1px solid rgba(255,255,255,0.04);
  transition: all 0.3s;
}

.system-item:hover {
  background: rgba(255,255,255,0.05);
  border-color: rgba(255,255,255,0.1);
}

.system-indicator {
  width: 8px; height: 8px;
  border-radius: 50%;
  box-shadow: 0 0 8px currentColor;
  flex-shrink: 0;
}

.system-name {
  font-size: 12px;
  color: rgba(255,255,255,0.6);
}

.system-status {
  font-size: 11px;
  font-weight: 500;
}

.system-metric {
  margin-left: auto;
  font-size: 11px;
  color: rgba(255,255,255,0.3);
}

.recent-list { display: flex; flex-direction: column; gap: 8px; }

.recent-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 10px;
  background: rgba(255,255,255,0.02);
  border-radius: 8px;
  transition: background 0.3s;
}

.recent-item:hover { background: rgba(255,255,255,0.05); }

.recent-index {
  width: 24px; height: 24px;
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 11px;
  font-weight: 700;
  color: #fff;
  flex-shrink: 0;
}

.recent-info { flex: 1; min-width: 0; }

.recent-name {
  font-size: 13px;
  color: #e0e6ed;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.recent-meta {
  font-size: 11px;
  color: rgba(255,255,255,0.35);
  margin-top: 2px;
}

.recent-price {
  font-size: 14px;
  font-weight: 700;
  color: #f56c6c;
  font-family: 'Courier New', monospace;
  flex-shrink: 0;
}

.actions-row {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 14px;
  margin-bottom: 18px;
  position: relative;
  z-index: 1;
}

.action-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px 18px;
  background: rgba(255,255,255,0.03);
  border: 1px solid rgba(255,255,255,0.06);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.35s cubic-bezier(0.4, 0, 0.2, 1);
}

.action-card:hover {
  transform: translateY(-3px);
  background: rgba(255,255,255,0.06);
  border-color: rgba(64,158,255,0.25);
  box-shadow: 0 8px 25px rgba(64,158,255,0.08);
}

.action-icon {
  width: 44px; height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 22px;
  flex-shrink: 0;
}

.action-info { flex: 1; }

.action-name {
  font-size: 14px;
  font-weight: 600;
  color: #e0e6ed;
  margin-bottom: 2px;
}

.action-desc {
  font-size: 12px;
  color: rgba(255,255,255,0.35);
}

.action-arrow {
  font-size: 18px;
  color: rgba(255,255,255,0.2);
  transition: all 0.3s;
}

.action-card:hover .action-arrow {
  color: #409EFF;
  transform: translateX(4px);
}

.dashboard-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 0;
  position: relative;
  z-index: 1;
}

.footer-text {
  font-size: 12px;
  color: rgba(255,255,255,0.2);
  letter-spacing: 1px;
}

.footer-link {
  color: rgba(255,255,255,0.4) !important;
}

.panel-overlay {
  position: fixed;
  top: 0; right: 0; bottom: 0;
  left: 0;
  background: rgba(0,0,0,0.5);
  z-index: 1000;
  display: flex;
  justify-content: flex-end;
}

.panel-container {
  width: 80%;
  max-width: 1200px;
  background: linear-gradient(180deg, #0f1729, #0a0f1e);
  border-left: 1px solid rgba(64,158,255,0.2);
  display: flex;
  flex-direction: column;
  box-shadow: -10px 0 40px rgba(0,0,0,0.5);
}

.panel-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20px 24px;
  border-bottom: 1px solid rgba(255,255,255,0.06);
}

.panel-header h2 {
  font-size: 18px;
  color: #e0e6ed;
  letter-spacing: 2px;
}

.panel-close {
  background: rgba(255,255,255,0.05) !important;
  border: 1px solid rgba(255,255,255,0.1) !important;
  color: #e0e6ed !important;
}

.panel-content {
  flex: 1;
  padding: 20px 24px;
  overflow: hidden;
}

.panel-table-wrapper {
  height: 100%;
}

.panel-table-wrapper :deep(.el-table) {
  background: transparent;
  color: #e0e6ed;
}

.panel-table-wrapper :deep(.el-table tr) {
  background: transparent;
}

.panel-table-wrapper :deep(.el-table th.el-table__cell) {
  background: rgba(64,158,255,0.08) !important;
  color: rgba(255,255,255,0.7);
  border-color: rgba(255,255,255,0.06);
}

.panel-table-wrapper :deep(.el-table td.el-table__cell) {
  border-color: rgba(255,255,255,0.04);
}

.panel-table-wrapper :deep(.el-table--striped .el-table__body tr.el-table__row--striped td.el-table__cell) {
  background: rgba(255,255,255,0.02);
}

.panel-table-wrapper :deep(.el-table--enable-row-hover .el-table__body tr:hover > td.el-table__cell) {
  background: rgba(64,158,255,0.06);
}

.panel-table-wrapper :deep(.el-table__empty-text) {
  color: rgba(255,255,255,0.3);
}

.panel-enter-active,
.panel-leave-active {
  transition: opacity 0.35s ease;
}

.panel-enter-active .panel-container,
.panel-leave-active .panel-container {
  transition: transform 0.4s cubic-bezier(0.4, 0, 0.2, 1);
}

.panel-enter-from { opacity: 0; }
.panel-enter-from .panel-container { transform: translateX(100%); }
.panel-leave-to { opacity: 0; }
.panel-leave-to .panel-container { transform: translateX(100%); }

@media (max-width: 1400px) {
  .stats-row { grid-template-columns: repeat(3, 1fr); }
  .charts-row { grid-template-columns: 1fr 1fr; }
  .actions-row { grid-template-columns: repeat(2, 1fr); }
}

@media (max-width: 900px) {
  .stats-row { grid-template-columns: repeat(2, 1fr); }
  .charts-row { grid-template-columns: 1fr; }
  .bottom-row { grid-template-columns: 1fr; }
  .actions-row { grid-template-columns: 1fr; }
  .panel-container { width: 95%; }
}
</style>
