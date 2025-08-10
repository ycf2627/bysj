<template>
  <div class="dorm-info-card">
    <h2>我的宿舍信息</h2>
    <div v-if="dormInfo_ycf_yz" class="dorm-basic">
      <div><b>宿舍号：</b>{{ dormInfo_ycf_yz.dorm_number_ycf_yz }}</div>
      <div><b>楼栋：</b>{{ dormInfo_ycf_yz.building_ycf_yz }}</div>
      <div><b>床位数：</b>{{ dormInfo_ycf_yz.bed_count_ycf_yz }}</div>
      <div><b>备注：</b>{{ dormInfo_ycf_yz.remark_ycf_yz || '无' }}</div>
    </div>
    <div v-else class="empty-tip">暂无宿舍信息</div>

    <h3>宿舍成员</h3>
    <table class="member-table">
      <thead>
        <tr>
          <th>姓名</th>
          <th>学号</th>
          <th>联系方式</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="member in members_ycf_yz" :key="member.id_ycf_yz">
          <td>{{ member.name_ycf_yz }}</td>
          <td>{{ member.student_id_ycf_yz }}</td>
          <td>{{ member.phone_ycf_yz }}</td>
        </tr>
        <tr v-if="members_ycf_yz.length === 0">
          <td colspan="3" class="empty-tip">暂无成员信息</td>
        </tr>
      </tbody>
    </table>

    <h3>宿舍报修历史</h3>
    <table class="history-table">
      <thead>
        <tr>
          <th>报修内容</th>
          <th>报修时间</th>
          <th>状态</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="repair in repairs_ycf_yz" :key="repair.id_ycf_yz">
          <td>{{ repair.content_ycf_yz }}</td>
          <td>{{ formatTime(repair.create_time_ycf_yz) }}</td>
          <td>{{ repair.status_ycf_yz }}</td>
        </tr>
        <tr v-if="repairs_ycf_yz.length === 0">
          <td colspan="3" class="empty-tip">暂无报修记录</td>
        </tr>
      </tbody>
    </table>

    <h3>宿舍打扫历史</h3>
    <table class="history-table">
      <thead>
        <tr>
          <th>打扫日期</th>
          <th>登记人</th>
          <th>照片</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="record in cleaningRecords_ycf_yz" :key="record.id_ycf_yz">
          <td>{{ formatDate(record.cleaning_date_ycf_yz) }}</td>
          <td>{{ getMemberName(record.student_id_ycf_yz) }}</td>
          <td>
            <img v-if="record.image_path_ycf_yz" :src="record.image_path_ycf_yz" class="record-image" @click="previewImage(record.image_path_ycf_yz)" />
            <span v-else>无照片</span>
          </td>
        </tr>
        <tr v-if="cleaningRecords_ycf_yz.length === 0">
          <td colspan="3" class="empty-tip">暂无打扫记录</td>
        </tr>
      </tbody>
    </table>

    <!-- 图片预览弹窗 -->
    <div v-if="showPreview_ycf_yz" class="preview-modal" @click="closePreview">
      <img :src="previewUrl_ycf_yz" class="preview-content" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const dormInfo_ycf_yz = ref(null);
const members_ycf_yz = ref([]);
const repairs_ycf_yz = ref([]);
const cleaningRecords_ycf_yz = ref([]);
const showPreview_ycf_yz = ref(false);
const previewUrl_ycf_yz = ref('');

function formatDate(date) {
  return new Date(date).toLocaleDateString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit'
  });
}
function formatTime(time) {
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', hour12: false
  });
}
function previewImage(url) {
  previewUrl_ycf_yz.value = url;
  showPreview_ycf_yz.value = true;
}
function closePreview() {
  showPreview_ycf_yz.value = false;
}
function getMemberName(studentId) {
  const member = members_ycf_yz.value.find(m => m.student_id_ycf_yz === studentId);
  return member ? member.name_ycf_yz : studentId;
}

async function fetchDormData() {
  const studentId = localStorage.getItem('student_id_ycf_yz');
  if (!studentId) {
    showMsg_ycf_yz('未登录', 'error');
    return;
  }
  // 获取学生信息，拿到宿舍ID
  const stuRes = await fetch(`/api/students/studentId/${studentId}`);
  const studentData = stuRes.data_ycf_yz;
  if (studentData.code_ycf_yz === 200 && studentData.data_ycf_yz) {
    const dormId = studentData.data_ycf_yz.dormId_ycf_yz;
    if (!dormId) {
      showMsg_ycf_yz('未分配宿舍', 'error');
      return;
    }
    // 获取宿舍基本信息
    const dormRes = await fetch(`/api/dorms/${dormId}`);
    const dormData = await dormRes.json();
    if (dormData.code_ycf_yz === 200) {
      dormInfo_ycf_yz.value = dormData.data_ycf_yz;
    }
    // 获取宿舍成员
    const memRes = await fetch(`/api/students/dorm/${dormId}`);
    const memData = await memRes.json();
    if (memData.code_ycf_yz === 200) {
      members_ycf_yz.value = memData.data_ycf_yz;
    }
    // 获取宿舍报修记录
    const repRes = await fetch(`/api/repairs_ycf_yz/dorm/${dormId}`);
    const repData = await repRes.json();
    if (repData.code_ycf_yz === 200) {
      repairs_ycf_yz.value = repData.data_ycf_yz;
    }
    // 获取宿舍打扫记录
    const cleanRes = await fetch(`/api/cleaning_records_ycf_yz/dorm/${dormId}`);
    const cleanData = await cleanRes.json();
    if (cleanData.code_ycf_yz === 200) {
      cleaningRecords_ycf_yz.value = cleanData.data_ycf_yz;
    }
  }
}

onMounted(fetchDormData);
</script>

<style scoped>
.dorm-info-card {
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
.dorm-basic {
  display: flex;
  gap: 32px;
  margin-bottom: 18px;
  flex-wrap: wrap;
}
.member-table, .history-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 18px;
}
.member-table th, .member-table td, .history-table th, .history-table td {
  padding: 10px 8px;
  border-bottom: 1px solid #eee;
  text-align: left;
}
.member-table th, .history-table th {
  background: #f5f5f5;
  font-weight: 600;
}
.empty-tip {
  text-align: center;
  color: #909399;
  padding: 18px;
}
.record-image {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
  cursor: pointer;
  transition: transform 0.2s;
}
.record-image:hover {
  transform: scale(1.1);
}
.preview-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.8);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}
.preview-content {
  max-width: 90%;
  max-height: 90%;
  object-fit: contain;
}
</style> 