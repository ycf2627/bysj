<template>
  <div class="worker-home-bg single-col">
    <div class="worker-info-card">
      <div style="display:flex;justify-content:space-between;align-items:center;">
        <div>
          <h3 style="margin-bottom:8px;">维修工</h3>
          <p>姓名：{{ worker?.name_ycf_yz }}</p>
          <p>电话：{{ worker?.phone_ycf_yz }}</p>
        </div>
        <el-button type="danger" @click="logout" size="small">退出登录</el-button>
      </div>
    </div>
    <div class="order-section">
      <h4>待接订单</h4>
      <el-table :data="assignedList" class="repair-table" v-if="assignedList.length" align="center">
        <el-table-column prop="id_ycf_yz" label="报修单ID" width="100" align="center" />
        <el-table-column prop="student_name_ycf_yz" label="报修人" width="100" align="center" />
        <el-table-column prop="dorm_room_ycf_yz" label="宿舍号" width="100" align="center" />
        <el-table-column prop="description_ycf_yz" label="描述" width="120" align="center" />
        <el-table-column prop="priority_ycf_yz" label="优先级" width="80" align="center" />
        <el-table-column prop="repair_type_ycf_yz" label="类型" width="80" align="center" />
        <el-table-column prop="created_at_ycf_yz" label="创建时间" width="170" align="center">
          <template #default="scope">
            {{ formatTime(scope.row.created_at_ycf_yz) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" align="center">
          <template #default="scope">
            <el-button type="success" size="small" @click="confirmAccept(scope.row)">接单</el-button>
            <el-button type="danger" size="small" @click="confirmReject(scope.row)">拒绝</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div v-else class="empty-tip">暂无待接订单</div>
    </div>
    <div class="order-section">
      <h4>待处理订单</h4>
      <el-table :data="processingList" class="repair-table" v-if="processingList.length" align="center">
        <el-table-column prop="id_ycf_yz" label="报修单ID" width="100" align="center" />
        <el-table-column prop="student_name_ycf_yz" label="报修人" width="100" align="center" />
        <el-table-column prop="dorm_room_ycf_yz" label="宿舍号" width="100" align="center" />
        <el-table-column prop="description_ycf_yz" label="描述" width="120" align="center" />
        <el-table-column prop="priority_ycf_yz" label="优先级" width="80" align="center" />
        <el-table-column prop="repair_type_ycf_yz" label="类型" width="80" align="center" />
        <el-table-column prop="created_at_ycf_yz" label="创建时间" width="170" align="center">
          <template #default="scope">
            {{ formatTime(scope.row.created_at_ycf_yz) }}
          </template>
        </el-table-column>
        <el-table-column label="报修图片" width="140" align="center">
          <template #default="scope">
            <img v-if="scope.row.image_path_ycf_yz" :src="getImageUrl(scope.row.image_path_ycf_yz)" style="width:120px;height:80px;object-fit:cover;cursor:pointer;" @click="previewImg(getImageUrl(scope.row.image_path_ycf_yz))" />
            <span v-else>无</span>
          </template>
        </el-table-column>
        <el-table-column label="完成图片" width="140" align="center">
          <template #default="scope">
            <img v-if="scope.row.finish_image_ycf_yz" :src="getImageUrl(scope.row.finish_image_ycf_yz)" style="width:120px;height:80px;object-fit:cover;cursor:pointer;" @click="previewImg(getImageUrl(scope.row.finish_image_ycf_yz))" />
            <span v-else>无</span>
          </template>
        </el-table-column>
        <el-table-column prop="finish_comment_ycf_yz" label="备注" min-width="120" align="center" />
        <el-table-column label="状态" width="100" align="center">
          <template #default="scope">
            <span style="color:#42b983;">处理中</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button type="primary" size="small" @click="openFinishDialog(scope.row)">完成</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div v-else class="empty-tip">暂无待处理订单</div>
    </div>
    <div class="order-section">
      <h4>订单记录</h4>
      <el-table :data="pagedRecords" class="repair-table" v-if="recordList.length" align="center">
        <el-table-column prop="id_ycf_yz" label="报修单ID" width="100" align="center" />
        <el-table-column prop="student_name_ycf_yz" label="报修人" width="100" align="center" />
        <el-table-column prop="dorm_room_ycf_yz" label="宿舍号" width="100" align="center" />
        <el-table-column prop="description_ycf_yz" label="描述" width="120" align="center" />
        <el-table-column prop="priority_ycf_yz" label="优先级" width="80" align="center" />
        <el-table-column prop="repair_type_ycf_yz" label="类型" width="80" align="center" />
        <el-table-column prop="created_at_ycf_yz" label="创建时间" width="170" align="center">
          <template #default="scope">
            {{ formatTime(scope.row.created_at_ycf_yz) }}
          </template>
        </el-table-column>
        <el-table-column label="报修图片" width="140" align="center">
          <template #default="scope">
            <img v-if="scope.row.image_path_ycf_yz" :src="getImageUrl(scope.row.image_path_ycf_yz)" style="width:120px;height:80px;object-fit:cover;cursor:pointer;" @click="previewImg(getImageUrl(scope.row.image_path_ycf_yz))" />
            <span v-else>无</span>
          </template>
        </el-table-column>
        <el-table-column label="完成图片" width="140" align="center">
          <template #default="scope">
            <img v-if="scope.row.finish_image_ycf_yz" :src="getImageUrl(scope.row.finish_image_ycf_yz)" style="width:120px;height:80px;object-fit:cover;cursor:pointer;" @click="previewImg(getImageUrl(scope.row.finish_image_ycf_yz))" />
            <span v-else>无</span>
          </template>
        </el-table-column>
        <el-table-column prop="finish_comment_ycf_yz" label="备注" min-width="120" align="center" />
        <el-table-column label="状态" width="100" align="center">
          <template #default="scope">
            <span :style="{color: statusColor(scope.row.status_ycf_yz)}">{{ statusText(scope.row.status_ycf_yz) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button type="primary" size="small" @click="openFinishDialog(scope.row)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-if="recordList.length > pageSize"
        :current-page="currentPage"
        :page-size="pageSize"
        :total="recordList.length"
        @current-change="val => currentPage = val"
        layout="prev, pager, next"
        style="margin-top:12px; text-align:right;"/>
      <div v-else class="empty-tip">暂无订单记录</div>
    </div>
    <el-dialog v-model="finishDialogVisible" title="确认完成">
      <el-form :model="finishForm">
        <el-form-item label="备注">
          <el-input v-model="finishForm.finish_comment_ycf_yz" type="textarea" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="完成图片">
          <el-upload
            class="upload-demo"
            :action="uploadUrl"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :before-upload="beforeUpload"
            :data="{ directory: 'repair_finish' }"
          >
            <el-button size="small" type="primary">上传图片</el-button>
            <span v-if="finishForm.finish_image_ycf_yz" style="margin-left:10px;color:#42b983;">已上传</span>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="finishDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmFinish">确认完成</el-button>
      </template>
    </el-dialog>
    <el-dialog v-model="imgPreviewVisible" title="图片预览" width="420px" :show-close="true" @close="imgPreviewUrl=''">
      <img :src="imgPreviewUrl" style="width:100%;border-radius:8px;" />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import dayjs from 'dayjs'
import { useRouter } from 'vue-router'

let worker = ref(null)
const router = useRouter()
const uploadUrl = '/api/files/upload'
try {
  if (localStorage.getItem('worker_ycf_yz')) {
    worker.value = JSON.parse(localStorage.getItem('worker_ycf_yz'))
  } else if (localStorage.getItem('worker_info')) {
    worker.value = JSON.parse(localStorage.getItem('worker_info'))
  }
} catch (e) {
  worker.value = null
}
const repairList = ref([])
const assignedList = ref([])
const processingList = ref([])
const recordList = ref([])
const finishDialogVisible = ref(false)
const finishForm = ref({ id_ycf_yz: null, finish_comment_ycf_yz: '', finish_image_ycf_yz: '' })
const imgPreviewVisible = ref(false)
const imgPreviewUrl = ref('')
const orderRecords = ref([])
const pageSize = 8
const currentPage = ref(1)
const pagedRecords = computed(() => {
  const start = (currentPage.value - 1) * pageSize
  return orderRecords.value.slice(start, start + pageSize)
})

const fetchRepairs = async () => {
  if (!worker.value || !worker.value.id_ycf_yz) {
    ElMessage.error('未获取到维修工信息，请重新登录！')
    repairList.value = []
    assignedList.value = []
    processingList.value = []
    recordList.value = []
    orderRecords.value = []
    return
  }
  const { data } = await axios.get('/api/repairs_ycf_yz')
  const all = (data.data_ycf_yz || []).filter(r => r.worker_id_ycf_yz === worker.value.id_ycf_yz)
  repairList.value = all
  assignedList.value = all.filter(r => r.status_ycf_yz === 'assigned')
  processingList.value = all.filter(r => r.status_ycf_yz === 'processing')
  recordList.value = all.filter(r => r.status_ycf_yz === 'finished' || r.status_ycf_yz === 'rejected')
  orderRecords.value = recordList.value
}

const statusText = (status) => {
  if (status === 'assigned') return '待接单'
  if (status === 'processing') return '处理中'
  if (status === 'finished') return '已完成'
  if (status === 'rejected') return '已拒绝'
  return status
}
const statusColor = (status) => {
  if (status === 'assigned') return '#f6c23e'
  if (status === 'processing') return '#42b983'
  if (status === 'finished') return '#888'
  if (status === 'rejected') return '#e74c3c'
  return '#333'
}
const formatTime = (t) => t ? dayjs(t).format('YYYY年MM月DD日 HH:mm:ss') : ''

const confirmAccept = (row) => {
  ElMessageBox.confirm('确定要接单吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    .then(() => acceptOrder(row))
}
const confirmReject = (row) => {
  ElMessageBox.confirm('确定要拒绝该报修单吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    .then(() => rejectOrder(row))
}
const acceptOrder = async (row) => {
  await axios.put(`/api/repairs_ycf_yz/${row.id_ycf_yz}`, { status_ycf_yz: 'processing' })
  ElMessage.success('接单成功，已进入处理中！')
  fetchRepairs()
}
const rejectOrder = async (row) => {
  await axios.put(`/api/repairs_ycf_yz/${row.id_ycf_yz}`, { status_ycf_yz: 'rejected' })
  ElMessage.success('已拒绝该报修单！')
  fetchRepairs()
}
const openFinishDialog = (row) => {
  finishForm.value = { id_ycf_yz: row.id_ycf_yz, finish_comment_ycf_yz: '', finish_image_ycf_yz: '' }
  finishDialogVisible.value = true
}
const handleUploadSuccess = (res) => {
  if (res.code_ycf_yz === 200 && res.data_ycf_yz) {
    finishForm.value.finish_image_ycf_yz = res.data_ycf_yz
    ElMessage.success('图片上传成功')
  } else if (res.code === 200 && res.data) {
    finishForm.value.finish_image_ycf_yz = res.data
    ElMessage.success('图片上传成功')
  } else {
    ElMessage.error('图片上传失败')
  }
}
const beforeUpload = (file) => {
  const isJpgOrPng = file.type === 'image/jpeg' || file.type === 'image/png'
  if (!isJpgOrPng) {
    ElMessage.error('只能上传JPG/PNG图片!')
    return false
  }
  return true
}
const confirmFinish = async () => {
  if (!finishForm.value.finish_image_ycf_yz) {
    ElMessage.error('请上传完成图片')
    return
  }
  await axios.put(`/api/repairs_ycf_yz/${finishForm.value.id_ycf_yz}`, {
    status_ycf_yz: 'finished',
    finish_comment_ycf_yz: finishForm.value.finish_comment_ycf_yz,
    finish_image_ycf_yz: finishForm.value.finish_image_ycf_yz
  })
  ElMessage.success('订单已完成！')
  finishDialogVisible.value = false
  fetchRepairs()
}
const logout = () => {
  localStorage.removeItem('worker_token_ycf_yz')
  localStorage.removeItem('worker_ycf_yz')
  router.push('/login')
}
const getImageUrl = (path) => {
  if (!path) return ''
  let normalizedPath = path.startsWith('/') ? path : '/' + path
  if (normalizedPath.startsWith('http://') || normalizedPath.startsWith('https://')) {
    return normalizedPath
  }
  return 'http://localhost:8080' + normalizedPath
}
const previewImg = (url) => {
  imgPreviewUrl.value = url
  imgPreviewVisible.value = true
}

onMounted(fetchRepairs)
</script>

<style scoped>
.worker-home-bg {
  min-height: 100vh;
  background: #f6f8fb;
  padding: 32px 0;
  display: flex;
  flex-direction: column;
  align-items: center;
}
.single-col .worker-info-card {
  margin: 0 auto 18px auto;
  position: static;
  left: unset;
  top: unset;
  max-width: none;
  min-width: 420px;
  width: 60vw;
  padding: 32px 48px 16px 48px;
}
.order-section {
  margin: 0 auto 32px auto;
  width: 100vw;
  max-width: none;
  padding: 0 32px;
}
.repair-table {
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  font-size: 16px;
  margin-bottom: 12px;
  width: 100%;
}
.empty-tip {
  color: #aaa;
  text-align: center;
  margin: 18px 0 0 0;
}
.repair-img {
  width: 120px;
  height: 120px;
  object-fit: cover;
  border-radius: 8px;
  cursor: pointer;
}
</style> 