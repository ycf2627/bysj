<template>
  <div class="repair-mgr-card">
    <h3>报修处理</h3>
    <!-- 筛选与操作栏 -->
    <div class="filter-bar">
      <label>类型：</label>
      <select v-model="filterType_ycf_yz">
        <option value="">全部</option>
        <option v-for="type in repairTypes_ycf_yz" :key="type">{{ type }}</option>
      </select>
      <label style="margin-left:12px;">状态：</label>
      <select v-model="filterStatus_ycf_yz">
        <option value="">全部</option>
        <option value="pending">待处理</option>
        <option value="processing">处理中</option>
        <option value="finished">已完成</option>
      </select>
      <label style="margin-left:12px;">排序：</label>
      <select v-model="sortKey_ycf_yz">
        <option value="created_at_ycf_yz">创建时间</option>
        <option value="priority_ycf_yz">优先级</option>
      </select>
      <select v-model="sortOrder_ycf_yz" style="width:80px;">
        <option value="desc">降序</option>
        <option value="asc">升序</option>
      </select>
    </div>
    <table class="repair-table">
      <thead>
        <tr>
          <th>宿舍</th>
          <th>学生姓名</th>
          <th>学号</th>
          <th>描述</th>
          <th>图片</th>
          <th>类型</th>
          <th>优先级</th>
          <th>状态</th>
          <th>维修工</th>
          <th>创建时间</th>
          <th>更新时间</th>
          <th>完成图片</th>
          <th>备注</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in pagedRepairs_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ dormMap_ycf_yz[studentMap_ycf_yz[item.student_id_ycf_yz]?.dorm_id_ycf_yz] || '-' }}</td>
          <td>{{ studentMap_ycf_yz[item.student_id_ycf_yz]?.name_ycf_yz || '-' }}</td>
          <td>{{ studentMap_ycf_yz[item.student_id_ycf_yz]?.student_id_ycf_yz || '-' }}</td>
          <td>{{ item.description_ycf_yz }}</td>
          <td>
            <img v-if="item.image_path_ycf_yz" :src="getImageUrl_ycf_yz(item.image_path_ycf_yz)" style="width:60px;height:40px;object-fit:cover;cursor:pointer;" @click="previewImg(item.image_path_ycf_yz)" />
          </td>
          <td>{{ item.repair_type_ycf_yz }}</td>
          <td>{{ item.priority_ycf_yz }}</td>
          <td>
            <span :class="'status-tag-'+item.status_ycf_yz">{{ statusText(item.status_ycf_yz) }}</span>
          </td>
          <td>
            <span v-if="item.worker_id_ycf_yz">
              {{ workerList.find(w => String(w.id_ycf_yz) === String(item.worker_id_ycf_yz))?.name_ycf_yz || '-' }}
            </span>
            <span v-else>-</span>
          </td>
          <td>{{ dayjs(item.created_at_ycf_yz).format('YYYY-MM-DD HH:mm:ss') }}</td>
          <td>{{ dayjs(item.updated_at_ycf_yz).format('YYYY-MM-DD HH:mm:ss') }}</td>
          <td>
            <img v-if="item.finish_image_ycf_yz" :src="getImageUrl_ycf_yz(item.finish_image_ycf_yz)" style="width:120px;height:80px;object-fit:cover;cursor:pointer;" @click="previewImg(item.finish_image_ycf_yz)" />
          </td>
          <td>{{ item.finish_comment_ycf_yz || '-' }}</td>
          <td>
            <template v-if="item.status_ycf_yz === 'assigned' || item.status_ycf_yz === 'processing' || item.status_ycf_yz === 'finished'">
              <button class="edit-btn" @click="openAssignDialog(item.id_ycf_yz)">编辑</button>
            </template>
            <template v-else>
              <button class="edit-btn" @click="openAssignDialog(item.id_ycf_yz)">分配</button>
            </template>
            <button class="del-btn" @click="del(item)">删除</button>
          </td>
        </tr>
        <tr v-if="pagedRepairs_ycf_yz.length === 0">
          <td colspan="13" style="text-align:center;color:#888;font-size:16px;">暂无数据</td>
        </tr>
      </tbody>
    </table>
    <!-- 分页控件 -->
    <el-pagination
      v-if="filteredRepairs_ycf_yz.length > pageSize_ycf_yz"
      :current-page="currentPage_ycf_yz"
      :page-size="pageSize_ycf_yz"
      :total="filteredRepairs_ycf_yz.length"
      @current-change="val => currentPage_ycf_yz = val"
      layout="prev, pager, next"
      style="margin-top:12px; text-align:right;"
    />
    <!-- 分配弹窗 -->
    <el-dialog v-model="assignDialogVisible" title="分配维修工">
      <el-form :model="assignForm">
        <el-form-item label="维修工">
          <el-select v-model="assignForm.worker_id_ycf_yz" placeholder="请选择维修工">
            <el-option v-for="w in workerList" :key="w.id_ycf_yz" :label="w.name_ycf_yz" :value="w.id_ycf_yz" />
          </el-select>
        </el-form-item>
        <el-form-item label="优先级">
          <el-select v-model="assignForm.priority_ycf_yz" placeholder="请选择优先级">
            <el-option label="普通" value="普通" />
            <el-option label="加急" value="加急" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="assignDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="assignRepair">分配</el-button>
      </template>
    </el-dialog>
    <!-- 删除确认 -->
    <div v-if="delItem" class="modal-bg">
      <div class="modal-card">
        <h4>确认删除？</h4>
        <p>宿舍：{{ dormMap_ycf_yz[studentMap_ycf_yz[delItem.student_id_ycf_yz]?.dorm_id_ycf_yz] || '-' }}，学生：{{ studentMap_ycf_yz[delItem.student_id_ycf_yz]?.name_ycf_yz || '-' }}，描述：{{ delItem.description_ycf_yz }}</p>
        <div class="btn-row">
          <button @click="doDel">确认</button>
          <button @click="delItem=null">取消</button>
        </div>
      </div>
    </div>
    <div v-if="msg" class="msg">{{ msg }}</div>
    <!-- 图片预览弹窗 -->
    <div v-if="showImgPreview" class="img-preview-modal" @click="closeImgPreview">
      <img :src="getImageUrl_ycf_yz(previewImgUrl)" class="img-preview-content" />
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed, watch } from 'vue'
import dayjs from 'dayjs';
import axios from 'axios'
import { ElMessage } from 'element-plus'

