<template>
  <div class="item-card">
    <h2>物品管理</h2>
    <div class="register-section">
      <h3>物品登记</h3>
      <div class="form-row">
        <label>物品名称：</label>
        <input v-model="itemName_ycf_yz" placeholder="如 电扇" />
      </div>
      <div class="form-row">
        <label>数量：</label>
        <input v-model.number="itemCount_ycf_yz" type="number" min="1" />
      </div>
      <button @click="registerItem" :disabled="loading_ycf_yz || !itemName_ycf_yz || !itemCount_ycf_yz">{{ loading_ycf_yz ? '登记中...' : '登记' }}</button>
      <span v-if="msg_ycf_yz" :class="['msg', msgType_ycf_yz]">{{ msg_ycf_yz }}</span>
    </div>

    <div class="list-section">
      <h3>宿舍物品列表</h3>
      <table class="item-table">
        <thead>
          <tr>
            <th>名称</th>
            <th>数量</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in itemList_ycf_yz" :key="item.id_ycf_yz">
            <td>{{ item.name_ycf_yz }}</td>
            <td>{{ item.count_ycf_yz }}</td>
            <td>{{ item.status_ycf_yz === 'available' ? '可借用' : '借出中' }}</td>
            <td>
              <button v-if="item.status_ycf_yz === 'available'" @click="borrowItem(item)">借用</button>
              <button v-else @click="returnItem(item)">归还</button>
            </td>
          </tr>
          <tr v-if="itemList_ycf_yz.length === 0">
            <td colspan="4" class="empty-tip">暂无物品</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="history-section">
      <h3>我的借用历史</h3>
      <table class="history-table">
        <thead>
          <tr>
            <th>物品名称</th>
            <th>借用时间</th>
            <th>归还时间</th>
            <th>状态</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="h in borrowHistory_ycf_yz" :key="h.id_ycf_yz">
            <td>{{ h.name_ycf_yz }}</td>
            <td>{{ formatTime(h.borrow_time_ycf_yz) }}</td>
            <td>{{ h.return_time_ycf_yz ? formatTime(h.return_time_ycf_yz) : '未归还' }}</td>
            <td>{{ h.status_ycf_yz === 'returned' ? '已归还' : '借用中' }}</td>
          </tr>
          <tr v-if="borrowHistory_ycf_yz.length === 0">
            <td colspan="4" class="empty-tip">暂无借用记录</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const itemName_ycf_yz = ref('');
const itemCount_ycf_yz = ref(1);
const loading_ycf_yz = ref(false);
const msg_ycf_yz = ref('');
const msgType_ycf_yz = ref('success');
const itemList_ycf_yz = ref([]);
const borrowHistory_ycf_yz = ref([]);

function formatTime(time) {
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', hour12: false
  });
}
function showMsg(text, type = 'success') {
  msg_ycf_yz.value = text;
  msgType_ycf_yz.value = type;
  setTimeout(() => { msg_ycf_yz.value = ''; }, 3000);
}

