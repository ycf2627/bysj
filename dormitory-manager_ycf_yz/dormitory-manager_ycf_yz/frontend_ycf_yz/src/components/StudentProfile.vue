<template>
  <div class="profile-container">
    <el-card class="profile-card">
      <template #header>
        <div class="profile-header">
          <h2>个人信息</h2>
          <el-progress
            :percentage="profileCompleteness"
            :status="profileCompleteness === 100 ? 'success' : 'warning'"
            :format="format"
          />
        </div>
      </template>

      <div class="profile-content">
        <div class="avatar-section">
          <el-upload
            class="avatar-uploader"
            action="/api/upload_ycf_yz?directory=avatar"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            :before-upload="beforeAvatarUpload"
            :on-error="handleAvatarError"
            :auto-upload="true"
            :disabled="!isEdit_ycf_yz"
          >
            <img v-if="userInfo.avatar_ycf_yz" :src="getImageUrl(userInfo.avatar_ycf_yz)" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
          <p class="avatar-tip">点击上传头像</p>
        </div>

        <el-form
          ref="formRef"
          :model="userInfo"
          :rules="rules"
          label-width="100px"
          class="profile-form"
        >
          <el-form-item label="姓名" prop="name_ycf_yz">
            <el-input v-model="userInfo.name_ycf_yz" :disabled="!isEdit_ycf_yz" />
          </el-form-item>

          <el-form-item label="学号" prop="student_id_ycf_yz">
            <el-input v-model="userInfo.student_id_ycf_yz" disabled />
          </el-form-item>

          <el-form-item label="宿舍号" prop="dorm_id_ycf_yz">
            <el-input :value="dormDisplay_ycf_yz" disabled />
          </el-form-item>

          <el-form-item label="手机号" prop="phone_ycf_yz">
            <el-input v-model="userInfo.phone_ycf_yz" :disabled="!isEdit_ycf_yz" />
          </el-form-item>

          <el-form-item label="邮箱" prop="email_ycf_yz">
            <el-input v-model="userInfo.email_ycf_yz" :disabled="!isEdit_ycf_yz" />
          </el-form-item>

          <el-form-item>
            <el-button v-if="!isEdit_ycf_yz" type="primary" @click="isEdit_ycf_yz = true">编辑</el-button>
            <template v-else>
              <el-button type="primary" @click="submitForm">保存</el-button>
              <el-button @click="cancelEdit">取消</el-button>
            </template>
          </el-form-item>
        </el-form>
      </div>
    </el-card>

    <el-card class="password-card">
      <template #header>
        <div class="card-header">
          <h3>修改密码</h3>
        </div>
      </template>
      <div v-if="showPasswordForm_ycf_yz">
        <el-form
          ref="passwordFormRef"
          :model="passwordForm"
          :rules="passwordRules"
          label-width="100px"
        >
          <el-form-item label="原密码" prop="oldPassword_ycf_yz">
            <el-input
              v-model="passwordForm.oldPassword_ycf_yz"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item label="新密码" prop="newPassword_ycf_yz">
            <el-input
              v-model="passwordForm.newPassword_ycf_yz"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item label="确认密码" prop="confirmPassword_ycf_yz">
            <el-input
              v-model="passwordForm.confirmPassword_ycf_yz"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="changePassword">保存</el-button>
            <el-button @click="showPasswordForm_ycf_yz = false">取消</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div v-else style="text-align:center;">
        <el-button type="primary" @click="showPasswordForm_ycf_yz = true">修改密码</el-button>
      </div>
    </el-card>

    <div v-if="missingFields.length > 0" class="completeness-tips">
      <el-alert
        title="请完善以下信息"
        type="warning"
        :closable="false"
        show-icon
      >
        <p>缺少的信息：{{ missingFields.join('、') }}</p>
      </el-alert>
    </div>
  </div>
</template>

<script>
import { ref, onMounted, computed } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'

