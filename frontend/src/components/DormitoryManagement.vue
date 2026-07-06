<template>
  <div>
    <div class="toolbar">
      <el-select v-model="selectedBuildingId" placeholder="选择楼栋" style="width: 200px; margin-right: 10px;">
        <el-option label="全部楼栋" :value="''" />
        <el-option v-for="building in buildings" :key="building.id" :label="building.name" :value="building.id" />
      </el-select>
      <el-button type="primary" @click="showCreateDialog = true">
        <el-icon><component :is="icons.Plus"/></el-icon>
        新增宿舍
      </el-button>
    </div>
    
    <el-table :data="filteredDormitories" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column label="所属楼栋" width="150">
        <template #default="scope">
          {{ getBuildingName(scope.row.buildingId) }}
        </template>
      </el-table-column>
      <el-table-column prop="roomNumber" label="宿舍号" />
      <el-table-column prop="floor" label="楼层" />
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="editDormitory(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteDormitory(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog :title="editDormitoryData.id ? '编辑宿舍' : '新增宿舍'" :visible.sync="showCreateDialog">
      <el-form :model="editDormitoryData" label-width="100px">
        <el-form-item label="所属楼栋" prop="buildingId">
          <el-select v-model="editDormitoryData.buildingId" placeholder="请选择楼栋">
            <el-option v-for="building in buildings" :key="building.id" :label="building.name" :value="building.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="宿舍号" prop="roomNumber">
          <el-input v-model="editDormitoryData.roomNumber" />
        </el-form-item>
        <el-form-item label="楼层" prop="floor">
          <el-input type="number" v-model="editDormitoryData.floor" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showCreateDialog = false">取消</el-button>
        <el-button type="primary" @click="saveDormitory">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, markRaw, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { dormitoryApi, buildingApi } from '../api/api'

const icons = { Plus: markRaw(Plus) }
const buildings = ref([])
const dormitories = ref([])
const selectedBuildingId = ref('')
const showCreateDialog = ref(false)
const editDormitoryData = ref({ id: null, buildingId: null, roomNumber: '', floor: 1 })

const filteredDormitories = computed(() => {
  if (!selectedBuildingId.value) return dormitories.value
  return dormitories.value.filter(d => d.buildingId === Number(selectedBuildingId.value))
})

const getBuildingName = (buildingId) => {
  const building = buildings.value.find(b => b.id === buildingId)
  return building ? building.name : '未知'
}

const loadBuildings = async () => {
  try {
    const response = await buildingApi.getAll()
    buildings.value = response.data
  } catch (error) {
    console.error('加载楼栋失败:', error)
  }
}

const loadDormitories = async () => {
  try {
    const response = await dormitoryApi.getAll()
    dormitories.value = response.data
  } catch (error) {
    console.error('加载宿舍失败:', error)
  }
}

const editDormitory = (dormitory) => {
  editDormitoryData.value = { ...dormitory }
  showCreateDialog.value = true
}

const saveDormitory = async () => {
  try {
    if (editDormitoryData.value.id) {
      await dormitoryApi.update(editDormitoryData.value.id, editDormitoryData.value)
    } else {
      await dormitoryApi.create(editDormitoryData.value)
    }
    showCreateDialog.value = false
    editDormitoryData.value = { id: null, buildingId: null, roomNumber: '', floor: 1 }
    loadDormitories()
  } catch (error) {
    console.error('保存宿舍失败:', error)
  }
}

const deleteDormitory = async (id) => {
  try {
    await dormitoryApi.delete(id)
    loadDormitories()
  } catch (error) {
    console.error('删除宿舍失败:', error)
  }
}

onMounted(() => {
  loadBuildings()
  loadDormitories()
})
</script>

<style scoped>
.toolbar {
  margin-bottom: 20px;
}
</style>