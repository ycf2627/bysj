<template>
  <div class="login-bg">
    <el-card class="login-card">
      <h2 class="login-title">宿舍管理系统登录</h2>
      <el-tabs v-model="loginType" stretch @tab-click="onTabChange">
        <el-tab-pane label="学生登录" name="student">
          <el-form :model="studentForm" @submit.native.prevent="studentLogin">
            <el-form-item label="学号">
              <el-input v-model="studentForm.student_id_ycf_yz" autocomplete="off" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="studentForm.password_ycf_yz" type="password" autocomplete="off" />
            </el-form-item>
            <el-form-item>
              <el-checkbox v-model="rememberStudent">记住密码</el-checkbox>
            </el-form-item>
            <el-button type="primary" @click="studentLogin" class="login-btn">登录</el-button>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="维修工登录" name="worker">
          <el-form :model="workerForm" @submit.native.prevent="workerLogin">
            <el-form-item label="电话">
              <el-input v-model="workerForm.phone_ycf_yz" autocomplete="off" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="workerForm.password_ycf_yz" type="password" autocomplete="off" />
            </el-form-item>
            <el-form-item>
              <el-checkbox v-model="rememberWorker">记住密码</el-checkbox>
            </el-form-item>
            <el-button type="primary" @click="workerLogin" class="login-btn">登录</el-button>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="管理员登录" name="admin">
          <el-form :model="adminForm" @submit.native.prevent="adminLogin">
            <el-form-item label="账号">
              <el-input v-model="adminForm.username_ycf_yz" autocomplete="off" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="adminForm.password_ycf_yz" type="password" autocomplete="off" />
            </el-form-item>
            <el-form-item>
              <el-checkbox v-model="rememberAdmin">记住密码</el-checkbox>
            </el-form-item>
            <el-button type="primary" @click="adminLogin" class="login-btn">登录</el-button>
          </el-form>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const loginType = ref('student')
const studentForm = ref({ student_id_ycf_yz: '', password_ycf_yz: '' })
const workerForm = ref({ phone_ycf_yz: '', password_ycf_yz: '' })
const adminForm = ref({ username_ycf_yz: '', password_ycf_yz: '' })
const rememberStudent = ref(false)
const rememberWorker = ref(false)
const rememberAdmin = ref(false)
const router = useRouter()

