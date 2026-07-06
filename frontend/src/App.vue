<template>
  <div class="app-container">
    <el-container>
      <el-header class="header">
        <h1>校园宿舍楼道置物柜管理系统</h1>
      </el-header>
      <el-container>
        <el-aside width="200px" class="aside">
          <el-menu :default-active="activeMenu" mode="vertical" @select="handleMenuSelect">
            <el-menu-item index="locker">
              <el-icon><component :is="icons.Locker"/></el-icon>
              <span>储物柜管理</span>
            </el-menu-item>
            <el-menu-item index="building">
              <el-icon><component :is="icons.Building"/></el-icon>
              <span>楼栋管理</span>
            </el-menu-item>
            <el-menu-item index="dormitory">
              <el-icon><component :is="icons.Home"/></el-icon>
              <span>宿舍管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main class="main">
          <LockerManagement v-if="activeMenu === 'locker'" />
          <BuildingManagement v-else-if="activeMenu === 'building'" />
          <DormitoryManagement v-else-if="activeMenu === 'dormitory'" />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, markRaw } from 'vue'
import { Lock, OfficeBuilding, HomeFilled } from '@element-plus/icons-vue'
import LockerManagement from './components/LockerManagement.vue'
import BuildingManagement from './components/BuildingManagement.vue'
import DormitoryManagement from './components/DormitoryManagement.vue'

const activeMenu = ref('locker')
const icons = {
  Locker: markRaw(Lock),
  Building: markRaw(OfficeBuilding),
  Home: markRaw(HomeFilled)
}

const handleMenuSelect = (key) => {
  activeMenu.value = key
}
</script>

<style scoped>
.app-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  background-color: #409EFF;
  color: white;
  text-align: center;
  line-height: 60px;
  padding: 0;
}

.header h1 {
  margin: 0;
  font-size: 20px;
}

.aside {
  background-color: #f5f7fa;
}

.main {
  padding: 20px;
}
</style>