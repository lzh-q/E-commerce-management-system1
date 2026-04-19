<template>
  <div class="order-detail-container">
    <h2 class="page-title">订单详情</h2>
    
    <el-card shadow="never" class="info-card">
      <template #header>
        <div class="card-header">订单信息</div>
      </template>
      <el-descriptions :column="3" border>
        <el-descriptions-item label="订单号">{{ orderInfo.orderSn }}</el-descriptions-item>
        <el-descriptions-item label="订单状态">
          <el-tag :type="getStatusType(orderInfo.orderStatus)">
            {{ getStatusText(orderInfo.orderStatus) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="下单时间">{{ orderInfo.createTime }}</el-descriptions-item>
        <el-descriptions-item label="收货人">{{ orderInfo.receiverName }}</el-descriptions-item>
        <el-descriptions-item label="联系电话">{{ orderInfo.receiverPhone }}</el-descriptions-item>
        <el-descriptions-item label="支付时间">{{ orderInfo.paymentTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="订单金额">¥{{ orderInfo.totalAmount }}</el-descriptions-item>
        <el-descriptions-item label="实付金额">¥{{ orderInfo.payAmount }}</el-descriptions-item>
        <el-descriptions-item label="运费">¥{{ orderInfo.freightAmount }}</el-descriptions-item>
        <el-descriptions-item label="收货地址" :span="3">
          {{ orderInfo.receiverProvince }} {{ orderInfo.receiverCity }} {{ orderInfo.receiverRegion }} {{ orderInfo.receiverAddress }}
        </el-descriptions-item>
      </el-descriptions>
    </el-card>
    
    <el-card shadow="never" class="goods-card">
      <template #header>
        <div class="card-header">商品清单</div>
      </template>
      <el-table :data="orderItems" border>
        <el-table-column prop="spuName" label="商品名称" min-width="200" />
        <el-table-column prop="skuSpecs" label="规格" width="150" />
        <el-table-column prop="price" label="单价" width="120">
          <template #default="{ row }">¥{{ row.price }}</template>
        </el-table-column>
        <el-table-column prop="quantity" label="数量" width="100" />
        <el-table-column prop="totalAmount" label="小计" width="120">
          <template #default="{ row }">¥{{ row.totalAmount }}</template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-card shadow="never" class="action-card">
      <el-button v-if="orderInfo.orderStatus === 1" type="success" @click="handleDelivery">发货</el-button>
      <el-button @click="$router.back()">返回</el-button>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getOrderById, deliveryOrder } from '@/api/order'

const route = useRoute()
const orderInfo = ref({})
const orderItems = ref([])

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res = await getOrderById(route.params.id)
    orderInfo.value = res.data.order
    orderItems.value = res.data.orderItems
  } catch (error) {
    console.error('获取订单详情失败:', error)
  }
}

const getStatusText = (status) => {
  const statusMap = { 0: '待付款', 1: '待发货', 2: '待收货', 3: '已完成', 4: '已取消', 5: '售后中' }
  return statusMap[status] || '未知'
}

const getStatusType = (status) => {
  const typeMap = { 0: 'info', 1: 'warning', 2: 'primary', 3: 'success', 4: 'danger', 5: 'danger' }
  return typeMap[status] || ''
}

const handleDelivery = async () => {
  try {
    await deliveryOrder(orderInfo.value.id)
    ElMessage.success('发货成功')
    fetchData()
  } catch (error) {
    console.error('发货失败:', error)
  }
}
</script>

<style scoped lang="scss">
.order-detail-container {
  .page-title {
    margin-bottom: 20px;
    font-size: 20px;
    color: #333;
  }
  
  .info-card, .goods-card, .action-card {
    margin-bottom: 20px;
    
    .card-header {
      font-size: 16px;
      font-weight: 500;
    }
  }
  
  .action-card {
    text-align: right;
  }
}
</style>
