<template>
  <div class="notice-mgr-card">
    <h3>公告管理</h3>
    <button class="add-btn" @click="showAdd = true">新增公告</button>
    <table class="notice-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>标题</th>
          <th>内容</th>
          <th>类型</th>
          <th>发布人ID</th>
          <th>目标类型</th>
          <th>目标ID</th>
          <th>状态</th>
          <th>创建时间</th>
          <th>更新时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in notices_ycf_yz.filter(Boolean)" :key="item.id_ycf_yz">
          <td>{{ item.id_ycf_yz }}</td>
          <td>{{ item.title_ycf_yz }}</td>
          <td class="content-cell">{{ item.content_ycf_yz }}</td>
          <td>{{ item.type_ycf_yz }}</td>
          <td>{{ item.publish_by_ycf_yz }}</td>
          <td>{{ item.target_type_ycf_yz }}</td>
          <td>{{ item.target_id_ycf_yz }}</td>
          <td>{{ statusMap[item.status_ycf_yz] || item.status_ycf_yz }}</td>
          <td>{{ item.created_at_ycf_yz }}</td>
          <td>{{ item.updated_at_ycf_yz }}</td>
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
        <h4>{{ showAdd ? '新增' : '编辑' }}公告</h4>
        <form @submit.prevent="showAdd ? add() : update()">
          <div class="form-row">
            <label>标题：</label>
            <input v-model="form.title_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>内容：</label>
            <textarea v-model="form.content_ycf_yz" required rows="3"></textarea>
          </div>
          <div class="form-row">
            <label>类型：</label>
            <input v-model="form.type_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>目标类型：</label>
            <input v-model="form.target_type_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>目标ID：</label>
            <input v-model.number="form.target_id_ycf_yz" type="number" min="0" />
          </div>
          <div class="form-row">
            <label>状态：</label>
            <select v-model="form.status_ycf_yz">
              <option value="active">有效</option>
              <option value="inactive">无效</option>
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
        <p>标题：{{ delItem.title_ycf_yz }}</p>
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
const notices_ycf_yz = ref([])
const showAdd = ref(false)
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const form = reactive({
  id_ycf_yz: null,
  title_ycf_yz: '',
  content_ycf_yz: '',
  type_ycf_yz: '',
  publish_by_ycf_yz: '',
  target_type_ycf_yz: '',
  target_id_ycf_yz: '',
  status_ycf_yz: 'active'
})
const statusMap = {
  active: '有效',
  inactive: '无效'
}
// 获取所有公告
async function fetchNotices() {
  const res = await fetch('/api/notices_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200 && Array.isArray(data.data_ycf_yz)) {
    notices_ycf_yz.value = data.data_ycf_yz.filter(Boolean)
  } else {
    notices_ycf_yz.value = []
  }
}
onMounted(fetchNotices)
function close() {
  showAdd.value = false
  showEdit.value = false
  form.id_ycf_yz = null
  form.title_ycf_yz = ''
  form.content_ycf_yz = ''
  form.type_ycf_yz = ''
  form.publish_by_ycf_yz = ''
  form.target_type_ycf_yz = ''
  form.target_id_ycf_yz = ''
  form.status_ycf_yz = 'active'
}
function edit(item) {
  form.id_ycf_yz = item.id_ycf_yz
  form.title_ycf_yz = item.title_ycf_yz
  form.content_ycf_yz = item.content_ycf_yz
  form.type_ycf_yz = item.type_ycf_yz
  form.publish_by_ycf_yz = item.publish_by_ycf_yz
  form.target_type_ycf_yz = item.target_type_ycf_yz
  form.target_id_ycf_yz = item.target_id_ycf_yz
  form.status_ycf_yz = item.status_ycf_yz
  showEdit.value = true
}
async function add() {
  const res = await fetch('/api/notices_ycf_yz', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      title_ycf_yz: form.title_ycf_yz,
      content_ycf_yz: form.content_ycf_yz,
      type_ycf_yz: form.type_ycf_yz,
      publish_by_ycf_yz: form.publish_by_ycf_yz,
      target_type_ycf_yz: form.target_type_ycf_yz,
      target_id_ycf_yz: form.target_id_ycf_yz,
      status_ycf_yz: form.status_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '新增成功';
    close();
    fetchNotices();
  } else {
    msg.value = data.msg_ycf_yz || '新增失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
async function update() {
  const res = await fetch('/api/notices_ycf_yz', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      id_ycf_yz: form.id_ycf_yz,
      title_ycf_yz: form.title_ycf_yz,
      content_ycf_yz: form.content_ycf_yz,
      type_ycf_yz: form.type_ycf_yz,
      publish_by_ycf_yz: form.publish_by_ycf_yz,
      target_type_ycf_yz: form.target_type_ycf_yz,
      target_id_ycf_yz: form.target_id_ycf_yz,
      status_ycf_yz: form.status_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '修改成功';
    close();
    fetchNotices();
  } else {
    msg.value = data.msg_ycf_yz || '修改失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  const res = await fetch(`/api/notices_ycf_yz/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchNotices();
  } else {
    msg.value = data.msg_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
</script>

<style scoped>
.notice-mgr-card {
  max-width: 1200px;
  margin: 0 auto;
}
.notice-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.notice-table th, .notice-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.notice-table .content-cell {
  max-width: 220px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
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
  width: 80px;
  font-weight: 600;
  color: #333;
}
.form-row input, .form-row textarea, .form-row select {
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