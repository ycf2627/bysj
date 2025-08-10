<template>
  <div class="quit-mgr-card">
    <h3>退宿处理</h3>
    <div class="filter-row">
      <label>状态筛选：</label>
      <select v-model="filterStatus_ycf_yz">
        <option value="">全部</option>
        <option value="pending">待处理</option>
        <option value="approved">已通过</option>
        <option value="rejected">已拒绝</option>
        <option value="canceled">已撤销</option>
      </select>
    </div>
    <table class="quit-table">
      <thead>
        <tr>
          <th>申请ID</th>
          <th>学生姓名</th>
          <th>学号</th>
          <th>寝室号</th>
          <th>理由</th>
          <th>状态</th>
          <th>申请时间</th>
          <th>处理时间</th>
          <th>备注</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in filteredQuits_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.id_ycf_yz }}</td>
          <td>{{ item.student_name_ycf_yz }}</td>
          <td>{{ item.student_id_card_ycf_yz }}</td>
          <td>{{ item.dorm_room_ycf_yz }}</td>
          <td>{{ item.reason_ycf_yz }}</td>
          <td>{{ statusMap_ycf_yz[item.status_ycf_yz] || item.status_ycf_yz }}</td>
          <td>{{ item.created_at_ycf_yz ? dayjs(item.created_at_ycf_yz).format('YYYY年MM月DD日 HH:mm:ss') : '' }}</td>
          <td>{{ item.handled_at_ycf_yz ? dayjs(item.handled_at_ycf_yz).format('YYYY年MM月DD日 HH:mm:ss') : '' }}</td>
          <td>{{ item.comment_ycf_yz || '' }}</td>
          <td>
            <button class="edit-btn" v-if="item.status_ycf_yz==='pending'" @click="edit_ycf_yz(item, 'approved')">通过</button>
            <button class="del-btn" v-if="item.status_ycf_yz==='pending'" @click="edit_ycf_yz(item, 'rejected')">拒绝</button>
          </td>
        </tr>
      </tbody>
    </table>
    <!-- 审核弹窗 -->
    <div v-if="showEdit_ycf_yz" class="modal-bg">
      <div class="modal-card">
        <h4>处理退宿申请</h4>
        <form @submit.prevent="update_ycf_yz()">
          <div class="form-row">
            <label>处理结果：</label>
            <select v-model="form_ycf_yz.status_ycf_yz">
              <option value="approved">通过</option>
              <option value="rejected">拒绝</option>
            </select>
          </div>
          <div class="form-row">
            <label>备注：</label>
            <input v-model="form_ycf_yz.comment_ycf_yz" placeholder="可填写处理说明" />
          </div>
          <div class="btn-row">
            <button type="submit">保存</button>
            <button type="button" @click="close_ycf_yz">取消</button>
          </div>
        </form>
      </div>
    </div>
    <div v-if="msg_ycf_yz" class="msg">{{ msg_ycf_yz }}</div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import dayjs from 'dayjs'
const quits_ycf_yz = ref([])
const showEdit_ycf_yz = ref(false)
const msg_ycf_yz = ref('')
const filterStatus_ycf_yz = ref('')
const form_ycf_yz = reactive({
  id_ycf_yz: null,
  status_ycf_yz: 'approved',
  comment_ycf_yz: ''
})
const statusMap_ycf_yz = {
  pending: '待处理',
  approved: '已通过',
  rejected: '已拒绝',
  canceled: '已撤销'
}
const filteredQuits_ycf_yz = computed(() => {
  if (!filterStatus_ycf_yz.value) return quits_ycf_yz.value
  return quits_ycf_yz.value.filter(q => q.status_ycf_yz === filterStatus_ycf_yz.value)
})
// 获取所有退宿申请
async function fetchQuits_ycf_yz() {
  const res = await fetch('/api/dorm_quit_applications_ycf_yz/vo')
  const data = await res.json()
  if (data.code_ycf_yz === 200) quits_ycf_yz.value = data.data_ycf_yz
}
onMounted(fetchQuits_ycf_yz)
function close_ycf_yz() {
  showEdit_ycf_yz.value = false
  form_ycf_yz.id_ycf_yz = null
  form_ycf_yz.status_ycf_yz = 'approved'
  form_ycf_yz.comment_ycf_yz = ''
}
function edit_ycf_yz(item, status) {
  form_ycf_yz.id_ycf_yz = item.id_ycf_yz
  form_ycf_yz.status_ycf_yz = status
  form_ycf_yz.comment_ycf_yz = ''
  showEdit_ycf_yz.value = true
}
async function update_ycf_yz() {
  const res = await fetch(`/api/dorm_quit_applications_ycf_yz/${form_ycf_yz.id_ycf_yz}/status`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ status_ycf_yz: form_ycf_yz.status_ycf_yz, comment_ycf_yz: form_ycf_yz.comment_ycf_yz })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg_ycf_yz.value = '处理成功';
    close_ycf_yz();
    fetchQuits_ycf_yz();
  } else {
    msg_ycf_yz.value = data.msg_ycf_yz || '处理失败';
  }
  setTimeout(()=>msg_ycf_yz.value='', 1500)
}
</script>

<style scoped>
.quit-mgr-card {
  max-width: 1200px;
  margin: 0 auto;
}
.quit-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.quit-table th, .quit-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.edit-btn, .del-btn {
  margin: 0 4px;
  padding: 4px 12px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.edit-btn {
  background: #42b983;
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
  border-radius: 8px;
  padding: 32px 28px 24px 28px;
  min-width: 320px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.13);
}
</style> 