const studentLogin = async () => {
  try {
    if (rememberStudent.value) {
      localStorage.setItem('student_id_ycf_yz', studentForm.value.student_id_ycf_yz)
      localStorage.setItem('student_password_ycf_yz', studentForm.value.password_ycf_yz)
    } else {
      localStorage.removeItem('student_id_ycf_yz')
      localStorage.removeItem('student_password_ycf_yz')
    }
    
    const { data } = await axios.post('/api/auth/student/login', studentForm.value)
    const code = data.code_ycf_yz || data.code
    const token = data.token_ycf_yz || data.data?.token_ycf_yz
    const student = data.student_ycf_yz || data.data?.student_ycf_yz
    
    if (code === 200 && token) {
      localStorage.setItem('token_ycf_yz', token)
      localStorage.setItem('student_ycf_yz', JSON.stringify(student))
      localStorage.setItem('student_id_ycf_yz', studentForm.value.student_id_ycf_yz)
      router.push('/student')
    } else {
      ElMessage.error(data.msg_ycf_yz || '登录失败')
    }
  } catch (error) {
    console.error('登录错误:', error)
    ElMessage.error(error.response?.data?.msg_ycf_yz || '登录失败，请检查网络连接')
  }
}
const workerLogin = async () => {
  try {
    if (rememberWorker.value) {
      localStorage.setItem('worker_phone_ycf_yz', workerForm.value.phone_ycf_yz)
      localStorage.setItem('worker_password_ycf_yz', workerForm.value.password_ycf_yz)
    } else {
      localStorage.removeItem('worker_phone_ycf_yz')
      localStorage.removeItem('worker_password_ycf_yz')
    }
    
    const { data } = await axios.post('/api/maintenance_workers_ycf_yz/login_ycf_yz', workerForm.value)
    const code = data.code_ycf_yz || data.code
    const token = data.token_ycf_yz || data.data?.token_ycf_yz || data.data_ycf_yz?.token_ycf_yz
    const worker = data.worker_ycf_yz || data.data?.worker_ycf_yz || data.data_ycf_yz?.worker_ycf_yz
    
    if (code === 200 && token) {
      localStorage.setItem('worker_token_ycf_yz', token)
      localStorage.setItem('worker_ycf_yz', JSON.stringify(worker))
      router.push('/worker/home')
    } else {
      ElMessage.error(data.msg_ycf_yz || '登录失败')
    }
  } catch (error) {
    console.error('登录错误:', error)
    ElMessage.error(error.response?.data?.msg_ycf_yz || '登录失败，请检查网络连接')
  }
}
const adminLogin = async () => {
  try {
    if (rememberAdmin.value) {
      localStorage.setItem('admin_username_ycf_yz', adminForm.value.username_ycf_yz)
      localStorage.setItem('admin_password_ycf_yz', adminForm.value.password_ycf_yz)
    } else {
      localStorage.removeItem('admin_username_ycf_yz')
      localStorage.removeItem('admin_password_ycf_yz')
    }
    
    const { data } = await axios.post('/api/auth/admin/login', adminForm.value)
    const code = data.code_ycf_yz || data.code
    const token = data.token || data.data?.token
    const admin = data.userInfo || data.data?.userInfo
    
    if (code === 200 && token) {
      localStorage.setItem('admin_token_ycf_yz', token)
      localStorage.setItem('admin_ycf_yz', JSON.stringify(admin))
      router.push('/admin')
    } else {
      ElMessage.error(data.msg_ycf_yz || '登录失败')
    }
  } catch (error) {
    console.error('登录错误:', error)
    ElMessage.error(error.response?.data?.msg_ycf_yz || '登录失败，请检查网络连接')
  }
}

const onTabChange = () => {
  if (loginType.value === 'student') {
    studentForm.value.student_id_ycf_yz = localStorage.getItem('student_id_ycf_yz') || ''
    studentForm.value.password_ycf_yz = localStorage.getItem('student_password_ycf_yz') || ''
    rememberStudent.value = !!studentForm.value.password_ycf_yz
  } else if (loginType.value === 'worker') {
    workerForm.value.phone_ycf_yz = localStorage.getItem('worker_phone_ycf_yz') || ''
    workerForm.value.password_ycf_yz = localStorage.getItem('worker_password_ycf_yz') || ''
    rememberWorker.value = !!workerForm.value.password_ycf_yz
  } else if (loginType.value === 'admin') {
    adminForm.value.username_ycf_yz = localStorage.getItem('admin_username_ycf_yz') || ''
    adminForm.value.password_ycf_yz = localStorage.getItem('admin_password_ycf_yz') || ''
    rememberAdmin.value = !!adminForm.value.password_ycf_yz
  }
}

onMounted(() => {
  onTabChange()
})

// 新增watch，监听loginType变化，自动填充
watch(loginType, () => {
  onTabChange()
})
</script>

<style scoped>
.login-bg {
  min-height: 100vh;
  background: #eaf1fb;
  display: flex;
  align-items: center;
  justify-content: center;
}
.login-card {
  width: 400px;
  padding: 32px 32px 24px 32px;
  box-shadow: 0 2px 16px #0001;
  border: none;
  border-radius: 16px;
  background: #fff;
}
.login-title {
  text-align: center;
  font-weight: bold;
  margin-bottom: 24px;
  letter-spacing: 2px;
}
.el-form-item {
  margin-bottom: 18px;
}
.login-btn {
  width: 100%;
  margin-top: 8px;
}
/* 去除el-card默认边框 */
::v-deep(.el-card__body) {
  padding: 0;
}
::v-deep(.el-card) {
  border: none !important;
  box-shadow: 0 2px 16px #0001 !important;
  border-radius: 16px !important;
}
</style>