const repairs_ycf_yz = ref([])
const students_ycf_yz = ref([])
const dorms_ycf_yz = ref([])
const dormMap_ycf_yz = ref({})
const studentMap_ycf_yz = ref({})
const repairTypes_ycf_yz = ref([])
const filterType_ycf_yz = ref('')
const filterStatus_ycf_yz = ref('')
const sortKey_ycf_yz = ref('created_at_ycf_yz')
const sortOrder_ycf_yz = ref('desc')
const pageSize_ycf_yz = 8
const currentPage_ycf_yz = ref(1)
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const form = reactive({
  id_ycf_yz: null,
  status_ycf_yz: 'pending',
  worker_id_ycf_yz: '',
  estimated_completion_ycf_yz: '',
  student_id_ycf_yz: null,
  description_ycf_yz: '',
  image_path_ycf_yz: '',
  repair_type_ycf_yz: '',
  priority_ycf_yz: null,
  remark_ycf_yz: ''
})
const statusMap_ycf_yz = {
  pending: '待处理',
  processing: '处理中',
  finished: '已完成'
}
const previewImgUrl = ref('');
const showImgPreview = ref(false);
const workerList = ref([])
const assignDialogVisible = ref(false)
const assignForm = ref({ worker_id_ycf_yz: '', priority_ycf_yz: '', id_ycf_yz: null })

const filteredRepairs_ycf_yz = computed(() => {
  let arr = repairs_ycf_yz.value
  if (filterType_ycf_yz.value) arr = arr.filter(r => r.repair_type_ycf_yz === filterType_ycf_yz.value)
  if (filterStatus_ycf_yz.value) arr = arr.filter(r => r.status_ycf_yz === filterStatus_ycf_yz.value)
  arr = arr.slice().sort((a, b) => {
    if (sortKey_ycf_yz.value === 'priority_ycf_yz') {
      return (sortOrder_ycf_yz.value === 'asc' ? 1 : -1) * ((a.priority_ycf_yz || 0) - (b.priority_ycf_yz || 0))
    } else {
      return (sortOrder_ycf_yz.value === 'asc' ? 1 : -1) * (new Date(a.created_at_ycf_yz).getTime() - new Date(b.created_at_ycf_yz).getTime())
    }
  })
  return arr
})

// 筛选、排序变化时自动跳转到第一页
watch([filterType_ycf_yz, filterStatus_ycf_yz, sortKey_ycf_yz, sortOrder_ycf_yz], () => {
  currentPage_ycf_yz.value = 1
})