export default {
  name: 'StudentProfile',
  components: {
    Plus
  },
  setup() {
    const userInfo = ref({
      student_id_ycf_yz: '',
      name_ycf_yz: '',
      dorm_id_ycf_yz: '',
      phone_ycf_yz: '',
      email_ycf_yz: '',
      avatar_ycf_yz: ''
    })
    const dormDisplay_ycf_yz = ref('')
    const passwordForm = ref({
      oldPassword_ycf_yz: '',
      newPassword_ycf_yz: '',
      confirmPassword_ycf_yz: ''
    })
    const formRef = ref(null)
    const passwordFormRef = ref(null)
    const missingFields = ref([])
    const isEdit_ycf_yz = ref(false)
    const showPasswordForm_ycf_yz = ref(false)
    let userInfoBackup_ycf_yz = null

    const rules = {
      name_ycf_yz: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
      phone_ycf_yz: [
        { required: true, message: '请输入手机号', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
      ],
      email_ycf_yz: [
        { required: true, message: '请输入邮箱', trigger: 'blur' },
        { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
      ]
    }

    const passwordRules = {
      oldPassword_ycf_yz: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
      newPassword_ycf_yz: [
        { required: true, message: '请输入新密码', trigger: 'blur' },
        { min: 6, message: '密码长度不能小于6位', trigger: 'blur' }
      ],
      confirmPassword_ycf_yz: [
        { required: true, message: '请确认密码', trigger: 'blur' },
        {
          validator: (rule, value, callback) => {
            if (value !== passwordForm.value.newPassword_ycf_yz) {
              callback(new Error('两次输入的密码不一致'))
            } else {
              callback()
            }
          },
          trigger: 'blur'
        }
      ]
    }

    const profileCompleteness = computed(() => {
      const requiredFields = ['name_ycf_yz', 'phone_ycf_yz', 'email_ycf_yz']
      const filledFields = requiredFields.filter(field => userInfo.value[field])
      missingFields.value = requiredFields.filter(field => !userInfo.value[field])
      return Math.round((filledFields.length / requiredFields.length) * 100)
    })

    const format = (percentage) => {
      return percentage === 100 ? '完整' : '不完整'
    }

    const beforeAvatarUpload = (file) => {
      const isJPG = file.type === 'image/jpeg' || file.type === 'image/png'
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isJPG) {
        ElMessage.error('上传头像图片只能是 JPG/PNG 格式!')
      }
      if (!isLt2M) {
        ElMessage.error('上传头像图片大小不能超过 2MB!')
      }
      return isJPG && isLt2M
    }

    const handleAvatarSuccess = async (res) => {
      if (res.code_ycf_yz === 200) {
        const avatarUrl = res.data_ycf_yz;
        // 头像上传成功后，保存到数据库
        try {
          const response = await axios.put(`/api/students/${userInfo.value.student_id_ycf_yz}/avatar_ycf_yz`, null, {
            params: { avatar_ycf_yz: avatarUrl }
          });
          if (response.data.code_ycf_yz === 200) {
            // 更新本地头像URL
            userInfo.value.avatar_ycf_yz = avatarUrl;
            ElMessage.success('头像上传成功');
          } else {
            ElMessage.error('头像保存失败');
          }
        } catch (error) {
          console.error('保存头像失败:', error);
          ElMessage.error('头像保存失败');
        }
      } else {
        ElMessage.error('头像上传失败');
      }
    }

    const handleAvatarError = () => {
      ElMessage.error('头像上传失败')
    }

    const submitForm = async () => {
      if (!formRef.value) return
      await formRef.value.validate(async (valid) => {
        if (valid) {
          try {
            const res = await axios.put(`/api/students/${userInfo.value.id_ycf_yz}`, userInfo.value)
            if (res.data.code_ycf_yz === 200) {
              ElMessage.success('保存成功')
              isEdit_ycf_yz.value = false
            } else {
              ElMessage.error(res.data.msg_ycf_yz || '保存失败')
            }
          } catch (error) {
            ElMessage.error('保存失败，请稍后重试')
          }
        }
      })
    }

    const cancelEdit = () => {
      if (userInfoBackup_ycf_yz) {
        userInfo.value = { ...userInfoBackup_ycf_yz }
      }
      isEdit_ycf_yz.value = false
    }

    const changePassword = async () => {
      if (!passwordFormRef.value) return
      await passwordFormRef.value.validate(async (valid) => {
        if (valid) {
          try {
            const id = userInfo.value.id_ycf_yz || userInfo.value.student_id_ycf_yz;
            const res = await axios.put(`/api/students/${id}/password`, null, {
              params: {
                oldPassword_ycf_yz: passwordForm.value.oldPassword_ycf_yz,
                newPassword_ycf_yz: passwordForm.value.newPassword_ycf_yz
              }
            })
            if (res.data.code_ycf_yz === 200) {
              ElMessage.success('密码修改成功')
              passwordForm.value = {
                oldPassword_ycf_yz: '',
                newPassword_ycf_yz: '',
                confirmPassword_ycf_yz: ''
              }
              showPasswordForm_ycf_yz.value = false
            } else {
              ElMessage.error(res.data.msg_ycf_yz || '密码修改失败')
            }
          } catch (error) {
            ElMessage.error('密码修改失败，请稍后重试')
          }
        }
      })
    }

    const fetchUserInfo = async () => {
      try {
        const studentId = localStorage.getItem('student_id_ycf_yz')
        if (!studentId) {
          ElMessage.error('未登录')
          return
        }
        const res = await axios.get(`/api/students/studentId/${studentId}`)
        if (res.data.code_ycf_yz === 200) {
          const userData = res.data.data_ycf_yz
          userInfo.value = {
            id_ycf_yz: userData.id_ycf_yz || '',
            student_id_ycf_yz: userData.student_id_ycf_yz || '',
            name_ycf_yz: userData.name_ycf_yz || '',
            class_ycf_yz: userData.class_ycf_yz || '',
            dorm_id_ycf_yz: userData.dorm_id_ycf_yz || '',
            phone_ycf_yz: userData.phone_ycf_yz || '',
            email_ycf_yz: userData.email_ycf_yz || '',
            avatar_ycf_yz: userData.avatar_ycf_yz || ''
          }
          userInfoBackup_ycf_yz = { ...userInfo.value }
          // 查询宿舍号显示
          if (userInfo.value.dorm_id_ycf_yz) {
            const dormRes = await axios.get(`/api/dorms/${userInfo.value.dorm_id_ycf_yz}`)
            if (dormRes.data.code_ycf_yz === 200 && dormRes.data.data_ycf_yz) {
              const dorm = dormRes.data.data_ycf_yz
              dormDisplay_ycf_yz.value = `${dorm.building_ycf_yz || ''}-${dorm.room_ycf_yz || ''}`
            } else {
              dormDisplay_ycf_yz.value = userInfo.value.dorm_id_ycf_yz + ''
            }
          } else {
            dormDisplay_ycf_yz.value = ''
          }
        } else {
          ElMessage.error('获取用户信息失败')
        }
      } catch (error) {
        console.error('获取用户信息失败:', error)
        ElMessage.error('获取用户信息失败')
      }
    }

    const getImageUrl = (path) => {
      if (!path) return '';
      if (path.startsWith('http')) return path;
      // 开发环境下强制拼接8080端口
      return 'http://localhost:8080' + path;
    }

    onMounted(() => {
      fetchUserInfo()
    })

    return {
      userInfo,
      dormDisplay_ycf_yz,
      passwordForm,
      formRef,
      passwordFormRef,
      rules,
      passwordRules,
      profileCompleteness,
      format,
      missingFields,
      beforeAvatarUpload,
      handleAvatarSuccess,
      handleAvatarError,
      submitForm,
      changePassword,
      getImageUrl,
      isEdit_ycf_yz,
      cancelEdit,
      showPasswordForm_ycf_yz
    }
  }
}
</script>

<style scoped>
.profile-container {
  max-width: 800px;
  margin: 20px auto;
  padding: 0 20px;
}

.profile-card,
.password-card {
  margin-bottom: 20px;
}

.profile-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.profile-header h2 {
  margin: 0;
}

.profile-content {
  display: flex;
  gap: 40px;
}

.avatar-section {
  text-align: center;
}

.avatar-uploader {
  width: 120px;
  height: 120px;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: border-color 0.3s;
}

.avatar-uploader:hover {
  border-color: #409eff;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 120px;
  height: 120px;
  line-height: 120px;
  text-align: center;
}

.avatar {
  width: 120px;
  height: 120px;
  display: block;
  object-fit: cover;
}

.avatar-tip {
  margin-top: 8px;
  color: #909399;
  font-size: 12px;
}

.profile-form {
  flex: 1;
}

.completeness-tips {
  margin-top: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header h3 {
  margin: 0;
}

::v-deep(.el-input__wrapper) {
  box-shadow: none !important;
  border: none !important;
  background: transparent !important;
}
::v-deep(.el-input__inner) {
  border-radius: 8px !important;
  border: 1.5px solid #dbeafe !important;
  background: #f9fafb !important;
  font-size: 15px;
  box-shadow: none !important;
  transition: border 0.2s, box-shadow 0.2s;
}
::v-deep(.el-input__inner:focus) {
  border: 1.5px solid #4f8cff !important;
  background: #fff !important;
  box-shadow: 0 2px 8px 0 rgba(79,140,255,0.10) !important;
  outline: none !important;
}
</style> 