<template>
  <div class="goods-list-container">
    <h2 class="page-title">商品列表</h2>
    
    <!-- 搜索栏 -->
    <el-card shadow="never" class="search-card">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px;">
        <el-form :inline="true" :model="queryParams">
          <el-form-item label="商品名称">
            <el-input v-model="queryParams.name" placeholder="请输入商品名称" clearable />
          </el-form-item>
          <el-form-item label="上架状态">
            <el-select v-model="queryParams.publishStatus" placeholder="请选择" clearable>
              <el-option label="已上架" :value="1" />
              <el-option label="已下架" :value="0" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="handleSearch">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
            <el-button @click="handleReset">
              <el-icon><Refresh /></el-icon>
              重置
            </el-button>
          </el-form-item>
        </el-form>
        <el-button type="success" @click="handleAdd">
          <el-icon><Plus /></el-icon>
          添加商品
        </el-button>
      </div>
    </el-card>
    
    <!-- 表格 -->
    <el-card shadow="never" class="table-card">
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="商品名称" min-width="200" show-overflow-tooltip />
        <el-table-column prop="minPrice" label="价格" width="120">
          <template #default="{ row }">
            ¥{{ row.minPrice }} - ¥{{ row.maxPrice }}
          </template>
        </el-table-column>
        <el-table-column prop="saleCount" label="销量" width="100" />
        <el-table-column prop="publishStatus" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.publishStatus === 1 ? 'success' : 'info'">
              {{ row.publishStatus === 1 ? '已上架' : '已下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button 
              link 
              :type="row.publishStatus === 1 ? 'warning' : 'success'" 
              size="small"
              @click="handleToggleStatus(row)"
            >
              {{ row.publishStatus === 1 ? '下架' : '上架' }}
            </el-button>
            <el-button link type="danger" size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <!-- 分页 -->
      <el-pagination
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="fetchData"
        @current-change="fetchData"
        style="margin-top: 20px; justify-content: flex-end;"
      />
    </el-card>
    
    <!-- 添加/编辑商品对话框 -->
    <el-dialog 
      v-model="dialogVisible" 
      :title="dialogTitle" 
      width="600px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="商品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入商品名称" />
        </el-form-item>
        <el-form-item label="副标题" prop="subtitle">
          <el-input v-model="form.subtitle" placeholder="请输入副标题" />
        </el-form-item>
        <el-form-item label="分类ID" prop="categoryId">
          <el-input-number v-model="form.categoryId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="品牌ID" prop="brandId">
          <el-input-number v-model="form.brandId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="最低价格" prop="minPrice">
          <el-input-number v-model="form.minPrice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="最高价格" prop="maxPrice">
          <el-input-number v-model="form.maxPrice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="封面图片" prop="coverImage">
          <el-input v-model="form.coverImage" placeholder="请输入图片URL" />
        </el-form-item>
        <el-form-item label="上架状态">
          <el-radio-group v-model="form.publishStatus">
            <el-radio :label="1">上架</el-radio>
            <el-radio :label="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus } from '@element-plus/icons-vue'
import { getSpuPage, updateSpuStatus, deleteSpu, addSpu, updateSpu } from '@/api/goods'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('添加商品')
const submitLoading = ref(false)
const formRef = ref(null)
const isEdit = ref(false)

const form = reactive({
  id: null,
  name: '',
  subtitle: '',
  categoryId: 1,
  brandId: 1,
  minPrice: 0,
  maxPrice: 0,
  coverImage: 'https://via.placeholder.com/400x400?text=Product',
  publishStatus: 1
})

const rules = {
  name: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择分类', trigger: 'blur' }],
  brandId: [{ required: true, message: '请选择品牌', trigger: 'blur' }],
  minPrice: [{ required: true, message: '请输入价格', trigger: 'blur' }]
}

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  name: '',
  publishStatus: null
})

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getSpuPage(queryParams)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取数据失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  fetchData()
}

const handleReset = () => {
  queryParams.name = ''
  queryParams.publishStatus = null
  handleSearch()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '添加商品'
  resetForm()
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑商品'
  // 填充表单数据
  Object.assign(form, {
    id: row.id,
    name: row.name,
    subtitle: row.subtitle || '',
    categoryId: row.categoryId,
    brandId: row.brandId,
    minPrice: row.minPrice,
    maxPrice: row.maxPrice,
    coverImage: row.coverImage || '',
    publishStatus: row.publishStatus
  })
  dialogVisible.value = true
}

const resetForm = () => {
  form.id = null
  form.name = ''
  form.subtitle = ''
  form.categoryId = 1
  form.brandId = 1
  form.minPrice = 0
  form.maxPrice = 0
  form.coverImage = 'https://via.placeholder.com/400x400?text=Product'
  form.publishStatus = 1
  if (formRef.value) {
    formRef.value.clearValidate()
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (!valid) return
    
    submitLoading.value = true
    try {
      if (isEdit.value) {
        await updateSpu(form)
        ElMessage.success('更新成功')
      } else {
        await addSpu(form)
        ElMessage.success('添加成功')
      }
      dialogVisible.value = false
      fetchData()
    } catch (error) {
      console.error('操作失败:', error)
    } finally {
      submitLoading.value = false
    }
  })
}

const handleToggleStatus = async (row) => {
  const newStatus = row.publishStatus === 1 ? 0 : 1
  const action = newStatus === 1 ? '上架' : '下架'
  
  try {
    await ElMessageBox.confirm(`确定要${action}该商品吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await updateSpuStatus(row.id, { publishStatus: newStatus })
    ElMessage.success(`${action}成功`)
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('操作失败:', error)
    }
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await deleteSpu(row.id)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}
</script>

<style scoped lang="scss">
.goods-list-container {
  .page-title {
    margin-bottom: 20px;
    font-size: 20px;
    color: #333;
  }
  
  .search-card {
    margin-bottom: 20px;
  }
  
  .table-card {
    :deep(.el-card__body) {
      padding: 20px;
    }
  }
}
</style>
