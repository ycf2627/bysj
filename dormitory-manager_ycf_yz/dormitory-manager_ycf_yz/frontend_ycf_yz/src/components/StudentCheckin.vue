<template>
  <div class="checkin-card">
    <div class="checkin-form">
      <h3>归宿登记</h3>
      <div class="form-content">
        <div class="current-time">
          <span>当前时间：</span>
          <span>{{ currentTime_ycf_yz }}</span>
        </div>
        <div class="location-info">
          <span>当前位置：</span>
          <span>
            <span v-if="location_ycf_yz && !location_ycf_yz.match(/^\d+\.?\d*,\d+\.?\d*$/)">{{ location_ycf_yz }}</span>
            <span v-else-if="latlng_ycf_yz.lat && latlng_ycf_yz.lng">({{ latlng_ycf_yz.lat }}, {{ latlng_ycf_yz.lng }})</span>
            <span v-else>正在获取...</span>
          </span>
        </div>
        <div id="mapContainer" style="width:100%;height:260px;margin:12px 0 0 0;border-radius:8px;overflow:hidden;"></div>
        <button 
          @click="checkin_ycf_yz" 
          :disabled="loading_ycf_yz || !location_ycf_yz"
          class="checkin-btn"
        >
          {{ loading_ycf_yz ? '登记中...' : '登记归宿' }}
        </button>
        <span v-if="msg_ycf_yz" :class="['msg', msgType_ycf_yz]">{{ msg_ycf_yz }}</span>
      </div>
    </div>

    <div class="history-card">
      <h3>历史记录</h3>
      <div class="table-wrapper">
        <table class="history-table">
          <thead>
            <tr>
              <th>登记时间</th>
              <th>位置信息</th>
              <th>状态</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="record in pagedRecords_ycf_yz" :key="record.id_ycf_yz">
              <td>{{ formatTime(record.check_time_ycf_yz) }}</td>
              <td>{{ record.location_ycf_yz || '未知' }}</td>
              <td>
                <span :class="['status', getStatusClass(record.check_time_ycf_yz)]">
                  {{ getStatusText(record.check_time_ycf_yz) }}
                </span>
              </td>
            </tr>
            <tr v-if="records_ycf_yz.length === 0">
              <td colspan="3" class="empty-tip">暂无记录</td>
            </tr>
          </tbody>
        </table>
        <el-pagination
          v-if="records_ycf_yz.length > pageSize_ycf_yz"
          background
          layout="prev, pager, next"
          :total="records_ycf_yz.length"
          :page-size="pageSize_ycf_yz"
          :current-page="currentPage_ycf_yz"
          @current-change="handlePageChange_ycf_yz"
          style="margin-top: 16px; text-align: right;"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, watch, computed } from 'vue';
import { useRouter } from 'vue-router';

const router = useRouter();
const loading_ycf_yz = ref(false);
const msg_ycf_yz = ref('');
const msgType_ycf_yz = ref('success');
const currentTime_ycf_yz = ref('');
const location_ycf_yz = ref('');
const latlng_ycf_yz = ref({ lat: null, lng: null });
const records_ycf_yz = ref([]);
const pageSize_ycf_yz = ref(5);
const currentPage_ycf_yz = ref(1);
const pagedRecords_ycf_yz = computed(() => {
  const start = (currentPage_ycf_yz.value - 1) * pageSize_ycf_yz.value;
  return records_ycf_yz.value.slice(start, start + pageSize_ycf_yz.value);
});
let timer = null;

// 腾讯位置服务逆地理编码API
async function getAddressByTencent_ycf_yz(lat_ycf_yz, lng_ycf_yz) {
  try {
    const res = await fetch(`/api/gps/tencent/geocoder_ycf_yz?lat_ycf_yz=${lat_ycf_yz}&lng_ycf_yz=${lng_ycf_yz}`);
    const data = await res.json();
    if (data.status === 0) {
      if (data.result.address) {
        return data.result.address;
      } else if (data.result.formatted_addresses && data.result.formatted_addresses.recommend) {
        return data.result.formatted_addresses.recommend;
      }
    }
    return `${lat_ycf_yz},${lng_ycf_yz}`;
  } catch (e) {
    showMsg_ycf_yz('腾讯逆地理编码失败', 'error');
    return `${lat_ycf_yz},${lng_ycf_yz}`;
  }
}

