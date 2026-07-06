<template>
  <div>
    <div class="toolbar">
      <el-button type="primary" @click="showCreateDialog = true">
        <el-icon><component :is="icons.Plus"/></el-icon>
        新增楼栋
      </el-button>
    </div>
    
    <el-table :data="buildings" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="楼栋名称" />
      <el-table-column prop="code" label="楼栋编码" />
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="editBuilding(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteBuilding(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog :title="editBuildingData.id ? '编辑楼栋' : '新增楼栋'" :visible.sync="showCreateDialog">
      <el-form :model="editBuildingData" label-width="100px">
        <el-form-item label="楼栋名称" prop="name">
          <el-input v-model="editBuildingData.name" />
        </el-form-item>
        <el-form-item label="楼栋编码" prop="code">
          <el-input v-model="editBuildingData.code" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showCreateDialog = false">取消</el-button>
        <el-button type="primary" @click="saveBuilding">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, markRaw, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { buildingApi } from '../api/api'

const icons = { Plus: markRaw(Plus) }
const buildings = ref([])
const showCreateDialog = ref(false)
const editBuildingData = ref({ id: null, name: '', code: '' })

const loadBuildings = async () => {
  try {
    const response = await buildingApi.getAll()
    buildings.value = response.data
  } catch (error) {
    console.error('加载楼栋失败:', error)
  }
}

const editBuilding = (building) => {
  editBuildingData.value = { ...building }
  showCreateDialog.value = true
}

const saveBuilding = async () => {
  try {
    if (editBuildingData.value.id) {
      await buildingApi.update(editBuildingData.value.id, editBuildingData.value)
    } else {
      await buildingApi.create(editBuildingData.value)
    }
    showCreateDialog.value = false
    editBuildingData.value = { id: null, name: '', code: '' }
    loadBuildings()
  } catch (error) {
    console.error('保存楼栋失败:', error)
  }
}

const deleteBuilding = async (id) => {
  try {
    await buildingApi.delete(id)
    loadBuildings()
  } catch (error) {
    console.error('删除楼栋失败:', error)
  }
}

onMounted(loadBuildings)
</script>

<style scoped>
.toolbar {
  margin-bottom: 20px;
}
</style>