<template>
  <div class="swap-mgr-card">
    <h3>调宿处理</h3>
    <div class="filter-row">
      <label>状态筛选：</label>
      <select v-model="filterStatus">
        <option value="">全部</option>
        <option value="pending">待处理</option>
        <option value="approved">已通过</option>
        <option value="rejected">已拒绝</option>
      </select>
    </div>
    <table class="swap-table">
      <thead>
        <tr>
          <th>申请ID</th>
          <th>学生姓名</th>
          <th>学号</th>
          <th>当前寝室号</th>
          <th>目标寝室号</th>
          <th>理由</th>
          <th>状态</th>
          <th>申请时间</th>
          <th>处理人ID</th>
          <th>处理时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in filteredSwaps" :key="item.id_ycf_yz">
          <td>{{ item.id_ycf_yz }}</td>
          <td>{{ item.student_name_ycf_yz }}</td>
          <td>{{ item.student_id_card_ycf_yz }}</td>
          <td>{{ item.current_dorm_room_ycf_yz }}</td>
          <td>{{ item.target_dorm_room_ycf_yz }}</td>
          <td>{{ item.reason_ycf_yz }}</td>
          <td>{{ statusMap[item.status_ycf_yz] || item.status_ycf_yz }}</td>
          <td>{{ item.created_at_ycf_yz ? dayjs(item.created_at_ycf_yz).format('YYYY年MM月DD日 HH:mm:ss') : '' }}</td>
          <td>{{ item.handled_by_ycf_yz }}</td>
          <td>{{ item.handled_at_ycf_yz ? dayjs(item.handled_at_ycf_yz).format('YYYY年MM月DD日 HH:mm:ss') : '' }}</td>
          <td>
            <button class="edit-btn" v-if="item.status_ycf_yz==='pending'" @click="edit(item, 'approved')">通过</button>
            <button class="del-btn" v-if="item.status_ycf_yz==='pending'" @click="edit(item, 'rejected')">拒绝</button>
            <button class="del-btn" @click="del(item)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
    <!-- 审核弹窗 -->
    <div v-if="showEdit" class="modal-bg">
      <div class="modal-card">
        <h4>处理调宿申请</h4>
        <form @submit.prevent="update()">
          <div class="form-row">
            <label>处理结果：</label>
            <select v-model="form.status_ycf_yz">
              <option value="approved">通过</option>
              <option value="rejected">拒绝</option>
            </select>
          </div>
          <div class="btn-row">
            <button type="submit">保存</button>
            <button type="button" @click="close">取消</button>
          </div>
        </form>
      </div>
    </div>
    <!-- 删除确认 -->
    <div v-if="delItem" class="modal-bg">
      <div class="modal-card">
        <h4>确认删除？</h4>
        <p>申请ID：{{ delItem.id_ycf_yz }}，学生ID：{{ delItem.student_id_ycf_yz }}</p>
        <div class="btn-row">
          <button @click="doDel">确认</button>
          <button @click="delItem=null">取消</button>
        </div>
      </div>
    </div>
    <div v-if="msg" class="msg">{{ msg }}</div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import dayjs from 'dayjs'
const swaps = ref([])
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const filterStatus = ref('')
const form = reactive({
  id_ycf_yz: null,
  status_ycf_yz: 'approved',
})
const statusMap = {
  pending: '待处理',
  approved: '已通过',
  rejected: '已拒绝'
}
const filteredSwaps = computed(() => {
  if (!filterStatus.value) return swaps.value
  return swaps.value.filter(s => s.status_ycf_yz === filterStatus.value)
})
// 获取所有调宿申请
async function fetchSwaps() {
  const res = await fetch('/api/dorm_swap_applications_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) swaps.value = data.data_ycf_yz
}
onMounted(fetchSwaps)
function close() {
  showEdit.value = false
  form.id_ycf_yz = null
  form.status_ycf_yz = 'approved'
}
function edit(item, status) {
  form.id_ycf_yz = item.id_ycf_yz
  form.status_ycf_yz = status
  showEdit.value = true
}
async function update() {
  const res = await fetch(`/api/dorm_swap_applications_ycf_yz/${form.id_ycf_yz}/status`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      status_ycf_yz: form.status_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '处理成功';
    close();
    fetchSwaps();
  } else {
    msg.value = data.msg_ycf_yz || '处理失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  const res = await fetch(`/api/dorm_swap_applications_ycf_yz/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchSwaps();
  } else {
    msg.value = data.msg_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
</script>

<style scoped>
.swap-mgr-card {
  max-width: 1200px;
  margin: 0 auto;
}
.swap-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.swap-table th, .swap-table td {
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
.form-row {
  margin-bottom: 18px;
  display: flex;
  align-items: center;
}
.form-row label {
  width: 90px;
  font-weight: 600;
  color: #333;
}
.form-row input, .form-row select {
  flex: 1;
  padding: 6px 10px;
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  font-size: 15px;
}
.btn-row {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
.msg {
  margin-top: 16px;
  color: #42b983;
  font-size: 15px;
  text-align: center;
}
.filter-row {
  margin-bottom: 18px;
  display: flex;
  align-items: center;
  gap: 10px;
}
</style> 