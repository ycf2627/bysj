<template>
  <el-container class="cleaning-container">
    <el-main>
      <el-row :gutter="20">
        <!-- 打扫登记卡片 -->
        <el-col :span="12">
          <el-card class="box-card">
            <template #header>
              <div class="card-header">
                <h3>打扫登记</h3>
              </div>
            </template>
            <el-form :model="form_ycf_yz" label-width="100px">
              <el-form-item label="打扫日期">
                <el-date-picker
                  v-model="cleaning_date_ycf_yz"
                  type="date"
                  placeholder="选择日期"
                  format="YYYY/MM/DD"
                  value-format="YYYY-MM-DD"
                  :clearable="false"
                  :disabled-date="disabledDate"
                  style="width: 100%;"
                />
              </el-form-item>
              <el-form-item label="打扫照片">
                <el-upload
                  class="avatar-uploader"
                  action=""
                  :show-file-list="false"
                  :auto-upload="false"
                  :on-change="handleFileChange"
                  :before-upload="beforeImageUpload"
                  accept="image/*"
                >
                  <img v-if="imagePreview_ycf_yz" :src="imagePreview_ycf_yz" class="avatar" />
                  <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
                  <template #tip>
                    <div class="el-upload__tip">
                      只能上传图片文件，大小不超过 5MB
                    </div>
                  </template>
                </el-upload>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="submitCleaning" :loading="loading_ycf_yz">
                  提交登记
                </el-button>
              </el-form-item>
            </el-form>
          </el-card>
        </el-col>
        <!-- 历史记录卡片 -->
        <el-col :span="12">
          <el-card class="box-card">
            <template #header>
              <div class="card-header">
                <h3>历史记录</h3>
              </div>
            </template>
            <el-table :data="records_ycf_yz" style="width: 100%">
              <el-table-column prop="cleaning_date_ycf_yz" label="日期" width="100" />
              <el-table-column label="照片">
                <template #default="scope">
                  <el-image
                    v-if="scope.row.image_path_ycf_yz"
                    style="width: 50px; height: 50px"
                    :src="getImageUrl(scope.row.image_path_ycf_yz)"
                    :preview-src-list="[getImageUrl(scope.row.image_path_ycf_yz)]"
                    fit="cover"
                  />
                  <span v-else>无照片</span>
                </template>
              </el-table-column>
              <el-table-column prop="score_ycf_yz" label="评分" width="80">
                <template #default="scope">
                  <span v-if="scope.row.score_ycf_yz !== null">{{ scope.row.score_ycf_yz }}分</span>
                  <span v-else style="color: #999;">待评分</span>
                </template>
              </el-table-column>
              <el-table-column prop="comment_ycf_yz" label="备注" width="120">
                <template #default="scope">
                  <span v-if="scope.row.comment_ycf_yz">{{ scope.row.comment_ycf_yz }}</span>
                  <span v-else style="color: #999;">无</span>
                </template>
              </el-table-column>
              <el-table-column prop="created_at_ycf_yz" label="登记时间" />
            </el-table>
          </el-card>
        </el-col>
      </el-row>
    </el-main>
  </el-container>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';
import { Plus } from '@element-plus/icons-vue';

const router = useRouter();
const loading_ycf_yz = ref(false);
const cleaning_date_ycf_yz = ref('');
const imageFile_ycf_yz = ref(null);
const imagePreview_ycf_yz = ref('');
const records_ycf_yz = ref([]);
const form_ycf_yz = ref({});

// 获取今天的日期（YYYY-MM-DD格式），用于限制日期选择器
const today_ycf_yz = new Date().toISOString().split('T')[0];

// 添加图片URL处理函数
const getImageUrl = (path) => {
  if (!path) return '';
  if (path.startsWith('http')) return path;
  // 开发环境下强制拼接8080端口
  return 'http://localhost:8080' + path;
};

const disabledDate = (time) => {
  return time.getTime() > Date.now();
};

// 处理文件选择
const handleFileChange = (uploadFile) => {
  const file = uploadFile.raw;
  if (!file) return;

  if (file.size > 5 * 1024 * 1024) { // 5MB限制
    ElMessage.error('图片大小不能超过5MB!');
    imageFile_ycf_yz.value = null;
    imagePreview_ycf_yz.value = '';
    return false;
  }
  imageFile_ycf_yz.value = file;
  const reader = new FileReader();
  reader.onload = (e) => {
    imagePreview_ycf_yz.value = e.target.result;
  };
  reader.readAsDataURL(file);
  return true;
};

