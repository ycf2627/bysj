<template>
  <div>
    <div class="swap-card">
      <h3>调宿申请</h3>
      <form @submit.prevent="submitSwap">
        <div class="form-row">
          <label>当前宿舍：</label>
          <input :value="currentDorm" disabled style="background: #f3f3f3" />
        </div>
        <div class="form-row">
          <label for="target_dorm_id_ycf_yz">目标宿舍：</label>
          <select v-model="target_dorm_id_ycf_yz" id="target_dorm_id_ycf_yz" required>
            <option value="" disabled>请选择目标宿舍</option>
            <option 
              v-for="dorm in dormOptions" 
              :key="dorm.id_ycf_yz" 
              :value="dorm.id_ycf_yz"
              :disabled="dorm.occupied_ycf_yz >= dorm.capacity_ycf_yz"
            >
              {{ dorm.building_ycf_yz + '-' + dorm.room_ycf_yz }} (已住{{ dorm.occupied_ycf_yz }}/{{ dorm.capacity_ycf_yz }}人)
            </option>
          </select>
        </div>
        <div class="form-row">
          <label for="reason_ycf_yz">申请原因：</label>
          <textarea
            v-model="reason_ycf_yz"
            id="reason_ycf_yz"
            rows="3"
            required
            placeholder="请填写调宿原因"
          ></textarea>
        </div>
        <button type="submit" :disabled="submitted_ycf_yz">
          {{ submitted_ycf_yz ? "已提交" : "提交申请" }}
        </button>
        <span v-if="msg" class="msg">{{ msg }}</span>
      </form>
    </div>
    <div class="swap-history">
      <h3>历史调宿申请</h3>
      <table class="swap-table">
        <thead>
          <tr>
            <th>当前宿舍</th>
            <th>目标宿舍</th>
            <th>原因</th>
            <th>状态</th>
            <th>提交时间</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in swapList" :key="item.id_ycf_yz">
            <td>{{ item.current_dorm_name_ycf_yz || item.current_dorm_id_ycf_yz }}</td>
            <td>{{ item.target_dorm_name_ycf_yz || item.target_dorm_id_ycf_yz }}</td>
            <td>{{ item.reason_ycf_yz }}</td>
            <td>
              <span :class="'status-' + item.status_ycf_yz">{{ statusMap[item.status_ycf_yz] || item.status_ycf_yz }}</span>
              <button v-if="item.status_ycf_yz === 'pending'" @click="cancelSwap(item)" style="margin-left:8px;color:#e74c3c;background:none;border:none;cursor:pointer;">取消</button>
            </td>
            <td>{{ formatTime(item.created_at_ycf_yz) }}</td>
          </tr>
          <tr v-if="swapList.length === 0">
            <td colspan="5" style="text-align: center; color: #aaa">
              暂无调宿申请记录
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useUserStore } from "../stores/user";
import axios from "axios";

const userStore = useUserStore();
const target_dorm_id_ycf_yz = ref("");
const reason_ycf_yz = ref("");
const submitted_ycf_yz = ref(false);
const msg = ref("");
const currentDorm = ref("");
const swapList = ref([]);
const dormOptions = ref([]);

const statusMap = {
  pending: "待审核",
  approved: "已通过",
  rejected: "已拒绝",
  processing: "处理中",
  finished: "已完成",
  canceled: "已取消",
  "": "待审核",
};

async function fetchCurrentDorm() {
  try {
    const studentId = localStorage.getItem('student_id_ycf_yz');
    if (!studentId) {
      currentDorm.value = "未登录";
      return;
    }
    const res = await axios.get(`/api/students/studentId/${studentId}`);
    if (!res.data || !res.data.data_ycf_yz) {
      currentDorm.value = "获取失败";
      return;
    }
    const dormId = res.data.data_ycf_yz.dorm_id_ycf_yz;
    if (dormId) {
      const dormRes = await axios.get(`/api/dorms/${dormId}`);
      if (!dormRes.data || !dormRes.data.data_ycf_yz) {
        currentDorm.value = "获取失败";
        return;
      }
      currentDorm.value =
        dormRes.data.data_ycf_yz.building_ycf_yz + "-" + dormRes.data.data_ycf_yz.room_ycf_yz;
    } else {
      currentDorm.value = "未分配";
    }
  } catch (e) {
    currentDorm.value = "获取失败";
  }
}

