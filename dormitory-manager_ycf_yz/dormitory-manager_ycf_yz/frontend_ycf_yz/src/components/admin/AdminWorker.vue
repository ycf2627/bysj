<template>
  <div class="worker-mgr-card">
    <h3>保洁/维修人员管理</h3>
    <button class="add-btn" @click="showAdd = true">新增人员</button>
    <button class="add-btn" style="margin-left:12px;" @click="fetchWorkers">刷新</button>
    <table class="worker-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>姓名</th>
          <th>手机号</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in workers_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.id_ycf_yz }}</td>
          <td>{{ item.name_ycf_yz }}</td>
          <td>{{ item.phone_ycf_yz }}</td>
          <td>
            <button class="edit-btn" @click="edit(item)">编辑</button>
            <button class="del-btn" @click="del(item)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
    <!-- 新增/编辑弹窗 -->
    <div v-if="showAdd || showEdit" class="modal-bg">
      <div class="modal-card">
        <h4>{{ showAdd ? '新增' : '编辑' }}人员</h4>
        <form @submit.prevent="showAdd ? add() : update()">
          <div class="form-row">
            <label>姓名：</label>
            <input v-model="form.name_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>手机号：</label>
            <input v-model="form.phone_ycf_yz" required />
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
        <p>姓名：{{ delItem.name_ycf_yz }}，手机号：{{ delItem.phone_ycf_yz }}</p>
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
import { ref, reactive, onMounted } from 'vue'
const workers_ycf_yz = ref([])
const showAdd = ref(false)
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const form = reactive({
  id_ycf_yz: null,
  name_ycf_yz: '',
  phone_ycf_yz: '',
  specialty_ycf_yz: ''
})
// 获取所有人员
async function fetchWorkers() {
  const res = await fetch('/api/maintenance_workers_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) workers_ycf_yz.value = data.data_ycf_yz
}
onMounted(fetchWorkers)
function close() {
  showAdd.value = false
  showEdit.value = false
  form.id_ycf_yz = null
  form.name_ycf_yz = ''
  form.phone_ycf_yz = ''
  form.specialty_ycf_yz = ''
}
function edit(item) {
  form.id_ycf_yz = item.id_ycf_yz
  form.name_ycf_yz = item.name_ycf_yz
  form.phone_ycf_yz = item.phone_ycf_yz
  form.specialty_ycf_yz = item.specialty_ycf_yz
  showEdit.value = true
}
async function add() {
  const res = await fetch('/api/maintenance_workers_ycf_yz', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      name_ycf_yz: form.name_ycf_yz,
      phone_ycf_yz: form.phone_ycf_yz,
      specialty_ycf_yz: form.specialty_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '新增成功';
    close();
    fetchWorkers();
  } else {
    msg.value = data.message_ycf_yz || '新增失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
async function update() {
  const res = await fetch('/api/maintenance_workers_ycf_yz', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      id_ycf_yz: form.id_ycf_yz,
      name_ycf_yz: form.name_ycf_yz,
      phone_ycf_yz: form.phone_ycf_yz,
      specialty_ycf_yz: form.specialty_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '修改成功';
    close();
    fetchWorkers();
  } else {
    msg.value = data.message_ycf_yz || '修改失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  const res = await fetch(`/api/maintenance_workers_ycf_yz/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchWorkers();
  } else {
    msg.value = data.message_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
</script>

<style scoped>
.worker-mgr-card {
  max-width: 900px;
  margin: 0 auto;
}
.worker-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.worker-table th, .worker-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.add-btn {
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 6px 18px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  margin-bottom: 18px;
}
.add-btn:hover {
  background: #369870;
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
  width: 70px;
  font-weight: 600;
  color: #333;
}
.form-row input {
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
</style> 