function startGeolocation_ycf_yz() {
  if (!navigator.geolocation) {
    showMsg_ycf_yz('浏览器不支持定位', 'error');
    return;
  }
  navigator.geolocation.getCurrentPosition(
    async (pos) => {
      const lat = pos.coords.latitude;
      const lng = pos.coords.longitude;
      latlng_ycf_yz.value = { lat, lng };
      location_ycf_yz.value = '正在获取详细地址...';
      location_ycf_yz.value = await getAddressByTencent_ycf_yz(lat, lng);
    },
    (err) => {
      showMsg_ycf_yz('定位失败，请检查浏览器权限', 'error');
  }
  );
}

// 更新当前时间
function updateTime_ycf_yz() {
  const now = new Date();
  currentTime_ycf_yz.value = now.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit',
    hour12: false
  });
}

// 登记归宿
async function checkin_ycf_yz() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz');
  if (!studentId_ycf_yz) {
    router.push('/login');
    return;
  }
  if (!latlng_ycf_yz.value.lat || !latlng_ycf_yz.value.lng) {
    showMsg_ycf_yz('定位信息缺失', 'error');
    return;
  }
  // 获取学生主键ID和宿舍ID
  let studentPkId = null;
  let dormId_ycf_yz = null;
  try {
    const stuRes = await fetch(`/api/students/studentId/${studentId_ycf_yz}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz === 200 && stuData.data_ycf_yz) {
      studentPkId = stuData.data_ycf_yz.id_ycf_yz;
      dormId_ycf_yz = stuData.data_ycf_yz.dorm_id_ycf_yz;
    }
  } catch (e) {}
  if (!studentPkId) {
    showMsg_ycf_yz('学生信息异常，无法登记', 'error');
    return;
  }
  if (!dormId_ycf_yz) {
    showMsg_ycf_yz('未分配宿舍，无法登记', 'error');
    return;
  }
  // 判断status_ycf_yz
  const now = new Date();
  const hour = now.getHours();
  const status_ycf_yz = (hour >= 23 || hour < 6) ? 'late' : 'normal';
  loading_ycf_yz.value = true;
  try {
    const res = await fetch('/api/dorm_checks_ycf_yz', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({
        student_id_ycf_yz: studentPkId,
        dorm_id_ycf_yz: dormId_ycf_yz,
        latitude_ycf_yz: latlng_ycf_yz.value.lat,
        longitude_ycf_yz: latlng_ycf_yz.value.lng,
        location_ycf_yz: location_ycf_yz.value,
        status_ycf_yz,
        check_time_ycf_yz: new Date().toISOString()
      })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      showMsg_ycf_yz('登记成功！');
      fetchRecords_ycf_yz();
    } else {
      showMsg_ycf_yz(data.msg_ycf_yz || '登记失败', 'error');
    }
  } catch (e) {
    console.error('登记失败:', e);
    showMsg_ycf_yz('登记失败，请稍后重试', 'error');
  } finally {
    loading_ycf_yz.value = false;
  }
}

// 获取历史记录
async function fetchRecords_ycf_yz() {
  const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz');
  if (!studentId_ycf_yz) {
    showMsg_ycf_yz('未登录', 'error');
    return;
  }
  // 先查主键id
  let studentPkId = null;
  try {
    const stuRes = await fetch(`/api/students/studentId/${studentId_ycf_yz}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz === 200 && stuData.data_ycf_yz) {
      studentPkId = stuData.data_ycf_yz.id_ycf_yz;
    }
  } catch (e) {}
  if (!studentPkId) {
    showMsg_ycf_yz('学生信息异常', 'error');
    return;
  }
  try {
    const res = await fetch(`/api/dorm_checks_ycf_yz/student/${studentPkId}`);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      records_ycf_yz.value = data.data_ycf_yz;
      currentPage_ycf_yz.value = 1;
    }
  } catch (e) {
    console.error('获取历史记录失败:', e);
  }
}

