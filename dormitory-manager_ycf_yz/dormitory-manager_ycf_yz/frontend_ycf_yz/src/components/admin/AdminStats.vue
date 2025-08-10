<template>
  <div class="stats-mgr-card">
    <h3>数据统计</h3>
    <div class="stats-section">
      <h4>晚归率统计</h4>
      <table class="stats-table">
        <thead>
          <tr>
            <th>宿舍ID</th>
            <th>宿舍楼</th>
            <th>房间号</th>
            <th>学生人数</th>
            <th>晚归人数</th>
            <th>晚归率</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in lateStats_ycf_yz" :key="item.dorm_id_ycf_yz">
            <td>{{ item.dorm_id_ycf_yz }}</td>
            <td>{{ item.building_ycf_yz }}</td>
            <td>{{ item.room_ycf_yz }}</td>
            <td>{{ item.total_students_ycf_yz }}</td>
            <td>{{ item.late_students_ycf_yz }}</td>
            <td>{{ (item.late_rate_ycf_yz * 100).toFixed(1) }}%</td>
          </tr>
        </tbody>
      </table>
    </div>
    <div class="stats-section">
      <h4>打扫频率统计</h4>
      <table class="stats-table">
        <thead>
          <tr>
            <th>宿舍ID</th>
            <th>宿舍楼</th>
            <th>房间号</th>
            <th>学生人数</th>
            <th>打扫次数</th>
            <th>平均打扫频率</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in cleanStats_ycf_yz" :key="item.dorm_id_ycf_yz">
            <td>{{ item.dorm_id_ycf_yz }}</td>
            <td>{{ item.building_ycf_yz }}</td>
            <td>{{ item.room_ycf_yz }}</td>
            <td>{{ item.total_students_ycf_yz }}</td>
            <td>{{ item.clean_count_ycf_yz }}</td>
            <td>{{ item.clean_rate_ycf_yz }}</td>
          </tr>
        </tbody>
      </table>
    </div>
    <div class="stats-section">
      <h4>宿舍卫生评分</h4>
      <table class="stats-table">
        <thead>
          <tr>
            <th>宿舍ID</th>
            <th>宿舍楼</th>
            <th>房间号</th>
            <th>卫生评分</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in scoreStats_ycf_yz" :key="item.dorm_id_ycf_yz">
            <td>{{ item.dorm_id_ycf_yz }}</td>
            <td>{{ item.building_ycf_yz }}</td>
            <td>{{ item.room_ycf_yz }}</td>
            <td>{{ item.score_ycf_yz }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
const lateStats_ycf_yz = ref([])
const cleanStats_ycf_yz = ref([])
const scoreStats_ycf_yz = ref([])
// 获取晚归率统计
async function fetchLateStats() {
  const res = await fetch('/api/stats/late_rate_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) lateStats_ycf_yz.value = data.data_ycf_yz
}
// 获取打扫频率统计
async function fetchCleanStats() {
  const res = await fetch('/api/stats/clean_rate_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) cleanStats_ycf_yz.value = data.data_ycf_yz
}
// 获取卫生评分统计
async function fetchScoreStats() {
  const res = await fetch('/api/stats/score_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) scoreStats_ycf_yz.value = data.data_ycf_yz
}
onMounted(() => {
  fetchLateStats()
  fetchCleanStats()
  fetchScoreStats()
})
</script>

<style scoped>
.stats-mgr-card {
  max-width: 1200px;
  margin: 0 auto;
}
.stats-section {
  margin-bottom: 38px;
}
.stats-section h4 {
  margin-bottom: 16px;
  color: #222;
  font-weight: 600;
}
.stats-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 8px;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.stats-table th, .stats-table td {
  padding: 10px 8px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
  text-align: center;
}
.stats-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
</style> 