async function registerItem() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    return;
  }
  loading_ycf_yz.value = true;
  try {
    const stuRes = await fetch(`/api/students/studentId/${studentId}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz !== 200 || !stuData.data_ycf_yz) {
      showMsg('获取宿舍信息失败', 'error');
      return;
    }
    // 统一获取宿舍ID字段，确保为数字类型且字段名为 dorm_id_ycf_yz
    const dorm_id_ycf_yz = stuData.data_ycf_yz.dorm_id_ycf_yz || stuData.data_ycf_yz.dormId_ycf_yz;
    if (!dorm_id_ycf_yz) {
      showMsg('未分配宿舍，无法登记物品', 'error');
      return;
    }
    const res = await fetch('/api/items_ycf_yz', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        dorm_id_ycf_yz: Number(dorm_id_ycf_yz),
        name_ycf_yz: itemName_ycf_yz.value,
        count_ycf_yz: itemCount_ycf_yz.value
      })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg('登记成功！');
      itemName_ycf_yz.value = '';
      itemCount_ycf_yz.value = 1;
      fetchItemList();
    } else {
      showMsg(data.msg_ycf_yz || '登记失败', 'error');
    }
  } catch (e) {
    showMsg('登记失败，请稍后重试', 'error');
  } finally {
    loading_ycf_yz.value = false;
  }
}

async function fetchItemList() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    return;
  }
  const stuRes = await fetch(`/api/students/studentId/${studentId}`);
  const stuData = await stuRes.json();
  if (stuData.code_ycf_yz === 200 && stuData.data_ycf_yz) {
    const dormId = stuData.data_ycf_yz.dormId_ycf_yz;
    if (!dormId) {
      showMsg('未分配宿舍', 'error');
      return;
    }
    const res = await fetch(`/api/items_ycf_yz/dorm/${dormId}`);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      itemList_ycf_yz.value = data.data_ycf_yz;
    }
  }
}

async function borrowItem(item) {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    return;
  }
  loading_ycf_yz.value = true;
  try {
    const res = await fetch(`/api/items_ycf_yz/borrow`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ item_id_ycf_yz: item.id_ycf_yz, student_id_ycf_yz: studentId })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg('借用成功！');
      fetchItemList();
      fetchBorrowHistory();
    } else {
      showMsg(data.msg_ycf_yz || '借用失败', 'error');
    }
  } catch (e) {
    showMsg('借用失败，请稍后重试', 'error');
  } finally {
    loading_ycf_yz.value = false;
  }
}

async function returnItem(item) {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    return;
  }
  loading_ycf_yz.value = true;
  try {
    const res = await fetch(`/api/items_ycf_yz/return`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ item_id_ycf_yz: item.id_ycf_yz, student_id_ycf_yz: studentId })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg('归还成功！');
      fetchItemList();
      fetchBorrowHistory();
    } else {
      showMsg(data.msg_ycf_yz || '归还失败', 'error');
    }
  } catch (e) {
    showMsg('归还失败，请稍后重试', 'error');
  } finally {
    loading_ycf_yz.value = false;
  }
}

async function fetchBorrowHistory() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) return;
  const res = await fetch(`/api/items_ycf_yz/borrow/history/${studentId}`);
  const data = await res.json();
  if (data.code_ycf_yz === 200) {
    borrowHistory_ycf_yz.value = data.data_ycf_yz;
  }
}

onMounted(() => {
  fetchItemList();
  fetchBorrowHistory();
});
</script>

<style scoped>
.item-card {
  max-width: 900px;
  margin: 0 auto;
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.06);
  padding: 32px 28px 24px 28px;
}
h2 {
  text-align: center;
  margin-bottom: 24px;
  color: #222;
  font-weight: 700;
}
h3 {
  margin: 32px 0 12px 0;
  color: #333;
  font-weight: 600;
}
.register-section {
  margin-bottom: 32px;
  background: #f5f7fa;
  border-radius: 8px;
  padding: 18px 16px;
}
.form-row {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 14px;
}
.form-row label {
  width: 90px;
  color: #555;
  font-size: 15px;
  flex-shrink: 0;
}
.form-row input[type="text"], .form-row input[type="number"] {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 15px;
}
button {
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 10px 18px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
  margin-right: 8px;
}
button:disabled {
  background: #a8d5c2;
  cursor: not-allowed;
}
.msg {
  text-align: center;
  font-size: 15px;
}
.msg.success {
  color: #42b983;
}
.msg.error {
  color: #f56c6c;
}
.item-table, .history-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.item-table th, .item-table td, .history-table th, .history-table td {
  padding: 10px 8px;
  border-bottom: 1px solid #eee;
  text-align: left;
}
.item-table th, .history-table th {
  background: #f5f5f5;
  font-weight: 600;
}
.empty-tip {
  text-align: center;
  color: #909399;
  padding: 18px;
}
</style> 