// 格式化时间
function formatTime(time) {
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit',
    hour12: false
  });
}

// 获取状态文本
function getStatusText(time) {
  const checkTime = new Date(time);
  const hour = checkTime.getHours();
  if (hour >= 23 || hour < 6) {
    return '晚归';
  }
  return '正常';
}

// 获取状态样式
function getStatusClass(time) {
  const checkTime = new Date(time);
  const hour = checkTime.getHours();
  if (hour >= 23 || hour < 6) {
    return 'late';
  }
  return 'normal';
}

function showMsg_ycf_yz(text, type = 'success') {
  msg_ycf_yz.value = text;
  msgType_ycf_yz.value = type;
  setTimeout(() => {
    msg_ycf_yz.value = '';
  }, 3000);
}

function loadTencentMapScript() {
  return new Promise((resolve, reject) => {
    if (window.qq && window.qq.maps) {
      resolve();
      return;
    }
    const script = document.createElement('script');
    script.src = 'https://map.qq.com/api/js?v=2.exp&key=MT7BZ-XE3CJ-7JIF2-DZMT3-EEGKT-WGBRD';
    script.onload = () => {
      if (window.qq && window.qq.maps) {
        resolve();
      } else {
        reject(new Error('腾讯地图JSAPI加载失败'));
      }
    };
    script.onerror = () => reject(new Error('腾讯地图JSAPI加载失败'));
    document.head.appendChild(script);
  });
}

async function showMap(lat, lng) {
  try {
    await loadTencentMapScript();
    const map = new window.qq.maps.Map(document.getElementById('mapContainer'), {
      center: new window.qq.maps.LatLng(lat, lng),
      zoom: 17
    });
    new window.qq.maps.Marker({
      position: new window.qq.maps.LatLng(lat, lng),
      map: map
    });
  } catch (e) {
    // 可选：在页面上提示地图加载失败
    console.error('地图加载失败', e);
  }
}

watch(latlng_ycf_yz, (val) => {
  if (val.lat && val.lng) {
    showMap(val.lat, val.lng);
  }
});

function handlePageChange_ycf_yz(page) {
  currentPage_ycf_yz.value = page;
}

onMounted(() => {
  updateTime_ycf_yz();
  fetchRecords_ycf_yz();
  timer = setInterval(updateTime_ycf_yz, 1000);
  startGeolocation_ycf_yz();
  if (latlng_ycf_yz.value.lat && latlng_ycf_yz.value.lng) {
    showMap(latlng_ycf_yz.value.lat, latlng_ycf_yz.value.lng);
  }
});

onUnmounted(() => {
  if (timer) {
    clearInterval(timer);
  }
});
</script>

<style scoped>
.checkin-card {
  max-width: 800px;
  margin: 0 auto;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
}

.checkin-form, .history-card {
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.06);
  padding: 24px;
}

h3 {
  text-align: center;
  margin-bottom: 24px;
  color: #222;
  font-weight: 700;
}

.form-content {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.current-time, .location-info {
  display: flex;
  align-items: center;
  margin: 8px 0 16px 0;
}

.current-time span:first-child, .location-info span:first-child {
  min-width: 80px;
  text-align: right;
  margin-right: 8px;
}

.checkin-btn {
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

.checkin-btn:hover:not(:disabled) {
  background: #369870;
}

.checkin-btn:disabled {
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

.table-wrapper {
  overflow-x: auto;
}

.history-table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 16px;
}

.history-table th,
.history-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.history-table th {
  background: #f5f5f5;
  font-weight: 600;
}

.status {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 14px;
}

.status.normal {
  background: #e1f3d8;
  color: #67c23a;
}

.status.late {
  background: #fef0f0;
  color: #f56c6c;
}

.empty-tip {
  text-align: center;
  color: #909399;
  padding: 24px;
}
</style> 