<template>
  <div class="quit-card">
    <h2>退宿申请</h2>
    <div class="quit-form">
      <div class="form-row">
        <label>退宿理由：</label>
        <textarea v-model="reason_ycf_yz" rows="3" placeholder="请填写退宿理由"></textarea>
      </div>
      <button @click="submitQuit" :disabled="loading_ycf_yz || !reason_ycf_yz">
        {{ loading_ycf_yz ? '提交中...' : '提交申请' }}
      </button>
      <span v-if="msg_ycf_yz" :class="['msg', msgType_ycf_yz]">{{ msg_ycf_yz }}</span>
    </div>

    <h3>历史退宿申请</h3>
    <table class="quit-table">
      <thead>
        <tr>
          <th>理由</th>
          <th>申请时间</th>
          <th>状态</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in quitList_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.reason_ycf_yz }}</td>
          <td>{{ formatTime(item.created_at_ycf_yz) }}</td>
          <td>
            {{ statusText(item.status_ycf_yz) }}
            <button v-if="item.status_ycf_yz === 'pending'" @click="cancelQuit(item)" style="margin-left:8px;color:#e74c3c;background:none;border:none;cursor:pointer;">取消</button>
          </td>
        </tr>
        <tr v-if="quitList_ycf_yz.length === 0">
          <td colspan="3" class="empty-tip">暂无申请记录</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const reason_ycf_yz = ref('');
const loading_ycf_yz = ref(false);
const msg_ycf_yz = ref('');
const msgType_ycf_yz = ref('success');
const quitList_ycf_yz = ref([]);

function formatTime(time) {
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', hour12: false
  });
}
function statusText(status) {
  if (status === 'pending') return '待审核';
  if (status === 'approved') return '已通过';
  if (status === 'rejected') return '已拒绝';
  if (status === 'canceled') return '已取消';
  return status;
}
function showMsg(text, type = 'success') {
  msg_ycf_yz.value = text;
  msgType_ycf_yz.value = type;
  setTimeout(() => { msg_ycf_yz.value = ''; }, 3000);
}

async function submitQuit() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    return;
  }
  loading_ycf_yz.value = true;
  try {
    // 先查主键id
    const stuRes = await fetch(`/api/students/studentId/${studentId}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz !== 200 || !stuData.data_ycf_yz) {
      showMsg('获取学生信息失败', 'error');
      loading_ycf_yz.value = false;
      return;
    }
    const studentPkId = stuData.data_ycf_yz.id_ycf_yz;
    const dormId = stuData.data_ycf_yz.dorm_id_ycf_yz;
    // 校验是否有待审核的申请
    if (quitList_ycf_yz.value.some(item => item.status_ycf_yz === 'pending')) {
      showMsg('有待审核的退宿申请，不能重复提交', 'error');
      return;
    }
    const res = await fetch('/api/dorm_quit_applications_ycf_yz', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        student_id_ycf_yz: studentPkId,
        dorm_id_ycf_yz: dormId,
        reason_ycf_yz: reason_ycf_yz.value
      })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg('申请已提交！');
      reason_ycf_yz.value = '';
      fetchQuitList();
    } else {
      showMsg(data.msg_ycf_yz || '提交失败', 'error');
    }
  } catch (e) {
    showMsg('提交失败，请稍后重试', 'error');
  } finally {
    loading_ycf_yz.value = false;
  }
}

async function fetchQuitList() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg('未登录', 'error');
    quitList_ycf_yz.value = [];
    return;
  }
  try {
    // 先查主键id
    const stuRes = await fetch(`/api/students/studentId/${studentId}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz !== 200 || !stuData.data_ycf_yz) {
      quitList_ycf_yz.value = [];
      return;
    }
    const studentPkId = stuData.data_ycf_yz.id_ycf_yz;
    const res = await fetch(`/api/dorm_quit_applications_ycf_yz/student/${studentPkId}`);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      quitList_ycf_yz.value = data.data_ycf_yz;
    }
  } catch (e) {
    quitList_ycf_yz.value = [];
  }
}

async function cancelQuit(item) {
  if (!confirm('确定要撤销该退宿申请吗？')) return;
  try {
    const res = await fetch(`/api/dorm_quit_applications_ycf_yz/${item.id_ycf_yz}/status`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ status_ycf_yz: 'canceled' })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg('撤销成功');
      fetchQuitList();
    } else {
      showMsg(data.msg_ycf_yz || '撤销失败', 'error');
    }
  } catch (e) {
    showMsg('撤销失败，请稍后重试', 'error');
  }
}

onMounted(fetchQuitList);
</script>

<style scoped>
.quit-card {
  max-width: 700px;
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
.quit-form {
  margin-bottom: 32px;
  display: flex;
  flex-direction: column;
  gap: 18px;
}
.form-row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
}
.form-row label {
  width: 90px;
  color: #555;
  font-size: 15px;
  flex-shrink: 0;
}
.form-row textarea {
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
  padding: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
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
.quit-table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 16px;
}
.quit-table th, .quit-table td {
  padding: 10px 8px;
  border-bottom: 1px solid #eee;
  text-align: left;
}
.quit-table th {
  background: #f5f5f5;
  font-weight: 600;
}
.empty-tip {
  text-align: center;
  color: #909399;
  padding: 18px;
}
</style> 