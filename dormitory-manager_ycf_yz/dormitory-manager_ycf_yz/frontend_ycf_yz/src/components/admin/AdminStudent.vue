<template>
  <div class="student-mgr-card">
    <h3>学生管理</h3>
    <button class="add-btn" @click="showAdd_ycf_yz = true">新增学生</button>
    <input v-model="search_ycf_yz" placeholder="搜索姓名/学号" class="search-input" />
    <table class="student-table">
      <thead>
        <tr>
          <th>学号</th>
          <th>姓名</th>
          <th>班级</th>
          <th>手机号</th>
          <th>宿舍</th>
          <th>性别</th>
          <th>邮箱</th>
          <th>状态</th>
          <th>创建时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in filteredStudents_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.student_id_ycf_yz }}</td>
          <td>{{ item.name_ycf_yz }}</td>
          <td>{{ item.class_ycf_yz }}</td>
          <td>{{ item.phone_ycf_yz }}</td>
          <td>{{ dormMap_ycf_yz[item.dorm_id_ycf_yz] || '-' }}</td>
          <td>{{ item.gender_ycf_yz }}</td>
          <td>{{ item.email_ycf_yz }}</td>
          <td>{{ item.status_ycf_yz === 'active' ? '在读' : (item.status_ycf_yz === 'inactive' ? '非在读' : item.status_ycf_yz) }}</td>
          <td>{{ item.created_at_ycf_yz }}</td>
          <td>
            <button class="edit-btn" @click="edit(item)">编辑</button>
            <button class="del-btn" @click="del(item)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
    <!-- 新增/编辑弹窗 -->
    <div v-if="showAdd_ycf_yz || showEdit_ycf_yz" class="modal-bg">
      <div class="modal-card">
        <h4>{{ showAdd_ycf_yz ? '新增' : '编辑' }}学生</h4>
        <form @submit.prevent="showAdd_ycf_yz ? add() : update()">
          <div class="form-row">
            <label>学号：</label>
            <input v-model="form_ycf_yz.student_id_ycf_yz" required :readonly="showEdit_ycf_yz" />
          </div>
          <div class="form-row">
            <label>姓名：</label>
            <input v-model="form_ycf_yz.name_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>班级：</label>
            <input v-model="form_ycf_yz.class_ycf_yz" required />
          </div>
          <div v-if="showAdd_ycf_yz" class="form-row">
            <label>密码：</label>
            <input v-model="form_ycf_yz.password_ycf_yz" required type="text" />
          </div>
          <div v-if="showEdit_ycf_yz" class="form-row">
            <label>密码：</label>
            <input v-model="form_ycf_yz.password_ycf_yz" readonly type="text" style="background:#f5f5f5;" />
          </div>
          <div class="form-row">
            <label>宿舍：</label>
            <select v-model="form_ycf_yz.dorm_id_ycf_yz">
              <option v-for="dorm_ycf_yz in dormList_ycf_yz" :key="dorm_ycf_yz.dorm_id_ycf_yz" :value="dorm_ycf_yz.dorm_id_ycf_yz" :disabled="dorm_ycf_yz.occupied_ycf_yz >= dorm_ycf_yz.capacity_ycf_yz">
                {{ dorm_ycf_yz.building_ycf_yz + '-' + dorm_ycf_yz.room_ycf_yz }}（{{ dorm_ycf_yz.occupied_ycf_yz }}/{{ dorm_ycf_yz.capacity_ycf_yz }}）
                <span v-if="dorm_ycf_yz.occupied_ycf_yz >= dorm_ycf_yz.capacity_ycf_yz">（已满）</span>
              </option>
            </select>
          </div>
          <div class="form-row">
            <label>性别：</label>
            <select v-model="form_ycf_yz.gender_ycf_yz">
              <option value="男">男</option>
              <option value="女">女</option>
            </select>
          </div>
          <div v-if="showEdit_ycf_yz" class="form-row">
            <label>手机号：</label>
            <input v-model="form_ycf_yz.phone_ycf_yz" />
          </div>
          <div v-if="showEdit_ycf_yz" class="form-row">
            <label>邮箱：</label>
            <input v-model="form_ycf_yz.email_ycf_yz" />
          </div>
          <div class="form-row">
            <label>状态：</label>
            <select v-model="form_ycf_yz.status_ycf_yz">
              <option value="active">在读</option>
              <option value="inactive">非在读</option>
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
        <p>学号：{{ delItem.student_id_ycf_yz }}，姓名：{{ delItem.name_ycf_yz }}</p>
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
const students_ycf_yz = ref([])
const showAdd_ycf_yz = ref(false)
const showEdit_ycf_yz = ref(false)
const delItem = ref(null)
const msg = ref('')
const search_ycf_yz = ref('')
const form_ycf_yz = ref({
  student_id_ycf_yz: '',
  name_ycf_yz: '',
  class_ycf_yz: '',
  password_ycf_yz: '',
  dorm_id_ycf_yz: null,
  gender_ycf_yz: '男',
  status_ycf_yz: 'active'
})
const dormList_ycf_yz = ref([])
const dormMap_ycf_yz = ref({})
const filteredStudents_ycf_yz = computed(() => {
  if (!search_ycf_yz.value) return students_ycf_yz.value
  const s = search_ycf_yz.value.toLowerCase()
  return students_ycf_yz.value.filter(
    l =>
      (l.student_id_ycf_yz && String(l.student_id_ycf_yz).includes(s)) ||
      (l.name_ycf_yz && l.name_ycf_yz.toLowerCase().includes(s))
  )
})
// 获取所有学生
async function fetchStudents_ycf_yz() {
  try {
    const res_ycf_yz = await fetch('/api/students')
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      students_ycf_yz.value = data_ycf_yz.data_ycf_yz
    }
  } catch (e_ycf_yz) {
    console.error('获取学生列表失败:', e_ycf_yz)
  }
}
// 获取所有宿舍（带当前人数）
async function fetchDorms_ycf_yz() {
  try {
    // 获取宿舍统计，包含 occupied_ycf_yz
    const res_ycf_yz = await fetch('/api/dorms/statistics')
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      dormList_ycf_yz.value = data_ycf_yz.data_ycf_yz
      const map = {}
      data_ycf_yz.data_ycf_yz.forEach(dorm_ycf_yz => {
        map[dorm_ycf_yz.dorm_id_ycf_yz] = `${dorm_ycf_yz.building_ycf_yz}-${dorm_ycf_yz.room_ycf_yz}`
      })
      dormMap_ycf_yz.value = map
    }
  } catch (e_ycf_yz) {
    console.error('获取宿舍列表失败:', e_ycf_yz)
  }
}
onMounted(async () => {
  await fetchStudents_ycf_yz();
  await fetchDorms_ycf_yz();
})
function close() {
  showAdd_ycf_yz.value = false
  showEdit_ycf_yz.value = false
  form_ycf_yz.value = {
    student_id_ycf_yz: '',
    name_ycf_yz: '',
    class_ycf_yz: '',
    password_ycf_yz: '',
    dorm_id_ycf_yz: null,
    gender_ycf_yz: '男',
    status_ycf_yz: 'active'
  }
}
function edit(item_ycf_yz) {
  form_ycf_yz.value = { ...item_ycf_yz }
  showEdit_ycf_yz.value = true
}
async function add() {
  // 校验宿舍是否已满
  const dorm = dormList_ycf_yz.value.find(d => d.dorm_id_ycf_yz === form_ycf_yz.value.dorm_id_ycf_yz)
  if (dorm && dorm.occupied_ycf_yz >= dorm.capacity_ycf_yz) {
    msg.value = '该宿舍已满，请选择其他宿舍';
    setTimeout(()=>msg.value='', 1500)
    return;
  }
  try {
    const res_ycf_yz = await fetch('/api/students', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form_ycf_yz.value)
    })
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      msg.value = '新增成功';
      close();
      fetchStudents_ycf_yz();
    } else {
      msg.value = data_ycf_yz.message_ycf_yz || '新增失败';
    }
  } catch (e_ycf_yz) {
    console.error('添加失败:', e_ycf_yz)
  }
  setTimeout(()=>msg.value='', 1500)
}
async function update() {
  if (!form_ycf_yz.value.phone_ycf_yz) {
    msg.value = '手机号不能为空';
    setTimeout(()=>msg.value='', 1500);
    return;
  }
  try {
    const res_ycf_yz = await fetch(`/api/students/${form_ycf_yz.value.id_ycf_yz}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form_ycf_yz.value)
    })
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      msg.value = '修改成功';
      close();
      fetchStudents_ycf_yz();
    } else {
      msg.value = data_ycf_yz.message_ycf_yz || '修改失败';
    }
  } catch (e_ycf_yz) {
    console.error('更新失败:', e_ycf_yz)
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item_ycf_yz) {
  delItem.value = item_ycf_yz
}
async function doDel() {
  if (!confirm(`确定要删除学生 ${delItem.value.name_ycf_yz} 吗？`)) return
  try {
    const res_ycf_yz = await fetch(`/api/students/${delItem.value.id_ycf_yz}`, {
      method: 'DELETE'
    })
    const data_ycf_yz = await res_ycf_yz.json()
    if (data_ycf_yz.code_ycf_yz === 200) {
      msg.value = '删除成功';
      delItem.value = null;
      fetchStudents_ycf_yz();
    } else {
      msg.value = data_ycf_yz.message_ycf_yz || '删除失败';
    }
  } catch (e_ycf_yz) {
    console.error('删除失败:', e_ycf_yz)
  }
  setTimeout(()=>msg.value='', 1500)
}
</script>

<style scoped>
.student-mgr-card {
  max-width: 1100px;
  margin: 0 auto;
}
.add-btn {
  margin-bottom: 16px;
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 8px 22px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
}
.add-btn:hover {
  background: #369870;
}
.search-input {
  margin-bottom: 12px;
  padding: 6px 12px;
  border-radius: 4px;
  border: 1px solid #ccc;
  width: 220px;
}
.student-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.student-table th, .student-table td {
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
  width: 80px;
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
</style> 