<template>
  <div class="admin-layout">
    <aside class="sidebar">
      <div class="sidebar-title">宿舍管理系统 - 管理员</div>
      <ul class="sidebar-menu">
        <li v-for="item in menu" :key="item.path" :class="{active: $route.path === item.path}" @click="go(item.path)">
          <span v-if="item.title==='楼层管理'"></span>
          <span v-else-if="item.title==='宿舍管理'"></span>
          <span v-else-if="item.title==='学生管理'">👨‍</span>
          <span v-else-if="item.title==='维修/保洁人员管理'">🧑‍</span>
          <span v-else-if="item.title==='报修处理'">🛠️</span>
          <span v-else-if="item.title==='调宿处理'"></span>
          <span v-else-if="item.title==='退宿处理'"></span>
          <span v-else-if="item.title==='归宿登记管理'"></span>
          <span v-else-if="item.title==='打扫登记管理'"></span>
          <span v-else-if="item.title==='公告管理'"></span>
          <span v-else-if="item.title==='数据统计'"></span>
          <span v-else-if="item.title==='实时宿舍情况'">⏱️</span>
          {{ item.title }}
        </li>
        <li class="divider" v-if="menu.length"></li>
      </ul>
    </aside>
    <main class="main-content">
      <div class="header-bar">
        <nav class="breadcrumb">
          <span>管理员主页</span>
          <span v-if="$route.path !== '/admin'"> / {{ menuNameMap[$route.path] }}</span>
        </nav>
        <button class="logout-btn" @click="logout">退出登录</button>
      </div>
      <div class="content-area">
        <router-view />
      </div>
    </main>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()
const menu = [
  { title: '楼层管理', path: '/admin/floor' },
  { title: '宿舍管理', path: '/admin/dorm' },
  { title: '学生管理', path: '/admin/student' },
  { title: '维修/保洁人员管理', path: '/admin/worker' },
  { title: '报修处理', path: '/admin/repair' },
  { title: '调宿处理', path: '/admin/swap' },
  { title: '退宿处理', path: '/admin/quit' },
  { title: '归宿登记管理', path: '/admin/checkin' },
  { title: '打扫登记管理', path: '/admin/cleaning' },
  { title: '公告管理', path: '/admin/notice' },
  { title: '数据统计', path: '/admin/stats' },
  { title: '实时宿舍情况', path: '/admin/live' },
]
const menuNameMap = Object.fromEntries(menu.map(i => [i.path, i.title]))
function go(path) {
  router.push(path)
}
function logout() {
  router.push('/login')
}
</script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
  background: #f6f8fa;
}
.sidebar {
  width: 210px;
  background: #fff;
  border-right: 1.5px solid #e5e7eb;
  padding: 32px 0 0 0;
  box-shadow: 2px 0 8px rgba(0,0,0,0.03);
  display: flex;
  flex-direction: column;
  align-items: center;
}
.sidebar-title {
  font-size: 20px;
  font-weight: 700;
  margin-bottom: 28px;
  color: #42b983;
  letter-spacing: 2px;
}
.sidebar-menu {
  width: 100%;
  list-style: none;
  padding: 0;
  margin: 0;
}
.sidebar-menu li {
  width: 100%;
  padding: 14px 0 14px 28px;
  font-size: 16px;
  color: #333;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 12px;
  border-radius: 8px;
  transition: background 0.18s, color 0.18s, box-shadow 0.18s;
}
.sidebar-menu li.active, .sidebar-menu li:hover {
  background: linear-gradient(90deg, #e6f7ff 60%, #f0f9ff 100%);
  color: #42b983;
  box-shadow: 0 2px 8px 0 rgba(66,185,131,0.06);
}
.divider {
  height: 1.5px;
  background: linear-gradient(90deg, #e5e7eb 0%, #cfd8dc 100%);
  margin: 0 18px 0 24px;
  border-radius: 1px;
  box-shadow: 0 1px 4px 0 rgba(0,0,0,0.04);
}
.main-content {
  flex: 1;
  padding: 38px 48px;
}
.header-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}
.breadcrumb {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}
.logout-btn {
  padding: 8px 16px;
  background: #ff4757;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: background 0.2s;
}
.logout-btn:hover {
  background: #ff3742;
}
.content-area {
  background: white;
  border-radius: 12px;
  padding: 32px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  min-height: calc(100vh - 200px);
}
</style>