const pagedRepairs_ycf_yz = computed(() => {
  const start = (currentPage_ycf_yz.value - 1) * pageSize_ycf_yz
  return filteredRepairs_ycf_yz.value.slice(start, start + pageSize_ycf_yz)
})

function getImageUrl_ycf_yz(path) {
  if (!path) return '';
  let normalizedPath = path.startsWith('/') ? path : '/' + path;
  if (normalizedPath.startsWith('http://') || normalizedPath.startsWith('https://')) {
    return normalizedPath;
  }
  // 这里请根据你的后端实际端口修改
  return 'http://localhost:8080' + normalizedPath;
}

// 获取所有报修单
async function fetchRepairs() {
  const res = await fetch('/api/repairs_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    // 兼容后端返回中文或英文
    const statusReverseMap = { '待处理': 'pending', '处理中': 'processing', '已完成': 'finished', pending: 'pending', processing: 'processing', finished: 'finished' }
    repairs_ycf_yz.value = (data.data_ycf_yz || []).map(r => ({
      ...r,
      status_ycf_yz: statusReverseMap[r.status_ycf_yz] || r.status_ycf_yz
    }))
  }
}

// 获取所有学生
async function fetchStudents_ycf_yz() {
  const res = await fetch('/api/students')
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    students_ycf_yz.value = data.data_ycf_yz || []
    const map = {}
    students_ycf_yz.value.forEach(s => { map[s.id_ycf_yz] = s })
    studentMap_ycf_yz.value = map
  }
}

// 获取所有宿舍
async function fetchDorms_ycf_yz() {
  const res = await fetch('/api/dorms/statistics')
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    dorms_ycf_yz.value = data.data_ycf_yz || []
    const map = {}
    dorms_ycf_yz.value.forEach(d => { map[d.id_ycf_yz || d.dorm_id_ycf_yz] = `${d.building_ycf_yz}-${d.room_ycf_yz}` })
    dormMap_ycf_yz.value = map
  }
}

