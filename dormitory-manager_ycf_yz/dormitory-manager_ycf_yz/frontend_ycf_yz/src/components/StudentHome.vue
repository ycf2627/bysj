<template>
  <div class="student-layout">
    <aside class="sidebar">
      <div class="sidebar-title">学生功能</div>
      <div v-if="dormDetails_ycf_yz.building_ycf_yz" class="dorm-info">
        <p>宿舍：{{ dormDetails_ycf_yz.building_ycf_yz }}-{{ dormDetails_ycf_yz.room_ycf_yz }}</p>
        <p>已住：{{ dormDetails_ycf_yz.occupied_ycf_yz }}人</p>
      </div>
      <ul class="sidebar-menu">
        <li :class="{active: currentModule_ycf_yz==='profile'}" @click="go('profile')">👤 个人信息</li>
        <li class="divider"></li>
        <li :class="{active: currentModule_ycf_yz==='checkin'}" @click="go('checkin')">🏠 归宿登记</li>
        <li :class="{active: currentModule_ycf_yz==='cleaning'}" @click="go('cleaning')">🧹 打扫登记</li>
        <li :class="{active: currentModule_ycf_yz==='cleaningSchedule'}" @click="go('cleaningSchedule')">📅 卫生排班</li>
        <li :class="{active: currentModule_ycf_yz==='fee'}" @click="go('fee')">💰 水电费缴纳</li>
        <li :class="{active: currentModule_ycf_yz==='item'}" @click="go('item')">📦 物品管理</li>
        <li class="divider"></li>
        <li :class="{active: currentModule_ycf_yz==='repair'}" @click="go('repair')">🛠️ 报修申请</li>
        <li :class="{active: currentModule_ycf_yz==='dormdata'}" @click="go('dormdata')">📊 宿舍数据</li>
        <li :class="{active: currentModule_ycf_yz==='swap'}" @click="go('swap')">🔄 调宿申请</li>
        <li :class="{active: currentModule_ycf_yz==='quit'}" @click="go('quit')">🚪 退宿申请</li>
      </ul>
    </aside>
    <main class="main-content">
      <div class="header-bar">
        <nav class="breadcrumb">
          <span>学生主页</span>
          <span v-if="currentModule_ycf_yz"> / {{ moduleNameMap_ycf_yz[currentModule_ycf_yz] }}</span>
        </nav>
        <button class="logout-btn" @click="logout">退出登录</button>
      </div>
      <div class="content-area">
        <h2 v-if="!currentModule_ycf_yz">欢迎使用宿舍管理系统</h2>
        <StudentProfile v-if="currentModule_ycf_yz==='profile'" />
        <StudentCheckin v-else-if="currentModule_ycf_yz==='checkin'" />
        <StudentCleaning v-else-if="currentModule_ycf_yz==='cleaning'" />
        <StudentRepair v-else-if="currentModule_ycf_yz==='repair'" />
        <StudentDormData v-else-if="currentModule_ycf_yz==='dormdata'" />
        <StudentSwap v-else-if="currentModule_ycf_yz==='swap'" />
        <StudentQuit v-else-if="currentModule_ycf_yz==='quit'" />
        <StudentCleaningSchedule v-else-if="currentModule_ycf_yz==='cleaningSchedule'" />
        <StudentFee v-else-if="currentModule_ycf_yz==='fee'" />
        <StudentItem v-else-if="currentModule_ycf_yz==='item'" />
        <div v-else-if="currentModule_ycf_yz">功能模块：{{ moduleNameMap_ycf_yz[currentModule_ycf_yz] }}（待开发）</div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import StudentProfile from './StudentProfile.vue';
import StudentCheckin from './StudentCheckin.vue';
import StudentCleaning from './StudentCleaning.vue';
import StudentRepair from './StudentRepair.vue';
import StudentRepairList from './StudentRepairList.vue';
import StudentDormData from './StudentDormData.vue';
import StudentSwap from './StudentSwap.vue';
import StudentQuit from './StudentQuit.vue';
import StudentCleaningSchedule from './StudentCleaningSchedule.vue';
import StudentFee from './StudentFee.vue';
import StudentItem from './StudentItem.vue';

