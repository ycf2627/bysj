<template>
  <div class="sanitation-container">
    <el-row :gutter="20">
      <!-- 卫生评分 -->
      <el-col :span="24">
        <el-card class="score-card">
          <template #header>
            <div class="card-header">
              <span>卫生评分</span>
              <el-tag :type="getScoreTagType(currentScore)">{{ currentScore }}分</el-tag>
            </div>
          </template>
          <div class="score-details">
            <el-descriptions :column="3" border>
              <el-descriptions-item label="本周平均分">{{ weeklyAverage }}分</el-descriptions-item>
              <el-descriptions-item label="本月平均分">{{ monthlyAverage }}分</el-descriptions-item>
              <el-descriptions-item label="排名">{{ rank }}/{{ totalDorms }}</el-descriptions-item>
            </el-descriptions>
          </div>
        </el-card>
      </el-col>

      <!-- 卫生检查记录 -->
      <el-col :span="24" style="margin-top: 20px;">
        <el-card class="inspection-card">
          <template #header>
            <div class="card-header">
              <span>卫生检查记录</span>
              <el-button type="primary" size="small" @click="refreshInspections">刷新</el-button>
            </div>
          </template>
          <el-table :data="inspections" style="width: 100%">
            <el-table-column prop="check_date_ycf_yz" label="检查日期" width="120"></el-table-column>
            <el-table-column prop="score_ycf_yz" label="得分" width="100">
              <template #default="scope">
                <el-tag :type="getScoreTagType(scope.row.score_ycf_yz)">{{ scope.row.score_ycf_yz }}分</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="inspector_ycf_yz" label="检查人" width="120"></el-table-column>
            <el-table-column prop="comments_ycf_yz" label="评语"></el-table-column>
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button type="text" @click="viewInspectionDetail(scope.row)">查看详情</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>

      <!-- 卫生排班 -->
      <el-col :span="24" style="margin-top: 20px;">
        <el-card class="schedule-card">
          <template #header>
            <div class="card-header">
              <span>卫生排班</span>
              <el-button type="primary" size="small" @click="showScheduleDialog">查看排班表</el-button>
            </div>
          </template>
          <div class="schedule-info">
            <el-alert
              v-if="nextDuty"
              :title="`下次值日：${nextDuty.date} (${nextDuty.student})`"
              type="info"
              :closable="false">
            </el-alert>
            <el-empty v-else description="暂无排班信息"></el-empty>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 检查详情对话框 -->
    <el-dialog
      v-model="inspectionDialogVisible"
      title="检查详情"
      width="50%">
      <div v-if="currentInspection">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="检查日期">{{ currentInspection.check_date_ycf_yz }}</el-descriptions-item>
          <el-descriptions-item label="得分">
            <el-tag :type="getScoreTagType(currentInspection.score_ycf_yz)">
              {{ currentInspection.score_ycf_yz }}分
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="检查人">{{ currentInspection.inspector_ycf_yz }}</el-descriptions-item>
          <el-descriptions-item label="检查时间">{{ currentInspection.check_time_ycf_yz }}</el-descriptions-item>
        </el-descriptions>
        <div class="inspection-details">
          <h4>评语</h4>
          <p>{{ currentInspection.comments_ycf_yz }}</p>
          <h4>问题项</h4>
          <el-tag
            v-for="item in currentInspection.issues"
            :key="item"
            type="danger"
            style="margin-right: 10px; margin-bottom: 10px">
            {{ item }}
          </el-tag>
        </div>
      </div>
    </el-dialog>

    <!-- 排班表对话框 -->
    <el-dialog
      v-model="scheduleDialogVisible"
      title="卫生排班表"
      width="70%">
      <el-calendar v-model="currentDate">
        <template #dateCell="{ data }">
          <div class="calendar-cell">
            <p>{{ data.day.split('-').slice(2).join('') }}</p>
            <el-tag
              v-if="getScheduleForDate(data.day)"
              size="small"
              type="success">
              {{ getScheduleForDate(data.day) }}
            </el-tag>
          </div>
        </template>
      </el-calendar>
    </el-dialog>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'

export default {
  name: 'StudentSanitation',
  setup() {
    const currentScore = ref(0)
    const weeklyAverage = ref(0)
    const monthlyAverage = ref(0)
    const rank = ref(0)
    const totalDorms = ref(0)
    const inspections = ref([])
    const nextDuty = ref(null)
    const inspectionDialogVisible = ref(false)
    const scheduleDialogVisible = ref(false)
    const currentInspection = ref(null)
    const currentDate = ref(new Date())
    const scheduleData = ref([])

    // 获取卫生评分
    const fetchScore = async () => {
      try {
        const response = await axios.get('/api/student/sanitation-score')
        const data = response.data
        currentScore.value = data.currentScore
        weeklyAverage.value = data.weeklyAverage
        monthlyAverage.value = data.monthlyAverage
        rank.value = data.rank
        totalDorms.value = data.totalDorms
      } catch (error) {
        console.error('获取卫生评分失败:', error)
      }
    }

    // 获取检查记录
    const fetchInspections = async () => {
      try {
        const response = await axios.get('/api/student/sanitation-inspections')
        inspections.value = response.data
      } catch (error) {
        console.error('获取检查记录失败:', error)
      }
    }

    // 获取排班信息
    const fetchSchedule = async () => {
      try {
        const response = await axios.get('/api/student/sanitation-schedule')
        scheduleData.value = response.data
        nextDuty.value = response.data.nextDuty
      } catch (error) {
        console.error('获取排班信息失败:', error)
      }
    }

    // 刷新检查记录
    const refreshInspections = () => {
      fetchInspections()
    }

    // 查看检查详情
    const viewInspectionDetail = (inspection) => {
      currentInspection.value = inspection
      inspectionDialogVisible.value = true
    }

    // 显示排班表
    const showScheduleDialog = () => {
      scheduleDialogVisible.value = true
    }

    // 获取日期对应的排班
    const getScheduleForDate = (date) => {
      const schedule = scheduleData.value.find(item => item.date === date)
      return schedule ? schedule.student : null
    }

    // 获取分数对应的标签类型
    const getScoreTagType = (score) => {
      if (score >= 90) return 'success'
      if (score >= 80) return 'warning'
      return 'danger'
    }

    onMounted(() => {
      fetchScore()
      fetchInspections()
      fetchSchedule()
    })

    return {
      currentScore,
      weeklyAverage,
      monthlyAverage,
      rank,
      totalDorms,
      inspections,
      nextDuty,
      inspectionDialogVisible,
      scheduleDialogVisible,
      currentInspection,
      currentDate,
      refreshInspections,
      viewInspectionDetail,
      showScheduleDialog,
      getScheduleForDate,
      getScoreTagType
    }
  }
}
</script>

<style scoped>
.sanitation-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.score-card,
.inspection-card,
.schedule-card {
  margin-bottom: 20px;
}

.score-details {
  margin-top: 20px;
}

.inspection-details {
  margin-top: 20px;
}

.inspection-details h4 {
  margin: 15px 0 10px;
  color: #606266;
}

.calendar-cell {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: space-between;
}

.calendar-cell p {
  margin: 0;
  font-size: 12px;
}
</style> 