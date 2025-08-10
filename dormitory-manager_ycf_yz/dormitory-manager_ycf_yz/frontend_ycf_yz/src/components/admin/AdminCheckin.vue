// 管理员端归宿登记管理页面
// 表格字段：学生姓名、学号、宿舍号、登记时间、定位信息、状态
// 数据来源：/api/dorm_checks_ycf_yz/list，字段与后端VO严格配对 

<template>
  <div class="checkin-mgr-card">
    <h3>归宿登记管理</h3>
    <table class="checkin-table">
      <thead>
        <tr>
          <th>学生姓名</th>
          <th>学号</th>
          <th>宿舍号</th>
          <th>登记时间</th>
          <th>定位信息</th>
          <th>状态</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in records_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.student_name_ycf_yz }}</td>
          <td>{{ item.student_id_card_ycf_yz }}</td>
          <td>{{ item.dorm_room_ycf_yz }}</td>
          <td>{{ formatTime(item.check_time_ycf_yz) }}</td>
          <td>{{ item.location_ycf_yz || '-' }}</td>
          <td>{{ statusText(item.status_ycf_yz) }}</td>
        </tr>
        <tr v-if="records_ycf_yz.length === 0">
          <td colspan="6" class="empty-tip">暂无登记记录</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
// 管理员端归宿登记管理页面
// 表格字段：学生姓名、学号、宿舍号、登记时间、定位信息、状态
// 数据来源：/api/dorm_checks_ycf_yz/list，字段与后端VO严格配对
import { ref, onMounted } from 'vue'
const records_ycf_yz = ref([])

function formatTime(time) {
  if (!time) return '-';
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', hour12: false
  });
}
function statusText(status) {
  if (status === 'late') return '晚归';
  if (status === 'normal') return '正常';
  return status || '-';
}

// 获取所有归宿登记记录
async function fetchCheckinRecords() {
  const res = await fetch('/api/dorm_checks_ycf_yz/list');
  const data = await res.json();
  if (data.code_ycf_yz === 200) records_ycf_yz.value = data.data_ycf_yz;
}
onMounted(fetchCheckinRecords)
</script>

<style scoped>
.checkin-mgr-card {
  max-width: 1100px;
  margin: 0 auto;
}
.checkin-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.checkin-table th, .checkin-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.checkin-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.empty-tip {
  text-align: center;
  color: #909399;
  padding: 18px;
}
</style> 