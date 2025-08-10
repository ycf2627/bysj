<template>
  <div class="repair-list-card">
    <h3>报修进度</h3>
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
            <span :class="'status-' + item.status_ycf_yz">{{
              statusMap[item.status_ycf_yz] || item.status_ycf_yz
            }}</span>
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
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useUserStore } from "../stores/user";
import axios from "axios";

const userStore = useUserStore();
const repairs_ycf_yz = ref([]);
const statusMap = {
  pending: "待处理",
  processing: "维修中",
  finished: "已完成",
};
const userNo_ycf_yz = ref(localStorage.getItem('student_id_ycf_yz'));

const fetchRepairs = async () => {
  try {
    if (!userNo_ycf_yz.value) {
      repairs_ycf_yz.value = [];
      return;
    }
    // 先查主键ID
    const stuRes = await axios.get(`/api/students/studentId/${userNo_ycf_yz.value}`);
    const stuData = stuRes.data.data || stuRes.data.data_ycf_yz;
    if (!stuData || !stuData.id_ycf_yz) {
      repairs_ycf_yz.value = [];
      return;
    }
    const studentId_ycf_yz = stuData.id_ycf_yz;
    // 再查报修记录
    const response = await axios.get(`/api/repairs_ycf_yz/student/${studentId_ycf_yz}`);
    repairs_ycf_yz.value = response.data.data || response.data.data_ycf_yz || [];
  } catch (error) {
    repairs_ycf_yz.value = [];
    console.error("获取报修记录失败:", error);
  }
};

onMounted(() => {
  fetchRepairs();
});
</script>

<style scoped>
.repair-list-card {
  max-width: 700px;
  margin: 0 auto;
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
.status-pending {
  color: #e67e22;
  font-weight: 600;
}
.status-processing {
  color: #2980b9;
  font-weight: 600;
}
.status-finished {
  color: #42b983;
  font-weight: 600;
}
</style>
