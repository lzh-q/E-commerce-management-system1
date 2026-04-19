<template>
  <div class="dashboard-container">
    <h2 class="page-title">数据看板</h2>
    
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #e6f7ff;">
              <el-icon size="32" color="#1677ff"><ShoppingCart /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.goodsCount }}</div>
              <div class="stat-label">商品总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #f6ffed;">
              <el-icon size="32" color="#52c41a"><Document /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.orderCount }}</div>
              <div class="stat-label">订单总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #fff7e6;">
              <el-icon size="32" color="#faad14"><Money /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">¥{{ stats.totalSales }}</div>
              <div class="stat-label">销售总额</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #fff1f0;">
              <el-icon size="32" color="#ff4d4f"><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.userCount }}</div>
              <div class="stat-label">用户总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts">
      <el-col :span="16">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>销售趋势</span>
            </div>
          </template>
          <div ref="salesChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>快捷操作</span>
            </div>
          </template>
          <div class="quick-actions">
            <el-button type="primary" @click="$router.push('/goods/list')">
              <el-icon><Plus /></el-icon>
              新增商品
            </el-button>
            <el-button type="success" @click="$router.push('/order/list')">
              <el-icon><List /></el-icon>
              查看订单
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { onMounted, ref, reactive } from 'vue'
import * as echarts from 'echarts'
import { ShoppingCart, Document, Money, User, Plus, List } from '@element-plus/icons-vue'
import { getDashboardStats, getSalesTrend } from '@/api/dashboard'

const salesChartRef = ref(null)

// 统计数据
const stats = reactive({
  goodsCount: 0,
  orderCount: 0,
  totalSales: '0.00',
  userCount: 0
})

onMounted(() => {
  fetchStats()
  initSalesChart()
})

// 获取统计数据
const fetchStats = async () => {
  try {
    const res = await getDashboardStats()
    Object.assign(stats, res.data)
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
}

// 初始化销售图表
const initSalesChart = async () => {
  const chart = echarts.init(salesChartRef.value)
  
  try {
    // 获取真实数据
    const res = await getSalesTrend()
    const trendData = res.data
    
    // 处理数据格式
    const dates = trendData.map(item => item.date)
    const amounts = trendData.map(item => Number(item.amount))
    
    const option = {
      title: {
        text: '近7天销售数据',
        left: 'center',
        textStyle: {
          fontSize: 14,
          fontWeight: 'normal'
        }
      },
      tooltip: {
        trigger: 'axis',
        formatter: '{b}: ¥{c}'
      },
      xAxis: {
        type: 'category',
        data: dates.length > 0 ? dates : ['暂无数据']
      },
      yAxis: {
        type: 'value',
        axisLabel: {
          formatter: '¥{value}'
        }
      },
      series: [
        {
          name: '销售额',
          data: amounts.length > 0 ? amounts : [0],
          type: 'line',
          smooth: true,
          itemStyle: {
            color: '#1677ff'
          },
          areaStyle: {
            color: {
              type: 'linear',
              x: 0,
              y: 0,
              x2: 0,
              y2: 1,
              colorStops: [
                { offset: 0, color: 'rgba(22, 119, 255, 0.3)' },
                { offset: 1, color: 'rgba(22, 119, 255, 0.05)' }
              ]
            }
          }
        }
      ]
    }
    
    chart.setOption(option)
  } catch (error) {
    console.error('获取销售趋势失败:', error)
    // 显示空图表
    chart.setOption({
      title: { text: '暂无数据', left: 'center' }
    })
  }
  
  window.addEventListener('resize', () => {
    chart.resize()
  })
}
</script>

<style scoped lang="scss">
.dashboard-container {
  .page-title {
    margin-bottom: 20px;
    font-size: 20px;
    color: #333;
  }
  
  .stats-cards {
    margin-bottom: 20px;
    
    .stat-card {
      :deep(.el-card__body) {
        padding: 20px;
      }
      
      .stat-content {
        display: flex;
        align-items: center;
        gap: 16px;
        
        .stat-icon {
          width: 64px;
          height: 64px;
          border-radius: 8px;
          display: flex;
          align-items: center;
          justify-content: center;
        }
        
        .stat-info {
          flex: 1;
          
          .stat-value {
            font-size: 24px;
            font-weight: bold;
            color: #333;
            margin-bottom: 4px;
          }
          
          .stat-label {
            font-size: 14px;
            color: #999;
          }
        }
      }
    }
  }
  
  .charts {
    .card-header {
      font-size: 16px;
      font-weight: 500;
      color: #333;
    }
    
    .quick-actions {
      display: flex;
      flex-direction: column;
      gap: 12px;
      
      .el-button {
        width: 100%;
      }
    }
  }
}
</style>
