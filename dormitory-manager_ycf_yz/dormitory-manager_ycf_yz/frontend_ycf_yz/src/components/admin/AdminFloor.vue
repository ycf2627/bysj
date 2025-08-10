<template>
  <div class="floor-mgr-card">
    <h3>楼层管理</h3>
    <button class="add-btn" @click="showAdd = true">新增楼栋/楼层</button>
    <table class="floor-table">
      <thead>
        <tr>
          <th>楼栋</th>
          <th>楼层</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in dorms_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.building_ycf_yz }}</td>
          <td>{{ item.floor_ycf_yz }}</td>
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
        <h4>{{ showAdd ? '新增' : '编辑' }}楼栋/楼层</h4>
        <form @submit.prevent="showAdd ? add() : update()">
          <div class="form-row">
            <label>楼栋：</label>
            <input v-model="form.building_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>楼层：</label>
            <input v-model.number="form.floor_ycf_yz" type="number" min="1" required />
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
        <p>楼栋：{{ delItem.building_ycf_yz }}，楼层：{{ delItem.floor_ycf_yz }}</p>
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
const dorms_ycf_yz = ref([])
const showAdd = ref(false)
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const form = reactive({ id_ycf_yz: null, building_ycf_yz: '', floor_ycf_yz: 1 })

// 获取所有楼栋/楼层
async function fetchDorms() {
  const res = await fetch('/api/dorms')
  const data = await res.json()
  if (data.code_ycf_yz === 200) dorms_ycf_yz.value = data.data_ycf_yz
}
onMounted(fetchDorms)

function close() {
  showAdd.value = false
  showEdit.value = false
  form.id_ycf_yz = null
  form.building_ycf_yz = ''
  form.floor_ycf_yz = 1
}
function edit(item) {
  form.id_ycf_yz = item.id_ycf_yz
  form.building_ycf_yz = item.building_ycf_yz
  form.floor_ycf_yz = item.floor_ycf_yz
  showEdit.value = true
}
async function add() {
  const res = await fetch('/api/dorms', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ building_ycf_yz: form.building_ycf_yz, floor_ycf_yz: form.floor_ycf_yz })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '新增成功';
    close();
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '新增失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
async function update() {
  const res = await fetch('/api/dorms', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ id_ycf_yz: form.id_ycf_yz, building_ycf_yz: form.building_ycf_yz, floor_ycf_yz: form.floor_ycf_yz })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '修改成功';
    close();
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '修改失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  const res = await fetch(`/api/dorms/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
</script>

<style scoped>
.floor-mgr-card {
  max-width: 600px;
  margin: 0 auto;
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.06);
  padding: 32px 28px 24px 28px;
  position: relative;
}
h3 {
  text-align: center;
  margin-bottom: 28px;
  color: #222;
  font-weight: 700;
  letter-spacing: 2px;
}
.add-btn {
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 8px 22px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  margin-bottom: 18px;
  transition: background 0.2s;
}
.add-btn:hover { background: #369870; }
.floor-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.floor-table th, .floor-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
}
.floor-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.edit-btn, .del-btn {
  background: #409eff;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 4px 14px;
  font-size: 14px;
  margin-right: 8px;
  cursor: pointer;
  transition: background 0.2s;
}
.edit-btn:hover { background: #3076c9; }
.del-btn { background: #e74c3c; }
.del-btn:hover { background: #c0392b; }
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
  padding: 32px 28px 18px 28px;
  min-width: 320px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.12);
}
.form-row {
  display: flex;
  align-items: center;
  margin-bottom: 18px;
}
label {
  width: 60px;
  color: #555;
  font-size: 15px;
}
input {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 16px;
  transition: border 0.2s;
}
input:focus { border: 1.5px solid #42b983; outline: none; }
.btn-row {
  display: flex;
  justify-content: flex-end;
  gap: 18px;
  margin-top: 10px;
}
.msg {
  margin-top: 18px;
  color: #42b983;
  font-size: 15px;
  text-align: center;
}
</style> 