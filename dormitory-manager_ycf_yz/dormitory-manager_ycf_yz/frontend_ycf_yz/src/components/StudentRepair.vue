<template>
  <div class="repair-container">
    <div class="repair-card">
      <h3>报修申请</h3>
      <form @submit.prevent="submitRepair">
        <div class="form-row">
          <label for="description_ycf_yz">报修描述：</label>
          <textarea
            v-model="description_ycf_yz"
            id="description_ycf_yz"
            required
            placeholder="请填写报修内容"
            rows="3"
          ></textarea>
        </div>
        <div class="form-row">
          <label for="repair_type_ycf_yz">报修类型：</label>
          <select v-model="repair_type_ycf_yz" id="repair_type_ycf_yz" required>
            <option value="">请选择类型</option>
            <option value="电路">电路</option>
            <option value="水管">水管</option>
            <option value="门窗">门窗</option>
            <option value="其他">其他</option>
          </select>
        </div>
        <div class="form-row">
          <label for="image_ycf_yz">报修图片：</label>
          <input
            id="image_ycf_yz"
            type="file"
            accept="image/*"
            @change="onFileChange"
          />
        </div>
        <div class="form-row" v-if="imagePreview_ycf_yz">
          <img :src="imagePreview_ycf_yz" alt="预览" class="preview-img" />
        </div>
        <div class="form-row">
          <button type="submit" :disabled="submitted_ycf_yz">
            {{ submitted_ycf_yz ? "已提交" : "提交报修" }}
          </button>
          <span v-if="msg_ycf_yz" class="msg">{{ msg_ycf_yz }}</span>
        </div>
      </form>
      <div style="text-align:right;margin-top:10px;">
        <button class="history-btn" @click="showHistory = true">历史记录</button>
      </div>
    </div>

    <!-- 历史报修记录弹窗 -->
    <div v-if="showHistory" class="history-modal-bg">
      <div class="history-modal-card">
        <div class="history-modal-header">
          <span>历史报修记录</span>
          <button class="close-btn" @click="showHistory = false">×</button>
        </div>
        <table class="repair-table">
          <thead>
            <tr>
              <th>报修描述</th>
              <th>类型</th>
              <th>状态</th>
              <th>提交时间</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in repairs_ycf_yz" :key="item.id_ycf_yz">
              <td>{{ item.description_ycf_yz }}</td>
              <td>{{ item.repair_type_ycf_yz }}</td>
              <td>
                <span :class="'status-' + item.status_ycf_yz">
                  {{ statusMap[item.status_ycf_yz] || item.status_ycf_yz }}
                </span>
              </td>
              <td>{{ item.created_at_ycf_yz }}</td>
            </tr>
            <tr v-if="repairs_ycf_yz.length === 0">
              <td colspan="4" style="text-align: center; color: #aaa">
                暂无报修记录
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 报修进度表格（合并自StudentRepairList.vue） -->
    <div class="repair-list-card" style="margin-top: 32px;">
      <div style="text-align:right;margin-bottom:8px;">
        <button @click="fetchRepairs">刷新</button>
      </div>
      <h3>报修进度</h3>
      <el-table :data="pagedRepairList">
        <el-table-column prop="description_ycf_yz" label="报修描述" />
        <el-table-column prop="repair_type_ycf_yz" label="类型" />
        <el-table-column label="状态">
          <template #default="scope">
            <span :class="'status-tag-'+scope.row.status_ycf_yz">{{ statusText(scope.row.status_ycf_yz) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="图片">
          <template #default="scope">
            <img v-if="scope.row.image_path_ycf_yz" :src="getImageUrl_ycf_yz(scope.row.image_path_ycf_yz)" style="width:60px;height:40px;object-fit:cover;cursor:pointer;" @click="previewImg(getImageUrl_ycf_yz(scope.row.image_path_ycf_yz))" />
            <span v-else>无</span>
          </template>
        </el-table-column>
        <el-table-column prop="created_at_ycf_yz" label="提交时间">
          <template #default="scope">
            {{ dayjs(scope.row.created_at_ycf_yz).format('YYYY-MM-DD HH:mm:ss') }}
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button v-if="scope.row.status_ycf_yz!=='finished'" size="small" @click="showProgress(scope.row)">进度</el-button>
            <el-button v-else size="small" @click="showDetail(scope.row)">查看详情</el-button>
            <el-button v-if="scope.row.status_ycf_yz==='pending' || scope.row.status_ycf_yz==='assigned'" size="small" type="danger" @click="deleteRepair(scope.row)">删除</el-button>
            <el-button v-if="scope.row.status_ycf_yz==='processing'" size="small" type="warning" @click="cancelRepair(scope.row.id_ycf_yz)">取消申请</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-if="repairList.length > pageSize"
        :current-page="currentPage"
        :page-size="pageSize"
        :total="repairList.length"
        @current-change="val => currentPage = val"
        layout="prev, pager, next"
        style="margin-top:12px; text-align:right;"/>
      <!-- 进度/详情弹窗 -->
      <el-dialog v-model="progressDialogVisible" :title="progressDialogTitle" width="480px">
        <div v-if="progressRow">
          <div style="margin-bottom:12px;">
            <b>状态：</b>
            <el-steps :active="progressStep(progressRow.status_ycf_yz)" finish-status="success" align-center>
              <el-step title="待分配" />
              <el-step title="待接单" />
              <el-step title="维修工已接单" />
              <el-step title="已完成" />
            </el-steps>
          </div>
          <div v-if="progressRow.worker_id_ycf_yz">
            <b>维修工：</b>{{ getWorkerName(progressRow.worker_id_ycf_yz) }}（{{ getWorkerPhone(progressRow.worker_id_ycf_yz) }}）
          </div>
          <div v-if="progressRow.finish_image_ycf_yz" style="margin:10px 0;">
            <b>完成图片：</b><br/>
            <img :src="getImageUrl_ycf_yz(progressRow.finish_image_ycf_yz)" style="width:120px;height:80px;object-fit:cover;" />
          </div>
          <div v-if="progressRow.finish_comment_ycf_yz">
            <b>备注：</b>{{ progressRow.finish_comment_ycf_yz }}
          </div>
        </div>
        <template #footer>
          <el-button @click="progressDialogVisible=false">关闭</el-button>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from "vue";
import axios from "axios";
import dayjs from 'dayjs';
import { ElDialog } from 'element-plus';
import 'element-plus/dist/index.css'; // 导入 Element Plus 的 CSS 样式

const description_ycf_yz = ref("");
const repair_type_ycf_yz = ref("");
const imageFile_ycf_yz = ref(null);
const imagePreview_ycf_yz = ref("");
const submitted_ycf_yz = ref(false);
const msg_ycf_yz = ref("");
const msgType_ycf_yz = ref("success");
const repairs_ycf_yz = ref([]);
const showHistory = ref(false);
const userNo_ycf_yz = ref(localStorage.getItem('student_id_ycf_yz'));
const cancelingId = ref(null);
const currentImage = ref('');
const showDialog = ref(false);
const repairList = ref([]);
const progressDialogVisible = ref(false)
const progressDialogTitle = ref('报修进度')
const progressRow = ref(null)
const workerList = ref([])
const pageSize = 8
const currentPage = ref(1)
const pagedRepairList = computed(() => {
  const start = (currentPage.value - 1) * pageSize
  return repairList.value.slice(start, start + pageSize)
})

const statusMap = {
  pending: '待分配',
  assigned: '待接单',
  processing: '维修工已接单',
  finished: '已完成',
  rejected: '待分配',
  canceled: '已取消'
};

function onFileChange(e) {
  const file = e.target.files[0];
  if (file) {
    imageFile_ycf_yz.value = file;
    imagePreview_ycf_yz.value = URL.createObjectURL(file);
  }
}

function showMsg_ycf_yz(text, type = 'success') {
  msg_ycf_yz.value = text;
  msgType_ycf_yz.value = type;
  setTimeout(() => { msg_ycf_yz.value = ''; }, 3000);
}

async function uploadImage_ycf_yz() {
  if (!imageFile_ycf_yz.value) return '';
  const formData = new FormData();
  formData.append('file', imageFile_ycf_yz.value);
  try {
    const res = await axios.post('/api/upload_ycf_yz', formData);
    if (res.data.code_ycf_yz === 200) {
      return res.data.image_path_ycf_yz || res.data.data_ycf_yz || '';
    } else {
      showMsg_ycf_yz(res.data.msg_ycf_yz || '图片上传失败', 'error');
      return '';
    }
  } catch (e) {
    showMsg_ycf_yz('图片上传失败', 'error');
    return '';
  }
}

async function submitRepair() {
  if (!description_ycf_yz.value || !repair_type_ycf_yz.value) {
    showMsg_ycf_yz("请填写完整信息", 'error');
    return;
  }
  try {
    const student_id_ycf_yz = parseInt(localStorage.getItem('student_id_ycf_yz'));
    if (!student_id_ycf_yz) {
      showMsg_ycf_yz("用户未登录，请重新登录", 'error');
      return;
    }
    // 获取学生信息
    const studentResponse = await axios.get(`/api/students/studentId/${student_id_ycf_yz}`);
    if (!studentResponse.data || !studentResponse.data.data_ycf_yz) {
      showMsg_ycf_yz("获取学生信息失败", 'error');
      return;
    }
    // 上传图片
    let image_path_ycf_yz = '';
    if (imageFile_ycf_yz.value) {
      image_path_ycf_yz = await uploadImage_ycf_yz();
      if (!image_path_ycf_yz) return;
    }
    // 提交报修信息
    const payload = {
      student_id_ycf_yz,
      repair_type_ycf_yz: repair_type_ycf_yz.value,
      description_ycf_yz: description_ycf_yz.value,
      image_path_ycf_yz,
      status_ycf_yz: 'pending'
    };
    const response = await axios.post(`/api/repairs_ycf_yz`, payload);
    if (response.data.code_ycf_yz === 200 || response.data.code === 200) {
      submitted_ycf_yz.value = true;
      showMsg_ycf_yz("报修申请已提交！");
      // 清空表单
      description_ycf_yz.value = "";
      repair_type_ycf_yz.value = "";
      imageFile_ycf_yz.value = null;
      imagePreview_ycf_yz.value = "";
      // 立即刷新报修记录并跳转到第一页，确保新单在最前面
      await fetchRepairs();
      currentPage.value = 1;
      scrollToTable();
    } else {
      showMsg_ycf_yz(response.data.msg_ycf_yz || response.data.message || "提交失败", 'error');
    }
  } catch (error) {
    showMsg_ycf_yz("提交报修失败，请稍后重试", 'error');
    console.error("提交报修失败:", error);
  }
}

const fetchRepairs = async () => {
  try {
    if (!userNo_ycf_yz.value) {
      repairs_ycf_yz.value = [];
      repairList.value = [];
      return;
    }
    // 先查主键ID
    const stuRes = await axios.get(`/api/students/studentId/${userNo_ycf_yz.value}`);
    const stuData = stuRes.data.data || stuRes.data.data_ycf_yz;
    if (!stuData || !stuData.id_ycf_yz) {
      repairs_ycf_yz.value = [];
      repairList.value = [];
      return;
    }
    const studentId_ycf_yz = stuData.id_ycf_yz;
    // 再查报修记录
    const response = await axios.get(`/api/repairs_ycf_yz/student/${studentId_ycf_yz}`);
    if (response.data.code_ycf_yz === 200 || response.data.code === 200) {
      const list = response.data.data_ycf_yz || response.data.data || [];
      // 按创建时间倒序，最新的在最前面
      list.sort((a, b) => new Date(b.created_at_ycf_yz) - new Date(a.created_at_ycf_yz));
      repairs_ycf_yz.value = list;
      repairList.value = list;
    } else {
      repairs_ycf_yz.value = [];
      repairList.value = [];
    }
  } catch (error) {
    repairs_ycf_yz.value = [];
    repairList.value = [];
    console.error("获取报修记录失败:", error);
  }
};

async function cancelRepair(id_ycf_yz) {
  if (!confirm('确定要取消该报修申请吗？')) return;
  try {
    const res = await axios.delete(`/api/repairs_ycf_yz/${id_ycf_yz}`);
    if (res.data.code === 200 || res.data.code_ycf_yz === 200) {
      showMsg_ycf_yz('已取消');
      fetchRepairs();
    } else {
      showMsg_ycf_yz(res.data.message || '取消失败', 'error');
    }
  } catch (e) {
    showMsg_ycf_yz('取消失败', 'error');
  }
}

function scrollToTable() {
  setTimeout(() => {
    const el = document.querySelector('.repair-list-card');
    if (el) el.scrollIntoView({ behavior: 'smooth' });
  }, 300);
}

function previewImg(url) {
  currentImage.value = url;
  showDialog.value = true;
}

function closeImgPreview() {
  showDialog.value = false;
  currentImage.value = '';
}

function getImageUrl_ycf_yz(path) {
  if (!path) return '';
  let normalizedPath = path.startsWith('/') ? path : '/' + path;
  if (normalizedPath.startsWith('http://') || normalizedPath.startsWith('https://')) {
    return normalizedPath;
  }
  // 这里请根据你的后端实际端口修改
  return 'http://localhost:8080' + normalizedPath;
}

function statusText(status) {
  if (status==='pending') return '待分配'
  if (status==='assigned') return '待接单'
  if (status==='processing') return '维修工已接单'
  if (status==='finished') return '已完成'
  if (status==='rejected') return '待分配'
  return '-'
}

function progressStep(status) {
  if (status==='pending') return 1
  if (status==='assigned') return 2
  if (status==='processing') return 3
  if (status==='finished') return 4
  if (status==='rejected') return 1
  return 1
}

function showProgress(row) {
  progressDialogTitle.value = '报修进度'
  progressRow.value = row
  progressDialogVisible.value = true
}

function showDetail(row) {
  progressDialogTitle.value = '报修详情'
  progressRow.value = row
  progressDialogVisible.value = true
}

function getWorkerName(workerId) {
  const w = workerList.value.find(w=>String(w.id_ycf_yz)===String(workerId))
  return w?w.name_ycf_yz:workerId
}

function getWorkerPhone(workerId) {
  const w = workerList.value.find(w=>String(w.id_ycf_yz)===String(workerId))
  return w?w.phone_ycf_yz:'-'
}

async function fetchWorkers() {
  const res = await fetch('/api/maintenance_workers_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) workerList.value = data.data_ycf_yz || []
}

function deleteRepair(row) {
  if (!confirm('确定要删除该报修申请吗？')) return;
  axios.delete(`/api/repairs_ycf_yz/${row.id_ycf_yz}`).then(res => {
    if (res.data.code_ycf_yz === 200 || res.data.code === 200) {
      showMsg_ycf_yz('删除成功');
      fetchRepairs();
    } else {
      showMsg_ycf_yz(res.data.message || '删除失败', 'error');
    }
  }).catch(()=>showMsg_ycf_yz('删除失败','error'));
}

onMounted(() => {
  fetchRepairs();
  fetchWorkers();
});
</script>

<style scoped>
.repair-container {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}

.repair-card {
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.06);
  padding: 32px 28px 24px 28px;
  margin-bottom: 30px;
}

.repair-history {
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.06);
  padding: 32px 28px 24px 28px;
}

h3 {
  text-align: center;
  margin-bottom: 28px;
  color: #222;
  font-weight: 700;
  letter-spacing: 2px;
}

.form-row {
  display: flex;
  align-items: center;
  margin-bottom: 22px;
}

label {
  width: 90px;
  color: #555;
  font-size: 15px;
}

textarea {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 16px;
  resize: vertical;
  transition: border 0.2s;
}

textarea:focus {
  border: 1.5px solid #42b983;
  outline: none;
}

select {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 16px;
  transition: border 0.2s;
}

select:focus {
  border: 1.5px solid #42b983;
  outline: none;
}

input[type="file"] {
  flex: 1;
}

button {
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 8px 28px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
}

button:disabled {
  background: #b2dfc7;
  cursor: not-allowed;
}

button:hover:enabled {
  background: #369870;
}

.preview-img {
  max-width: 120px;
  max-height: 80px;
  border-radius: 6px;
  margin-left: 10px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.msg {
  margin-left: 18px;
  color: #42b983;
  font-size: 15px;
}

.repair-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}

.repair-table th,
.repair-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
}

