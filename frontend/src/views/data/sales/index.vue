<template>
  <div class="data-sales-container">
    <h2 class="page-title">销售统计</h2>
    
    <!-- 时间筛选 -->
    <el-card shadow="never" class="filter-card">
      <el-radio-group v-model="timeRange" @change="handleTimeRangeChange">
        <el-radio-button label="today">今日</el-radio-button>
        <el-radio-button label="week">近7天</el-radio-button>
        <el-radio-button label="month">近30天</el-radio-button>
        <el-radio-button label="custom">自定义</el-radio-button>
      </el-radio-group>
      <el-date-picker
        v-if="timeRange === 'custom'"
        v-model="customDate"
        type="daterange"
        range-separator="至"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        style="margin-left: 20px;"
      />
    </el-card>
    
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-value">¥123,456</div>
          <div class="stat-label">销售总额</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-value">1,234</div>
          <div class="stat-label">订单总数</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-value">¥99.9</div>
          <div class="stat-label">客单价</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-value">89%</div>
          <div class="stat-label">转化率</div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 销售趋势图 -->
    <el-card shadow="hover" class="chart-card">
      <template #header>
        <div class="card-header">销售趋势</div>
      </template>
      <div ref="salesChartRef" style="height: 400px;"></div>
    </el-card>
    
    <!-- TOP商品排行 -->
    <el-card shadow="hover" class="rank-card">
      <template #header>
        <div class="card-header">TOP10 商品排行</div>
      </template>
      <el-table :data="topProducts" border>
        <el-table-column type="index" label="排名" width="80" />
        <el-table-column prop="spuName" label="商品名称" min-width="200" />
        <el-table-column prop="saleCount" label="销量" width="120" />
        <el-table-column prop="saleAmount" label="销售额" width="150">
          <template #default="{ row }">¥{{ row.saleAmount }}</template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import { getSalesSummary, getSalesTrend, getTopProducts } from '@/api/statistics'

const timeRange = ref('week')
const customDate = ref([])
const salesChartRef = ref(null)
const topProducts = ref([])

onMounted(() => {
  initSalesChart()
  fetchTopProducts()
})

const initSalesChart = async () => {
  try {
    const res = await getSalesTrend(timeRange.value)
    const { dates, salesData, orderData } = res.data
    
    const chart = echarts.init(salesChartRef.value)
    
    const option = {
      tooltip: {
        trigger: 'axis'
      },
      legend: {
        data: ['销售额', '订单数']
      },
      xAxis: {
        type: 'category',
        data: dates
      },
      yAxis: [
        { type: 'value', name: '销售额(元)' },
        { type: 'value', name: '订单数' }
      ],
      series: [
        {
          name: '销售额',
          type: 'line',
          data: salesData,
          smooth: true,
          itemStyle: { color: '#1677ff' }
        },
        {
          name: '订单数',
          type: 'bar',
          yAxisIndex: 1,
          data: orderData,
          itemStyle: { color: '#52c41a' }
        }
      ]
    }
    
    chart.setOption(option)
    
    window.addEventListener('resize', () => {
      chart.resize()
    })
  } catch (error) {
    console.error('获取趋势数据失败:', error)
  }
}

const fetchTopProducts = async () => {
  try {
    const res = await getTopProducts(10)
    topProducts.value = res.data
  } catch (error) {
    console.error('获取TOP商品失败:', error)
  }
}

const handleTimeRangeChange = () => {
  initSalesChart()
}
</script>

<style scoped lang="scss">
.data-sales-container {
  .page-title {
    margin-bottom: 20px;
    font-size: 20px;
    color: #333;
  }
  
  .filter-card {
    margin-bottom: 20px;
  }
  
  .stats-cards {
    margin-bottom: 20px;
    
    .stat-card {
      text-align: center;
      
      .stat-value {
        font-size: 28px;
        font-weight: bold;
        color: #1677ff;
        margin-bottom: 8px;
      }
      
      .stat-label {
        font-size: 14px;
        color: #999;
      }
    }
  }
  
  .chart-card, .rank-card {
    margin-bottom: 20px;
    
    .card-header {
      font-size: 16px;
      font-weight: 500;
    }
  }
}
</style>
