<script>
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import axios from 'axios';

export default {
  name: 'AdminFeeShareHistory',
  setup() {
    const loading = ref(false);
    const historyList = ref([]);
    const showAddHistory = ref(false);
    const newHistory = ref({
      bill_id_ycf_yz: null,
      student_id_ycf_yz: '',
      name_ycf_yz: '',
      amount_ycf_yz: null,
      pay_time_ycf_yz: ''
    });

    const fetchHistoryList = async () => {
      loading.value = true;
      try {
        const res = await axios.get('/api/fee_payments_ycf_yz/history');
        historyList.value = res.data.data;
      } catch (error) {
        ElMessage.error('获取缴费历史失败');
      } finally {
        loading.value = false;
      }
    };

    const addHistory = async () => {
      if (!newHistory.value.bill_id_ycf_yz || !newHistory.value.student_id_ycf_yz || !newHistory.value.amount_ycf_yz) {
        ElMessage.warning('请填写完整信息');
        return;
      }
      try {
        await axios.post('/api/fee_payments_ycf_yz/history', newHistory.value);
        ElMessage.success('添加成功');
        showAddHistory.value = false;
        newHistory.value = { bill_id_ycf_yz: null, student_id_ycf_yz: '', name_ycf_yz: '', amount_ycf_yz: null, pay_time_ycf_yz: '' };
        await fetchHistoryList();
      } catch (error) {
        ElMessage.error('添加失败');
      }
    };

    const deleteHistory = async (id) => {
      try {
        await axios.delete(`/api/fee_payments_ycf_yz/history/${id}`);
        ElMessage.success('删除成功');
        await fetchHistoryList();
      } catch (error) {
        ElMessage.error('删除失败');
      }
    };

    onMounted(fetchHistoryList);

    return {
      loading,
      historyList,
      showAddHistory,
      newHistory,
      addHistory,
      deleteHistory
    };
  }
};
</script>

<template>
  <div class="history-card">
    <h2>缴费历史</h2>
    <div class="history-section">
      <div style="text-align:right;margin-bottom:8px;">
        <button @click="fetchHistoryList" :disabled="loading">刷新</button>
        <button @click="showAddHistory=true" style="margin-left:12px;">添加历史</button>
      </div>
      <h3>历史列表</h3>
      <table class="history-table">
        <thead>
          <tr>
            <th>账单ID</th>
            <th>学号</th>
            <th>姓名</th>
            <th>金额</th>
            <th>缴费时间</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="history in historyList" :key="history.id_ycf_yz">
            <td>{{ history.bill_id_ycf_yz }}</td>
            <td>{{ history.student_id_ycf_yz }}</td>
            <td>{{ history.name_ycf_yz }}</td>
            <td>{{ history.amount_ycf_yz }}</td>
            <td>{{ history.pay_time_ycf_yz }}</td>
            <td>
              <button @click="deleteHistory(history.id_ycf_yz)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加历史弹窗 -->
    <div v-if="showAddHistory" class="modal-bg" style="z-index:2200;">
      <div class="modal-card" style="width:400px;">
        <h3 style="text-align:center;margin-bottom:18px;">添加历史</h3>
        <button class="close-btn" @click="showAddHistory=false">×</button>
        <div class="form-item">
          <label>账单ID</label>
          <input type="number" v-model="newHistory.bill_id_ycf_yz" placeholder="请输入账单ID">
        </div>
        <div class="form-item">
          <label>学号</label>
          <input type="text" v-model="newHistory.student_id_ycf_yz" placeholder="请输入学号">
        </div>
        <div class="form-item">
          <label>姓名</label>
          <input type="text" v-model="newHistory.name_ycf_yz" placeholder="请输入姓名">
        </div>
        <div class="form-item">
          <label>金额</label>
          <input type="number" v-model="newHistory.amount_ycf_yz" placeholder="请输入金额">
        </div>
        <div class="form-item">
          <label>缴费时间</label>
          <input type="text" v-model="newHistory.pay_time_ycf_yz" placeholder="请输入缴费时间">
        </div>
        <div class="form-actions">
          <button @click="addHistory">确认添加</button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.history-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.history-section {
  margin-bottom: 20px;
}

.history-table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 10px;
}

.history-table th, .history-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: center;
}

.history-table th {
  background-color: #f5f5f5;
}

.modal-bg {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
}

.modal-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  position: relative;
}

.close-btn {
  position: absolute;
  right: 10px;
  top: 10px;
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
}

.form-item {
  margin-bottom: 15px;
}

.form-item label {
  display: block;
  margin-bottom: 5px;
}

.form-item input {
  width: 100%;
  padding: 8px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.form-actions {
  text-align: center;
  margin-top: 20px;
}

button {
  background: #409EFF;
  color: white;
  border: none;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
}

button:hover {
  background: #66b1ff;
}
</style> 