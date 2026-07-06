<template>
  <div>
    <div class="toolbar">
      <el-select v-model="filterBuildingId" placeholder="选择楼栋" style="width: 200px; margin-right: 10px;">
        <el-option label="全部楼栋" :value="''" />
        <el-option v-for="building in buildings" :key="building.id" :label="building.name" :value="building.id" />
      </el-select>
      <el-select v-model="filterNoteType" placeholder="按备注类型筛选" style="width: 200px; margin-right: 10px;">
        <el-option label="全部类型" :value="''" />
        <el-option v-for="type in noteTypes" :key="type.value" :label="type.label" :value="type.value" />
      </el-select>
      <el-button type="primary" @click="showCreateDialog = true">
        <el-icon><component :is="icons.Plus"/></el-icon>
        新增储物柜
      </el-button>
    </div>
    
    <el-table :data="filteredLockers" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="code" label="柜体编号" />
      <el-table-column prop="capacity" label="容量规格" />
      <el-table-column label="所属楼栋" width="150">
        <template #default="scope">
          {{ getBuildingName(scope.row.buildingId) }}
        </template>
      </el-table-column>
      <el-table-column label="绑定宿舍" width="150">
        <template #default="scope">
          {{ scope.row.dormitoryId ? getDormitoryRoomNumber(scope.row.dormitoryId) : '未绑定' }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'ACTIVE' ? 'success' : 'warning'">
            {{ scope.row.status === 'ACTIVE' ? '在用' : '停用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="280">
        <template #default="scope">
          <el-button size="small" @click="viewLockerDetail(scope.row)">详情</el-button>
          <el-button size="small" @click="editLocker(scope.row)">编辑</el-button>
          <el-button size="small" type="warning" @click="showChangeDormitory(scope.row)">调整宿舍</el-button>
          <el-button size="small" type="danger" @click="deleteLocker(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog title="新增/编辑储物柜" :visible.sync="showCreateDialog" width="500px">
      <el-form :model="editLockerData" label-width="120px">
        <el-form-item label="柜体编号" prop="code">
          <el-input v-model="editLockerData.code" />
        </el-form-item>
        <el-form-item label="容量规格" prop="capacity">
          <el-input v-model="editLockerData.capacity" />
        </el-form-item>
        <el-form-item label="所属楼栋" prop="buildingId">
          <el-select v-model="editLockerData.buildingId" placeholder="请选择楼栋">
            <el-option v-for="building in buildings" :key="building.id" :label="building.name" :value="building.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="绑定宿舍" prop="dormitoryId">
          <el-select v-model="editLockerData.dormitoryId" placeholder="请选择宿舍(可选)">
            <el-option :value="''" label="未绑定" />
            <el-option v-for="dorm in filteredDormitoriesForSelect" :key="dorm.id" :label="dorm.roomNumber" :value="dorm.id" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showCreateDialog = false">取消</el-button>
        <el-button type="primary" @click="saveLocker">确定</el-button>
      </template>
    </el-dialog>
    
    <el-dialog title="储物柜详情" :visible.sync="showDetailDialog" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="柜体编号">{{ lockerDetail.code }}</el-descriptions-item>
        <el-descriptions-item label="容量规格">{{ lockerDetail.capacity }}</el-descriptions-item>
        <el-descriptions-item label="所属楼栋">{{ lockerDetail.buildingName }}</el-descriptions-item>
        <el-descriptions-item label="绑定宿舍">{{ lockerDetail.dormitoryRoomNumber || '未绑定' }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="lockerDetail.status === 'ACTIVE' ? 'success' : 'warning'">
            {{ lockerDetail.status === 'ACTIVE' ? '在用' : '停用' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ lockerDetail.createdAt }}</el-descriptions-item>
      </el-descriptions>
      
      <div style="margin-top: 20px;">
        <h4>备注信息</h4>
        <div class="notes-container">
          <div v-for="type in noteTypes" :key="type.value" class="note-section">
            <div class="note-header">
              <span>{{ type.label }}</span>
              <el-button size="mini" @click="openNoteEdit(type.value)">编辑</el-button>
            </div>
            <div class="note-content">
              <p>{{ getNoteContentByType(type.value) || '暂无备注' }}</p>
            </div>
          </div>
        </div>
      </div>
      
      <template #footer>
        <el-button @click="showDetailDialog = false">关闭</el-button>
      </template>
    </el-dialog>
    
    <el-dialog :title="'编辑' + getNoteTypeLabel(currentEditNoteType)" :visible.sync="showNoteEditDialog">
      <el-form :model="editNoteData" label-width="80px">
        <el-form-item label="备注内容">
          <el-textarea v-model="editNoteData.content" :rows="5" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showNoteEditDialog = false">取消</el-button>
        <el-button type="primary" @click="saveNote">确定</el-button>
      </template>
    </el-dialog>
    
    <el-dialog title="调整绑定宿舍" :visible.sync="showChangeDormitoryDialog" width="400px">
      <el-form :model="changeDormitoryData" label-width="100px">
        <el-form-item label="新宿舍" prop="newDormitoryId">
          <el-select v-model="changeDormitoryData.newDormitoryId" placeholder="请选择宿舍">
            <el-option v-for="dorm in allDormitories" :key="dorm.id" :label="getBuildingName(dorm.buildingId) + '-' + dorm.roomNumber" :value="dorm.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="调整原因" prop="changeReason">
          <el-input v-model="changeDormitoryData.changeReason" />
        </el-form-item>
        <el-form-item label="操作人" prop="operator">
          <el-input v-model="changeDormitoryData.operator" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showChangeDormitoryDialog = false">取消</el-button>
        <el-button type="primary" @click="submitChangeDormitory">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, markRaw, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { lockerApi, buildingApi, dormitoryApi, noteApi } from '../api/api'

const icons = { Plus: markRaw(Plus) }

const noteTypes = [
  { value: 'USER_GROUP', label: '使用人群' },
  { value: 'EQUIPMENT', label: '配套物件' },
  { value: 'LAYOUT', label: '布局说明' }
]

const buildings = ref([])
const dormitories = ref([])
const lockers = ref([])
const filterBuildingId = ref('')
const filterNoteType = ref('')
const showCreateDialog = ref(false)
const showDetailDialog = ref(false)
const showNoteEditDialog = ref(false)
const showChangeDormitoryDialog = ref(false)

const editLockerData = ref({ id: null, code: '', capacity: '', buildingId: null, dormitoryId: null })
const lockerDetail = ref({})
const lockerNotes = ref([])
const currentEditNoteType = ref('')
const editNoteData = ref({ content: '' })
const changeDormitoryData = ref({ lockerId: null, newDormitoryId: null, changeReason: '', operator: '' })

const allDormitories = computed(() => dormitories.value)

const filteredDormitoriesForSelect = computed(() => {
  if (!editLockerData.value.buildingId) return []
  return dormitories.value.filter(d => d.buildingId === editLockerData.value.buildingId)
})

const filteredLockers = computed(() => {
  let result = [...lockers.value]
  if (filterBuildingId.value) {
    result = result.filter(l => l.buildingId === Number(filterBuildingId.value))
  }
  return result
})

const getBuildingName = (buildingId) => {
  const building = buildings.value.find(b => b.id === buildingId)
  return building ? building.name : '未知'
}

const getDormitoryRoomNumber = (dormitoryId) => {
  const dorm = dormitories.value.find(d => d.id === dormitoryId)
  return dorm ? dorm.roomNumber : '未知'
}

const getNoteContentByType = (noteType) => {
  const note = lockerNotes.value.find(n => n.noteType === noteType)
  return note ? note.content : ''
}

const getNoteTypeLabel = (noteType) => {
  const type = noteTypes.find(t => t.value === noteType)
  return type ? type.label : noteType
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

const loadLockers = async () => {
  try {
    const response = await lockerApi.getAll()
    lockers.value = response.data
  } catch (error) {
    console.error('加载储物柜失败:', error)
  }
}

const editLocker = (locker) => {
  editLockerData.value = { ...locker }
  showCreateDialog.value = true
}

const saveLocker = async () => {
  try {
    const data = { ...editLockerData.value }
    if (data.dormitoryId === '') data.dormitoryId = null
    if (editLockerData.value.id) {
      await lockerApi.update(editLockerData.value.id, data)
    } else {
      await lockerApi.create(data)
    }
    showCreateDialog.value = false
    editLockerData.value = { id: null, code: '', capacity: '', buildingId: null, dormitoryId: null }
    loadLockers()
  } catch (error) {
    console.error('保存储物柜失败:', error)
  }
}

const deleteLocker = async (id) => {
  try {
    await lockerApi.delete(id)
    loadLockers()
  } catch (error) {
    console.error('删除储物柜失败:', error)
  }
}

const viewLockerDetail = async (locker) => {
  try {
    const response = await lockerApi.getById(locker.id)
    lockerDetail.value = response.data
    const notesResponse = await noteApi.getByLocker(locker.id)
    lockerNotes.value = notesResponse.data
    showDetailDialog.value = true
  } catch (error) {
    console.error('加载储物柜详情失败:', error)
  }
}

const openNoteEdit = (noteType) => {
  currentEditNoteType.value = noteType
  editNoteData.value = { content: getNoteContentByType(noteType) }
  showNoteEditDialog.value = true
}

const saveNote = async () => {
  try {
    const existingNote = lockerNotes.value.find(n => n.noteType === currentEditNoteType.value)
    if (existingNote) {
      await noteApi.update(existingNote.id, { noteType: currentEditNoteType.value, content: editNoteData.value.content })
    } else {
      await noteApi.create(lockerDetail.value.id, { noteType: currentEditNoteType.value, content: editNoteData.value.content })
    }
    showNoteEditDialog.value = false
    const notesResponse = await noteApi.getByLocker(lockerDetail.value.id)
    lockerNotes.value = notesResponse.data
  } catch (error) {
    console.error('保存备注失败:', error)
  }
}

const showChangeDormitory = (locker) => {
  changeDormitoryData.value = { lockerId: locker.id, newDormitoryId: null, changeReason: '', operator: '' }
  showChangeDormitoryDialog.value = true
}

const submitChangeDormitory = async () => {
  try {
    await lockerApi.changeDormitory(changeDormitoryData.value.lockerId, {
      newDormitoryId: changeDormitoryData.value.newDormitoryId,
      changeReason: changeDormitoryData.value.changeReason,
      operator: changeDormitoryData.value.operator
    })
    showChangeDormitoryDialog.value = false
    changeDormitoryData.value = { lockerId: null, newDormitoryId: null, changeReason: '', operator: '' }
    loadLockers()
  } catch (error) {
    console.error('调整宿舍失败:', error)
  }
}

const handleNoteTypeFilter = async () => {
  if (!filterNoteType.value) {
    loadLockers()
    return
  }
  try {
    const response = await lockerApi.searchByNoteType(filterNoteType.value, filterBuildingId.value || undefined)
    lockers.value = response.data
  } catch (error) {
    console.error('筛选储物柜失败:', error)
  }
}

import { watch } from 'vue'
watch(filterNoteType, handleNoteTypeFilter)

onMounted(() => {
  loadBuildings()
  loadDormitories()
  loadLockers()
})
</script>

<style scoped>
.toolbar {
  margin-bottom: 20px;
}

.notes-container {
  border: 1px solid #ebeef5;
  border-radius: 4px;
}

.note-section {
  padding: 12px;
  border-bottom: 1px solid #ebeef5;
}

.note-section:last-child {
  border-bottom: none;
}

.note-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  font-weight: bold;
}

.note-content {
  background-color: #fafafa;
  padding: 10px;
  border-radius: 4px;
}

.note-content p {
  margin: 0;
  color: #606266;
}
</style>