async function fetchSwapList() {
  try {
    const studentId = localStorage.getItem('student_id_ycf_yz');
    if (!studentId) {
      swapList.value = [];
      return;
    }
    // 先查主键id
    const stuRes = await axios.get(`/api/students/studentId/${studentId}`);
    if (!stuRes.data || !stuRes.data.data_ycf_yz) {
      swapList.value = [];
      return;
    }
    const studentPkId = stuRes.data.data_ycf_yz.id_ycf_yz;
    // 用主键id查历史
    const res = await axios.get(
      `/api/dorm_swap_applications_ycf_yz/student/${studentPkId}`
    );
    swapList.value = res.data.data_ycf_yz || [];
  } catch (e) {
    swapList.value = [];
  }
}

async function fetchDormOptions() {
  const res = await axios.get('/api/dorms');
  if (res.data && res.data.data_ycf_yz) {
    // Filter out dorms that are full (occupied >= capacity)
    dormOptions.value = res.data.data_ycf_yz.filter(dorm => dorm.occupied_ycf_yz < dorm.capacity_ycf_yz);
  }
}

async function submitSwap() {
  if (!target_dorm_id_ycf_yz.value || !reason_ycf_yz.value) {
    msg.value = "请填写完整信息";
    return;
  }
  try {
    const studentId = localStorage.getItem('student_id_ycf_yz');
    if (!studentId) {
      msg.value = "用户未登录，请重新登录";
      return;
    }
    // 获取当前宿舍id
    const stuRes = await axios.get(`/api/students/studentId/${studentId}`);
    if (!stuRes.data || !stuRes.data.data_ycf_yz) {
      msg.value = "获取学生信息失败";
      return;
    }
    const studentPkId = stuRes.data.data_ycf_yz.id_ycf_yz;
    const currentDormId = stuRes.data.data_ycf_yz.dorm_id_ycf_yz;
    if (!currentDormId) {
      msg.value = "未分配宿舍，无法调宿";
      return;
    }
    // 校验是否有待审核的调宿申请
    if (swapList.value.some(item => item.status_ycf_yz === 'pending')) {
      msg.value = '有待审核的调宿申请，不能重复提交';
      return;
    }
    const payload = {
      student_id_ycf_yz: studentPkId,
      current_dorm_id_ycf_yz: currentDormId,
      target_dorm_id_ycf_yz: Number(target_dorm_id_ycf_yz.value),
      reason_ycf_yz: reason_ycf_yz.value,
    };
    const res = await axios.post("/api/dorm_swap_applications_ycf_yz", payload);
    if (res.data.code_ycf_yz === 200) {
      submitted_ycf_yz.value = true;
      msg.value = "调宿申请已提交！";
      target_dorm_id_ycf_yz.value = "";
      reason_ycf_yz.value = "";
      fetchSwapList();
    } else {
      msg.value = res.data.msg_ycf_yz || "提交失败";
    }
  } catch (e) {
    msg.value = "提交失败，请稍后重试";
  }
}

async function cancelSwap(item) {
  if (!confirm('确定要撤销该调宿申请吗？')) return;
  try {
    const res = await fetch(`/api/dorm_swap_applications_ycf_yz/${item.id_ycf_yz}/status`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ status_ycf_yz: 'canceled' })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      msg.value = '撤销成功';
      fetchSwapList();
    } else {
      msg.value = data.msg_ycf_yz || '撤销失败';
    }
  } catch (e) {
    msg.value = '撤销失败，请稍后重试';
  }
}

function formatTime(time) {
  if (!time) return '-';
  const t = new Date(time);
  return t.toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', hour12: false
  });
}

onMounted(() => {
  fetchCurrentDorm();
  fetchSwapList();
  fetchDormOptions();
});
</script>

<style scoped>
.swap-card {
  max-width: 420px;
  margin: 0 auto;
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.06);
  padding: 32px 28px 24px 28px;
}
.swap-history {
  max-width: 700px;
  margin: 32px auto 0 auto;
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
input,
textarea {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 16px;
  transition: border 0.2s;
}
input:focus,
textarea:focus {
  border: 1.5px solid #42b983;
  outline: none;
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
.msg {
  margin-left: 18px;
  color: #42b983;
  font-size: 15px;
}
.swap-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.swap-table th,
.swap-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
}
.swap-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.status-pending {
  color: #e67e22;
  font-weight: 600;
}
.status-approved {
  color: #42b983;
  font-weight: 600;
}
.status-rejected {
  color: #e74c3c;
  font-weight: 600;
}
.status-processing {
  color: #2980b9;
  font-weight: 600;
}
.status-finished {
  color: #2ecc71;
  font-weight: 600;
}
</style>