// 获取所有维修工
async function fetchWorkers_ycf_yz() {
  const res = await fetch('/api/maintenance_workers_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) workerList.value = data.data_ycf_yz || []
}

onMounted(async () => {
  await fetchRepairs()
  await fetchStudents_ycf_yz()
  await fetchDorms_ycf_yz()
  await fetchWorkers_ycf_yz()
  // 自动提取所有类型
  repairTypes_ycf_yz.value = Array.from(new Set(repairs_ycf_yz.value.map(r => r.repair_type_ycf_yz).filter(Boolean)))
})

function close() {
  showEdit.value = false
  form.id_ycf_yz = null
  form.status_ycf_yz = 'pending'
  form.worker_id_ycf_yz = ''
  form.estimated_completion_ycf_yz = ''
  form.student_id_ycf_yz = null
  form.description_ycf_yz = ''
  form.image_path_ycf_yz = ''
  form.repair_type_ycf_yz = ''
  form.priority_ycf_yz = null
  form.remark_ycf_yz = ''
}
function edit(item) {
  form.id_ycf_yz = item.id_ycf_yz
  form.status_ycf_yz = item.status_ycf_yz
  form.worker_id_ycf_yz = item.worker_id_ycf_yz
  form.estimated_completion_ycf_yz = item.estimated_completion_ycf_yz
  form.student_id_ycf_yz = item.student_id_ycf_yz
  form.description_ycf_yz = item.description_ycf_yz
  form.image_path_ycf_yz = item.image_path_ycf_yz
  form.repair_type_ycf_yz = item.repair_type_ycf_yz
  form.priority_ycf_yz = item.priority_ycf_yz
  form.remark_ycf_yz = item.remark_ycf_yz || ''
  showEdit.value = true
}
async function update() {
  const res = await fetch(`/api/repairs_ycf_yz/${form.id_ycf_yz}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      status_ycf_yz: form.status_ycf_yz,
      worker_id_ycf_yz: form.worker_id_ycf_yz,
      estimated_completion_ycf_yz: form.estimated_completion_ycf_yz,
      remark_ycf_yz: form.remark_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '处理成功';
    close();
    fetchRepairs();
  } else {
    msg.value = data.message_ycf_yz || '处理失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  const res = await fetch(`/api/repairs_ycf_yz/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchRepairs();
  } else {
    msg.value = data.message_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function previewImg(url) {
  previewImgUrl.value = url;
  showImgPreview.value = true;
}
function closeImgPreview() {
  showImgPreview.value = false;
  previewImgUrl.value = '';
}

// 弹窗打开时调用
async function openAssignDialog(repairId) {
  assignDialogVisible.value = true
  assignForm.value = { worker_id_ycf_yz: '', priority_ycf_yz: '', id_ycf_yz: repairId }
  await fetchWorkers_ycf_yz()
}

const assignRepair = async () => {
  try {
    await axios.put(`/api/repairs_ycf_yz/assign/${assignForm.value.id_ycf_yz}`, {
      worker_id_ycf_yz: assignForm.value.worker_id_ycf_yz,
      priority_ycf_yz: assignForm.value.priority_ycf_yz
    })
    assignDialogVisible.value = false
    fetchRepairs()
    ElMessage.success('分配成功！')
  } catch (e) {
    ElMessage.error('分配失败，请重试')
  }
}

// watch分页优化
watch([pagedRepairs_ycf_yz, filteredRepairs_ycf_yz], () => {
  if (pagedRepairs_ycf_yz.value.length === 0 && filteredRepairs_ycf_yz.value.length > 0) {
    currentPage_ycf_yz.value = 1
  }
})

const statusText = (status) => {
  if (status === 'pending') return '待分配'
  if (status === 'assigned') return '待接单'
  if (status === 'processing') return '处理中'
  if (status === 'finished') return '已完成'
  if (status === 'rejected') return '已拒绝'
  return '-'
}
const statusColor = (status) => {
  if (status === 'assigned') return '#f6c23e'
  if (status === 'processing') return '#42b983'
  if (status === 'finished') return '#888'
  if (status === 'rejected') return '#e74c3c'
  return '#333'
}
</script>

<style scoped>
.repair-mgr-card {
  max-width: 1200px;
  margin: 0 auto;
}
.repair-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.repair-table th, .repair-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.repair-img {
  width: 60px;
  height: 40px;
  object-fit: cover;
  border-radius: 4px;
}
.edit-btn, .del-btn {
  margin: 0 4px;
  padding: 4px 12px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.edit-btn {
  background: #f6c23e;
  color: #fff;
}
.del-btn {
  background: #e74c3c;
  color: #fff;
}
.modal-bg {
  position: fixed;
  left: 0; top: 0; right: 0; bottom: 0;
  background: rgba(0,0,0,0.18);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}
.modal-card {
  background: #fff;
  border-radius: 10px;
  padding: 32px 28px;
  min-width: 340px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.12);
}
.form-row {
  margin-bottom: 14px;
  display: flex;
  align-items: center;
}
.form-row label {
  width: 90px;
  font-weight: 600;
}
.form-row input, .form-row select {
  flex: 1;
  padding: 6px 10px;
  border-radius: 4px;
  border: 1px solid #ccc;
}
.btn-row {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 18px;
}
.msg {
  margin-top: 12px;
  color: #42b983;
  font-weight: 600;
}
.img-preview-modal { position: fixed; top:0; left:0; right:0; bottom:0; background:rgba(0,0,0,0.7); display:flex; align-items:center; justify-content:center; z-index:1000; }
.img-preview-content { max-width:90vw; max-height:90vh; border-radius:8px; box-shadow:0 2px 12px rgba(0,0,0,0.18); }
.filter-bar {
  margin-bottom: 12px;
  display: flex;
  align-items: center;
}
.filter-bar label {
  margin-right: 12px;
}
.filter-bar select {
  min-width: 80px;
  font-size: 16px;
  padding: 6px 10px;
  border-radius: 4px;
  border: 1px solid #ccc;
}
.status-tag-pending {
  font-weight: bold;
  font-size: 18px;
  color: #ff9800;
  background: #fff3e0;
  border-radius: 12px;
  padding: 2px 14px;
  display: inline-block;
}
.status-tag-assigned {
  font-weight: bold;
  font-size: 18px;
  color: #f6c23e;
  background: #fffbe6;
  border-radius: 12px;
  padding: 2px 14px;
  display: inline-block;
}
.status-tag-processing {
  font-weight: bold;
  font-size: 18px;
  color: #42b983;
  background: #e0f7fa;
  border-radius: 12px;
  padding: 2px 14px;
  display: inline-block;
}
.status-tag-finished {
  font-weight: bold;
  font-size: 18px;
  color: #888;
  background: #f5f5f5;
  border-radius: 12px;
  padding: 2px 14px;
  display: inline-block;
}
.status-tag-rejected {
  font-weight: bold;
  font-size: 18px;
  color: #e74c3c;
  background: #ffebee;
  border-radius: 12px;
  padding: 2px 14px;
  display: inline-block;
}
</style> 