const router = useRouter();
const currentModule_ycf_yz = ref('profile');
const moduleNameMap_ycf_yz = {
  profile: '个人信息',
  checkin: '归宿登记',
  cleaning: '打扫登记',
  repair: '报修申请',
  dormdata: '宿舍数据',
  swap: '调宿申请',
  quit: '退宿申请',
  cleaningSchedule: '卫生排班',
  fee: '水电费缴纳',
  item: '物品管理'
};

const studentInfo_ycf_yz = ref({
  name_ycf_yz: '',
  student_id_ycf_yz: '',
  dorm_id_ycf_yz: '',
  class_ycf_yz: ''
})

const dormDetails_ycf_yz = ref({
  building_ycf_yz: '',
  room_ycf_yz: '',
  occupied_ycf_yz: 0
});

const notices_ycf_yz = ref([])
const repairs_ycf_yz = ref([])

async function fetchStudentInfo_ycf_yz() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz')
  if (!studentId_ycf_yz) return
  try {
    const res_ycf_yz = await fetch(`/api/students/studentId/${studentId_ycf_yz}`)
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      studentInfo_ycf_yz.value = data_ycf_yz.data_ycf_yz;
      if (studentInfo_ycf_yz.value.dorm_id_ycf_yz) {
        const dormRes = await fetch(`/api/dorms/${studentInfo_ycf_yz.value.dorm_id_ycf_yz}`);
        const dormData = await dormRes.json();
        if (dormData.code_ycf_yz === 200) {
          dormDetails_ycf_yz.value = dormData.data_ycf_yz;
        }
      }
    }
  } catch (e_ycf_yz) {
    console.error('获取学生信息失败:', e_ycf_yz)
  }
}

async function fetchNotices_ycf_yz() {
  try {
    const res_ycf_yz = await fetch('/api/notices_ycf_yz')
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code === 200) {
      notices_ycf_yz.value = data_ycf_yz.data
    }
  } catch (e_ycf_yz) {
    console.error('获取公告失败:', e_ycf_yz)
  }
}

async function fetchRepairs_ycf_yz() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz')
  if (!studentId_ycf_yz) return
  try {
    const res_ycf_yz = await fetch(`/api/repairs_ycf_yz/student/${studentId_ycf_yz}`)
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code === 200) {
      repairs_ycf_yz.value = data_ycf_yz.data
    }
  } catch (e_ycf_yz) {
    console.error('获取报修记录失败:', e_ycf_yz)
  }
}

onMounted(() => {
  fetchStudentInfo_ycf_yz()
  fetchNotices_ycf_yz()
  fetchRepairs_ycf_yz()
})

function go(module) {
  currentModule_ycf_yz.value = module;
}
function logout() {
  router.push('/login');
}
</script>

<style scoped>
.student-layout {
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
.dorm-info {
  background-color: #f0f9eb;
  border-radius: 8px;
  padding: 12px 18px;
  margin: -10px 18px 20px 24px; /* Adjust margin to fit well */
  font-size: 14px;
  color: #333;
  line-height: 1.6;
  border: 1px solid #e1f3d8;
  box-shadow: 0 2px 6px rgba(0,0,0,0.03);
}
.dorm-info p {
  margin: 0;
  padding: 2px 0;
}
.sidebar-menu {
  width: 100%;
  list-style: none;
  padding: 0;
  margin: 0;
}
.divider {
  height: 1.5px;
  background: linear-gradient(90deg, #e5e7eb 0%, #cfd8dc 100%);
  margin: 0 18px 0 24px;
  border-radius: 1px;
  box-shadow: 0 1px 4px 0 rgba(0,0,0,0.04);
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
  font-size: 15px;
  color: #888;
  letter-spacing: 1px;
}
.logout-btn {
  background: #e74c3c;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 8px 22px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
}
.logout-btn:hover {
  background: #c0392b;
}
.content-area {
  background: #fff;
  border-radius: 10px;
  padding: 36px 32px;
  min-height: 320px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.06);
}
</style> 