.repair-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}

.status-待处理 {
  color: #e67e22;
  font-weight: 600;
}

.status-处理中 {
  color: #2980b9;
  font-weight: 600;
}

.status-已完成 {
  color: #42b983;
  font-weight: 600;
}

.status-取消 {
  color: #888;
  font-weight: 600;
}

.history-btn {
  background: #f3f7fa;
  color: #42b983;
  border: 1px solid #42b983;
  border-radius: 6px;
  padding: 6px 18px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  margin-left: 8px;
  transition: background 0.2s, color 0.2s;
}
.history-btn:hover {
  background: #42b983;
  color: #fff;
}
.history-modal-bg {
  position: fixed;
  left: 0; top: 0; right: 0; bottom: 0;
  background: rgba(0,0,0,0.18);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}
.history-modal-card {
  background: #fff;
  border-radius: 10px;
  padding: 32px 28px 24px 28px;
  min-width: 520px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.12);
  position: relative;
}
.history-modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 18px;
}
.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  color: #888;
  cursor: pointer;
  font-weight: 700;
  transition: color 0.2s;
}
.close-btn:hover {
  color: #e74c3c;
}
.img-preview-modal { position: fixed; top:0; left:0; right:0; bottom:0; background:rgba(0,0,0,0.7); display:flex; align-items:center; justify-content:center; z-index:1000; }
.img-preview-content { max-width:90vw; max-height:90vh; border-radius:8px; box-shadow:0 2px 12px rgba(0,0,0,0.18); }
.status-tag-pending { color: #ff9800; font-weight: bold; }
.status-tag-assigned { color: #f6c23e; font-weight: bold; }
.status-tag-processing { color: #42b983; font-weight: bold; }
.status-tag-finished { color: #888; font-weight: bold; }
.status-tag-rejected { color: #e74c3c; font-weight: bold; }
</style>
