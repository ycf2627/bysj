<script>
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import axios from 'axios';

export default {
  name: 'AdminFeeShareDetail',
  setup() {
    const loading = ref(false);
    const paymentList = ref([]);
    const showAddPayment = ref(false);
    const newPayment = ref({
      bill_id_ycf_yz: null,
      student_id_ycf_yz: '',
      name_ycf_yz: '',
      amount_ycf_yz: null
    });

    const fetchPaymentList = async () => {
      loading.value = true;
      try {
        const res = await axios.get('/api/fee_payments_ycf_yz');
        paymentList.value = res.data.data;
      } catch (error) {
        ElMessage.error('获取缴费列表失败');
      } finally {
        loading.value = false;
      }
    };

    const addPayment = async () => {
      if (!newPayment.value.bill_id_ycf_yz || !newPayment.value.student_id_ycf_yz || !newPayment.value.amount_ycf_yz) {
        ElMessage.warning('请填写完整信息');
        return;
      }
      try {
        await axios.post('/api/fee_payments_ycf_yz', newPayment.value);
        ElMessage.success('添加成功');
        showAddPayment.value = false;
        newPayment.value = { bill_id_ycf_yz: null, student_id_ycf_yz: '', name_ycf_yz: '', amount_ycf_yz: null };
        await fetchPaymentList();
      } catch (error) {
        ElMessage.error('添加失败');
      }
    };

    const deletePayment = async (id) => {
      try {
        await axios.delete(`/api/fee_payments_ycf_yz/${id}`);
        ElMessage.success('删除成功');
        await fetchPaymentList();
      } catch (error) {
        ElMessage.error('删除失败');
      }
    };

    onMounted(fetchPaymentList);

    return {
      loading,
      paymentList,
      showAddPayment,
      newPayment,
      addPayment,
      deletePayment
    };
  }
};
</script>

<template>
  <div class="payment-card">
    <h2>缴费详情</h2>
    <div class="payment-section">
      <div style="text-align:right;margin-bottom:8px;">
        <button @click="fetchPaymentList" :disabled="loading">刷新</button>
        <button @click="showAddPayment=true" style="margin-left:12px;">添加缴费</button>
      </div>
      <h3>缴费列表</h3>
      <table class="payment-table">
        <thead>
          <tr>
            <th>账单ID</th>
            <th>学号</th>
            <th>姓名</th>
            <th>金额</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="payment in paymentList" :key="payment.id_ycf_yz">
            <td>{{ payment.bill_id_ycf_yz }}</td>
            <td>{{ payment.student_id_ycf_yz }}</td>
            <td>{{ payment.name_ycf_yz }}</td>
            <td>{{ payment.amount_ycf_yz }}</td>
            <td>{{ payment.status_ycf_yz === 'paid' ? '已缴费' : '未缴费' }}</td>
            <td>
              <button @click="deletePayment(payment.id_ycf_yz)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加缴费弹窗 -->
    <div v-if="showAddPayment" class="modal-bg" style="z-index:2200;">
      <div class="modal-card" style="width:400px;">
        <h3 style="text-align:center;margin-bottom:18px;">添加缴费</h3>
        <button class="close-btn" @click="showAddPayment=false">×</button>
        <div class="form-item">
          <label>账单ID</label>
          <input type="number" v-model="newPayment.bill_id_ycf_yz" placeholder="请输入账单ID">
        </div>
        <div class="form-item">
          <label>学号</label>
          <input type="text" v-model="newPayment.student_id_ycf_yz" placeholder="请输入学号">
        </div>
        <div class="form-item">
          <label>姓名</label>
          <input type="text" v-model="newPayment.name_ycf_yz" placeholder="请输入姓名">
        </div>
        <div class="form-item">
          <label>金额</label>
          <input type="number" v-model="newPayment.amount_ycf_yz" placeholder="请输入金额">
        </div>
        <div class="form-actions">
          <button @click="addPayment">确认添加</button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.payment-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.payment-section {
  margin-bottom: 20px;
}

.payment-table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 10px;
}

.payment-table th, .payment-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: center;
}

.payment-table th {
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