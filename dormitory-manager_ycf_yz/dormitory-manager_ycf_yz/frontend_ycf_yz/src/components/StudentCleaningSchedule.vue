<template>
  <div class="schedule-card">
    <h3>卫生排班表</h3>
    <table class="schedule-table">
      <thead>
        <tr>
          <th>日期</th>
          <th>值日生</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in schedule_ycf_yz" :key="item.date_ycf_yz">
          <td>{{ item.date_ycf_yz }}</td>
          <td>{{ item.student_name_ycf_yz }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref } from 'vue';
// 示例数据，后续可对接后端API
const schedule_ycf_yz = ref([
  { date_ycf_yz: '2024-06-10', student_name_ycf_yz: '张三' },
  { date_ycf_yz: '2024-06-11', student_name_ycf_yz: '李四' },
  { date_ycf_yz: '2024-06-12', student_name_ycf_yz: '王五' },
  { date_ycf_yz: '2024-06-13', student_name_ycf_yz: '张三' }
]);
</script>

<style scoped>
.schedule-card {
  max-width: 420px;
  margin: 0 auto;
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.06);
  padding: 32px 28px 24px 28px;
}
h3 {
  text-align: center;
  margin-bottom: 28px;
  color: #222;
  font-weight: 700;
  letter-spacing: 2px;
}
.schedule-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.schedule-table th, .schedule-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
}
.schedule-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
</style> 