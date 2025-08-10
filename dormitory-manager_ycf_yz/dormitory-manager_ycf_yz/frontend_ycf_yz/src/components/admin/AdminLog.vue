<template>
  <div class="log-mgr-card">
    <h3>操作日志</h3>
    <table class="log-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>操作人ID</th>
          <th>操作类型</th>
          <th>操作内容</th>
          <th>IP地址</th>
          <th>操作时间</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in logs_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.id_ycf_yz }}</td>
          <td>{{ item.operator_id_ycf_yz }}</td>
          <td>{{ item.operation_type_ycf_yz }}</td>
          <td class="content-cell">{{ item.operation_content_ycf_yz }}</td>
          <td>{{ item.ip_address_ycf_yz }}</td>
          <td>{{ item.created_at_ycf_yz }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
const logs_ycf_yz = ref([])
// 获取操作日志
async function fetchLogs() {
  const res = await fetch('/api/operation_logs_ycf_yz')
  const data = await res.json()
  if (data.code === 200) logs_ycf_yz.value = data.data
}
onMounted(fetchLogs)
</script>

<style scoped>
.log-mgr-card {
  max-width: 1100px;
  margin: 0 auto;
}
.log-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.log-table th, .log-table td {
  border: 1px solid #e5e7eb;
  padding: 8px 10px;
  text-align: center;
}
.log-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.log-table .content-cell {
  max-width: 220px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style> 