// 图片上传前的校验，这里主要用于控制文件类型和大小
const beforeImageUpload = (rawFile) => {
  const isJPG = rawFile.type === 'image/jpeg';
  const isPNG = rawFile.type === 'image/png';
  const isLt5M = rawFile.size / 1024 / 1024 < 5;

  if (!isJPG && !isPNG) {
    ElMessage.error('图片只能是 JPG/PNG 格式!');
    return false;
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB!');
    return false;
  }
  return true;
};

// 提交打扫登记
async function submitCleaning() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz');
  if (!studentId_ycf_yz) {
    router.push('/login');
    return;
  }

  loading_ycf_yz.value = true;
  try {
    // 获取学生信息（包含宿舍ID）
    const stuRes = await fetch(`/api/students/studentId/${studentId_ycf_yz}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz !== 200 || !stuData.data_ycf_yz) {
      ElMessage.error('获取宿舍信息失败');
      return;
    }
    
    const dorm_id_ycf_yz = stuData.data_ycf_yz.dorm_id_ycf_yz || stuData.data_ycf_yz.dormId_ycf_yz;
    if (!dorm_id_ycf_yz) {
      ElMessage.error('未分配宿舍，无法登记打扫');
      return;
    }

    // 先上传图片
    const formData = new FormData();
    formData.append('file', imageFile_ycf_yz.value);
    const uploadRes = await fetch('/api/upload_ycf_yz', {
      method: 'POST',
      body: formData
    });
    const uploadData = await uploadRes.json();
    
    if (uploadData.code_ycf_yz !== 200) {
      throw new Error(uploadData.msg_ycf_yz || '图片上传失败');
    }

    // 提交打扫记录
    const res = await fetch('/api/cleaning_records_ycf_yz', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({
        student_id_ycf_yz: stuData.data_ycf_yz.id_ycf_yz,  // 使用学生的id_ycf_yz而不是学号
        dorm_id_ycf_yz: Number(dorm_id_ycf_yz),
        cleaning_date_ycf_yz: cleaning_date_ycf_yz.value,
        image_path_ycf_yz: uploadData.data_ycf_yz
      })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      ElMessage.success('登记成功！');
      // 重置表单
      cleaning_date_ycf_yz.value = '';
      imageFile_ycf_yz.value = null;
      imagePreview_ycf_yz.value = '';
      // 刷新记录
      fetchRecords_ycf_yz();
    } else {
      ElMessage.error(data.msg_ycf_yz || '登记失败');
    }
  } catch (e) {
    console.error('登记失败:', e);
    ElMessage.error(e.message || '登记失败，请稍后重试');
  } finally {
    loading_ycf_yz.value = false;
  }
}

// 获取历史记录
async function fetchRecords_ycf_yz() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz');
  if (!studentId_ycf_yz) return;

  try {
    const res = await fetch(`/api/cleaning_records_ycf_yz/student/${studentId_ycf_yz}`);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      records_ycf_yz.value = data.data_ycf_yz.map(record => ({ 
        ...record,
        created_at_ycf_yz: formatTime(record.created_at_ycf_yz),
        cleaning_date_ycf_yz: formatDate(record.cleaning_date_ycf_yz)
      }));
    }
  } catch (e) {
    console.error('获取历史记录失败:', e);
    ElMessage.error('获取历史记录失败');
  }
}

// 格式化日期
function formatDate(date) {
  if (!date) return '';
  return new Date(date).toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  });
}

// 格式化时间
function formatTime(time) {
  if (!time) return '';
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  });
}

onMounted(() => {
  fetchRecords_ycf_yz();
});
</script>

<style scoped>
.cleaning-container {
  padding: 20px;
}

.box-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.avatar-uploader {
  text-align: center;
}

.avatar-uploader .avatar {
  width: 100px;
  height: 100px;
  border-radius: 6px;
  object-fit: cover;
}

.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  text-align: center;
  line-height: 100px;
}

.el-upload__tip {
  font-size: 12px;
  color: #606266;
  margin-top: 7px;
}
</style> 