<template>
  <div class="system-menu-container">
    <h2 class="page-title">菜单管理</h2>
    
    <el-card shadow="never">
      <el-button type="success" @click="handleAdd(null)">新增菜单</el-button>
      
      <el-table
        :data="tableData"
        v-loading="loading"
        border
        stripe
        row-key="id"
        :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
        style="margin-top: 20px;"
      >
        <el-table-column prop="menuName" label="菜单名称" min-width="200" />
        <el-table-column prop="icon" label="图标" width="100">
          <template #default="{ row }">
            <el-icon v-if="row.icon"><component :is="row.icon" /></el-icon>
          </template>
        </el-table-column>
        <el-table-column prop="menuType" label="类型" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.menuType === 1" type="info">目录</el-tag>
            <el-tag v-else-if="row.menuType === 2" type="primary">菜单</el-tag>
            <el-tag v-else type="warning">按钮</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="path" label="路由路径" width="200" />
        <el-table-column prop="perms" label="权限标识" width="200" />
        <el-table-column prop="sort" label="排序" width="80" />
        <el-table-column prop="visible" label="可见" width="80">
          <template #default="{ row }">
            <el-tag :type="row.visible === 1 ? 'success' : 'info'">
              {{ row.visible === 1 ? '显示' : '隐藏' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" size="small" @click="handleAdd(row)">新增</el-button>
            <el-button link type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button link type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 新增/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="上级菜单">
          <el-tree-select
            v-model="form.parentId"
            :data="menuTreeOptions"
            :props="{ label: 'menuName', value: 'id' }"
            check-strictly
            placeholder="请选择上级菜单"
          />
        </el-form-item>
        <el-form-item label="菜单名称">
          <el-input v-model="form.menuName" />
        </el-form-item>
        <el-form-item label="菜单类型">
          <el-radio-group v-model="form.menuType">
            <el-radio :label="1">目录</el-radio>
            <el-radio :label="2">菜单</el-radio>
            <el-radio :label="3">按钮</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="路由路径" v-if="form.menuType !== 3">
          <el-input v-model="form.path" />
        </el-form-item>
        <el-form-item label="组件路径" v-if="form.menuType === 2">
          <el-input v-model="form.component" />
        </el-form-item>
        <el-form-item label="权限标识" v-if="form.menuType === 3">
          <el-input v-model="form.perms" />
        </el-form-item>
        <el-form-item label="菜单图标" v-if="form.menuType !== 3">
          <el-input v-model="form.icon" placeholder="如：Setting" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sort" :min="0" />
        </el-form-item>
        <el-form-item label="是否可见" v-if="form.menuType !== 3">
          <el-switch v-model="form.visible" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" />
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
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const menuTreeOptions = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')

const form = reactive({
  id: null,
  parentId: 0,
  menuName: '',
  menuType: 2,
  path: '',
  component: '',
  perms: '',
  icon: '',
  sort: 0,
  visible: 1,
  status: 1
})

onMounted(() => {
  fetchData()
})

const fetchData = () => {
  loading.value = true
  // TODO: 调用后端接口
  tableData.value = [
    {
      id: 1,
      parentId: 0,
      menuName: '系统管理',
      menuType: 1,
      path: '/system',
      icon: 'Setting',
      sort: 1,
      visible: 1,
      status: 1,
      children: [
        { id: 2, parentId: 1, menuName: '用户管理', menuType: 2, path: '/system/user', component: 'system/user/index', perms: 'system:user:view', icon: 'User', sort: 1, visible: 1, status: 1 }
      ]
    }
  ]
  menuTreeOptions.value = [{ id: 0, menuName: '顶级菜单', children: tableData.value }]
  loading.value = false
}

const handleAdd = (row) => {
  dialogTitle.value = '新增菜单'
  Object.assign(form, {
    id: null,
    parentId: row ? row.id : 0,
    menuName: '',
    menuType: 2,
    path: '',
    component: '',
    perms: '',
    icon: '',
    sort: 0,
    visible: 1,
    status: 1
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑菜单'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessage.success('删除成功')
  fetchData()
}

const handleSubmit = () => {
  ElMessage.success('操作成功')
  dialogVisible.value = false
  fetchData()
}
</script>

<style scoped lang="scss">
.system-menu-container {
  .page-title {
    margin-bottom: 20px;
    font-size: 20px;
    color: #333;
  }
}
</style>
