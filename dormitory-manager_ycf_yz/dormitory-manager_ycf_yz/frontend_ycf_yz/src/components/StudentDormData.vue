<template>
  <div class="dorm-data-container">
    <el-row :gutter="20">
      <!-- 宿舍基本信息 -->
      <el-col :span="24">
        <el-card class="dorm-info-card">
          <template #header>
            <div class="card-header">
              <span>宿舍基本信息</span>
              <el-tag :type="dormInfo.status_ycf_yz === 'available' ? 'success' : 'info'">
                {{ dormInfo.status_ycf_yz === 'available' ? '正常' : '维护中' }}
              </el-tag>
            </div>
          </template>
          <el-descriptions :column="3" border>
            <el-descriptions-item label="楼栋">{{ dormInfo.building_ycf_yz }}</el-descriptions-item>
            <el-descriptions-item label="房间号">{{ dormInfo.room_ycf_yz }}</el-descriptions-item>
            <el-descriptions-item label="类型">{{ dormInfo.type_ycf_yz }}</el-descriptions-item>
            <el-descriptions-item label="容量">{{ dormInfo.capacity_ycf_yz }}人</el-descriptions-item>
            <el-descriptions-item label="楼层">{{ dormInfo.floor_ycf_yz }}层</el-descriptions-item>
            <el-descriptions-item label="当前人数">{{ dormMembers.length }}人</el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>

      <!-- 宿舍成员信息 -->
      <el-col :span="24" style="margin-top: 20px;">
        <el-card class="members-card">
          <template #header>
            <div class="card-header">
              <span>宿舍成员</span>
            </div>
          </template>
          <el-table :data="dormMembers" style="width: 100%">
            <el-table-column prop="name_ycf_yz" label="姓名" width="120"></el-table-column>
            <el-table-column prop="student_id_ycf_yz" label="学号" width="120"></el-table-column>
            <el-table-column prop="class_ycf_yz" label="班级" width="120"></el-table-column>
            <el-table-column prop="phone_ycf_yz" label="联系方式" width="120"></el-table-column>
            <el-table-column prop="email_ycf_yz" label="邮箱"></el-table-column>
          </el-table>
        </el-card>
      </el-col>

      <!-- 卫生评分历史 -->
      <el-col :span="24" style="margin-top: 20px;">
        <el-card class="score-card">
          <template #header>
            <div class="card-header">
              <span>卫生评分历史</span>
            </div>
          </template>
          <div class="score-chart">
            <v-chart class="chart" :option="scoreChartOption" />
          </div>
        </el-card>
      </el-col>

      <!-- 宿舍公告 -->
      <el-col :span="24" style="margin-top: 20px;">
        <el-card class="notice-card">
          <template #header>
            <div class="card-header">
              <span>宿舍公告</span>
              <el-button type="primary" size="small" @click="refreshNotices">刷新</el-button>
            </div>
          </template>
          <el-timeline>
            <el-timeline-item
              v-for="notice in notices"
              :key="notice.id_ycf_yz"
              :timestamp="notice.created_at_ycf_yz"
              :type="notice.type_ycf_yz === '紧急' ? 'danger' : 'primary'">
              <el-card>
                <h4>{{ notice.title_ycf_yz }}</h4>
                <p>{{ notice.content_ycf_yz }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { LineChart } from 'echarts/charts'
import {
  TitleComponent,
  TooltipComponent,
  LegendComponent,
  GridComponent
} from 'echarts/components'
import VChart from 'vue-echarts'
import axios from 'axios'

use([CanvasRenderer, LineChart, GridComponent, TooltipComponent, LegendComponent])

export default {
  name: 'StudentDormData',
  components: {
    VChart
  },
  setup() {
    const dormInfo = ref({})
    const dormMembers = ref([])
    const notices = ref([])
    const scoreHistory = ref([])
    const dormId = ref(null)

    // 获取学生信息，拿到宿舍ID
    const fetchStudentDormId = async () => {
      try {
        const studentId = localStorage.getItem('student_id_ycf_yz')
        if (!studentId) return
        const res = await axios.get(`/api/students/studentId/${studentId}`)
        if (res.data.code_ycf_yz === 200 && res.data.data_ycf_yz) {
          dormId.value = res.data.data_ycf_yz.dorm_id_ycf_yz
        }
      } catch (e) {}
    }

    // 获取宿舍基本信息
    const fetchDormInfo = async () => {
      if (!dormId.value) return
      try {
        const res = await axios.get(`/api/dorms/${dormId.value}`)
        if (res.data.code_ycf_yz === 200) {
          dormInfo.value = res.data.data_ycf_yz
        }
      } catch (e) {}
    }

    // 获取宿舍成员
    const fetchDormMembers = async () => {
      if (!dormId.value) return
      try {
        const res = await axios.get(`/api/students/dorm/${dormId.value}`)
        if (res.data.code_ycf_yz === 200) {
          dormMembers.value = res.data.data_ycf_yz
        }
      } catch (e) {}
    }

    // 获取卫生评分历史
    const fetchScoreHistory = async () => {
      if (!dormId.value) return
      try {
        const res = await axios.get(`/api/cleaning_records_ycf_yz/dorm/${dormId.value}`)
        if (res.data.code_ycf_yz === 200) {
          scoreHistory.value = (res.data.data_ycf_yz || []).map(item => ({ date: item.cleaning_date_ycf_yz, score: item.score_ycf_yz }))
        }
      } catch (e) {}
    }

    // 获取宿舍公告（如无公告接口可先置空）
    const fetchNotices = async () => {
      notices.value = []
    }

    // 刷新公告
    const refreshNotices = () => {
      fetchNotices()
    }

    // 图表配置
    const scoreChartOption = {
      tooltip: {
        trigger: 'axis'
      },
      legend: {
        data: ['卫生评分']
      },
      grid: {
        left: '3%',
        right: '4%',
        bottom: '3%',
        containLabel: true
      },
      xAxis: {
        type: 'category',
        boundaryGap: false,
        data: scoreHistory.value.map(item => item.date)
      },
      yAxis: {
        type: 'value',
        min: 0,
        max: 100
      },
      series: [
        {
          name: '卫生评分',
          type: 'line',
          data: scoreHistory.value.map(item => item.score),
          markPoint: {
            data: [
              { type: 'max', name: '最高分' },
              { type: 'min', name: '最低分' }
            ]
          }
        }
      ]
    }

    // 初始化加载
    onMounted(async () => {
      await fetchStudentDormId()
      await fetchDormInfo()
      await fetchDormMembers()
      await fetchScoreHistory()
      await fetchNotices()
    })

    return {
      dormInfo,
      dormMembers,
      notices,
      scoreChartOption,
      refreshNotices
    }
  }
}
</script>

<style scoped>
.dorm-data-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dorm-info-card,
.members-card,
.score-card,
.notice-card {
  margin-bottom: 20px;
}

.score-chart {
  height: 400px;
}

.chart {
  height: 100%;
}

.el-timeline {
  margin-top: 20px;
}
</style> 