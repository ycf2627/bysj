<script>
import { ref, onMounted, computed } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import axios from 'axios';

export default {
  name: 'AdminFee',
  setup() {
    const loading = ref(false);
    const adding = ref(false);
    const billList = ref([]);
    const paymentList = ref([]);
    const showAddBill = ref(false);
    const showTypeMgr = ref(false);
    const showDetails = ref(false);
    const currentBill = ref(null);
    const billTypes = ref([]);
    const newTypeName = ref('');
    const newBill = ref({
      type_ycf_yz: '',
      amount_ycf_yz: null,
      period_ycf_yz: ''
    });
    const filter = ref({ type: '', period: '', status: '', keyword: '' });
    const selectedBills = ref([]);
    const billTable = ref(null);

    const fetchBillList = async () => {
      loading.value = true;
      try {
        const res = await axios.get('/api/fee_bills_ycf_yz');
        billList.value = res.data.data_ycf_yz;
      } catch (error) {
        ElMessage.error('获取账单列表失败');
      } finally {
        loading.value = false;
      }
    };

    const fetchBillTypes = async () => {
      try {
        const res = await axios.get('/api/fee_bill_types_ycf_yz');
        billTypes.value = res.data.data_ycf_yz;
      } catch (error) {
        ElMessage.error('获取账单类型失败');
      }
    };

    const addBill = async () => {
      if (!newBill.value.type_ycf_yz || !newBill.value.amount_ycf_yz || !newBill.value.period_ycf_yz) {
        ElMessage.warning('请填写完整信息');
        return;
      }
      adding.value = true;
      try {
        await axios.post('/api/fee_bills_ycf_yz', newBill.value);
        ElMessage.success('添加成功');
        showAddBill.value = false;
        newBill.value = { type_ycf_yz: '', amount_ycf_yz: null, period_ycf_yz: '' };
        await fetchBillList();
      } catch (error) {
        ElMessage.error('添加失败');
      } finally {
        adding.value = false;
      }
    };

    const viewDetails = async (bill) => {
      currentBill.value = bill;
      showDetails.value = true;
      try {
        const res = await axios.get(`/api/fee_bills_ycf_yz/${bill.id_ycf_yz}`);
        if (res.data.code_ycf_yz === 200) {
          paymentList.value = res.data.data_ycf_yz.payments;
        }
      } catch (error) {
        ElMessage.error('获取账单详情失败');
      }
    };

    const deleteBill = async (bill) => {
      try {
        await ElMessageBox.confirm('确定要撤销该账单吗？', '提示', {
          type: 'warning',
          zIndex: 4000
        });
        const res = await axios.delete(`/api/fee_bills_ycf_yz/${bill.id_ycf_yz}`);
        if (res.data.code_ycf_yz === 200) {
          ElMessage.success('撤销成功');
          await fetchBillList();
        }
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('撤销失败');
        }
      }
    };

    const addType = async () => {
      if (!newTypeName.value) return;
      try {
        await axios.post('/api/fee_bill_types_ycf_yz', { name_ycf_yz: newTypeName.value });
        ElMessage.success('添加成功');
        newTypeName.value = '';
        await fetchBillTypes();
      } catch (error) {
        ElMessage.error('添加失败');
      }
    };

    const editType = async (type) => {
      try {
        const { value: newName } = await ElMessageBox.prompt('请输入新的类型名称', '编辑类型', {
          inputValue: type.name_ycf_yz,
          inputValidator: (value) => !!value,
          inputErrorMessage: '类型名称不能为空'
        });
        await axios.put('/api/fee_bill_types_ycf_yz', {
          id_ycf_yz: type.id_ycf_yz,
          name_ycf_yz: newName
        });
        ElMessage.success('修改成功');
        await fetchBillTypes();
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('修改失败');
        }
      }
    };

    const deleteType = async (type) => {
      try {
        await ElMessageBox.confirm('确定要删除该类型吗？', '提示', {
          type: 'warning',
          zIndex: 4000
        });
        await axios.delete(`/api/fee_bill_types_ycf_yz/${type.id_ycf_yz}`);
        ElMessage.success('删除成功');
        await fetchBillTypes();
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败');
        }
      }
    };

    const exportBill = (bill) => {
      window.open(`/api/fee_bills_ycf_yz/export_ycf_yz/${bill.id_ycf_yz}`);
    };

    const formatTime = (time) => {
      if (!time) return '-';
      const date = new Date(time);
      return date.toLocaleString();
    };

    const filteredBills = computed(() => {
      let arr = billList.value;
      if (filter.value.type) arr = arr.filter(b => b.type_ycf_yz === filter.value.type);
      if (filter.value.period) arr = arr.filter(b => b.period_ycf_yz && b.period_ycf_yz.includes(filter.value.period));
      if (filter.value.status) arr = arr.filter(b => b.status_ycf_yz === filter.value.status);
      if (filter.value.keyword) {
        arr = arr.filter(b => (b.type_ycf_yz && b.type_ycf_yz.includes(filter.value.keyword)) || (b.period_ycf_yz && b.period_ycf_yz.includes(filter.value.keyword)));
      }
      return arr;
    });

    function doFilter() {
      // 触发筛选，实际已由 computed 实现
    }

    function resetFilter() {
      filter.value = { type: '', period: '', status: '', keyword: '' };
    }

    function handleSelectionChange(val) {
      selectedBills.value = val;
    }

    async function batchDelete() {
      if (selectedBills.value.length === 0) return;
      try {
        await ElMessageBox.confirm(`确定要批量撤销选中的${selectedBills.value.length}个账单吗？`, '提示', { type: 'warning', zIndex: 4000 });
        for (const bill of selectedBills.value) {
          await axios.delete(`/api/fee_bills_ycf_yz/${bill.id_ycf_yz}`);
        }
        ElMessage.success('批量撤销成功');
        await fetchBillList();
        if (billTable.value) billTable.value.clearSelection();
        selectedBills.value = [];
      } catch (error) {
        if (error !== 'cancel') ElMessage.error('批量撤销失败');
      }
    }

    onMounted(() => {
      fetchBillList();
      fetchBillTypes();
    });

    return {
      loading,
      adding,
      billList,
      paymentList,
      showAddBill,
      showTypeMgr,
      showDetails,
      currentBill,
      billTypes,
      newTypeName,
      newBill,
      addBill,
      viewDetails,
      deleteBill,
      addType,
      editType,
      deleteType,
      exportBill,
      formatTime,
      filter,
      selectedBills,
      billTable,
      filteredBills,
      doFilter,
      resetFilter,
      handleSelectionChange,
      batchDelete
    };
  }
};
</script>

<template>
  <div class="fee-card">
    <h2>水电费管理</h2>
    <div class="bill-section">
      <!-- 搜索与筛选栏 -->
      <div class="filter-bar">
        <el-select v-model="filter.type" placeholder="账单类型" clearable style="width:120px;margin-right:8px;">
          <el-option v-for="type in billTypes" :key="type.id_ycf_yz" :label="type.name_ycf_yz" :value="type.name_ycf_yz" />
        </el-select>
        <el-input v-model="filter.period" placeholder="周期(如2024-03)" clearable style="width:120px;margin-right:8px;" />
        <el-select v-model="filter.status" placeholder="状态" clearable style="width:100px;margin-right:8px;">
          <el-option label="已缴费" value="paid" />
          <el-option label="未缴费" value="unpaid" />
        </el-select>
        <el-input v-model="filter.keyword" placeholder="关键字(类型/周期)" clearable style="width:160px;margin-right:8px;" />
        <el-button @click="doFilter" type="primary">筛选</el-button>
        <el-button @click="resetFilter" style="margin-left:4px;">重置</el-button>
      </div>
      <div style="text-align:right;margin-bottom:8px;">
        <el-button @click="fetchBillList" :loading="loading">刷新</el-button>
        <el-button type="primary" @click="showAddBill = true" style="margin-left:12px;">录入新账单</el-button>
        <el-button @click="showTypeMgr = true" style="margin-left:12px;">账单类型管理</el-button>
        <el-button type="danger" :disabled="selectedBills.length===0" @click="batchDelete" style="margin-left:12px;">批量撤销</el-button>
      </div>
      <h3>账单列表</h3>
      <el-table :data="filteredBills" style="width: 100%;" @selection-change="handleSelectionChange" ref="billTable">
        <el-table-column type="selection" width="50" />
        <el-table-column prop="type_ycf_yz" label="账单类型" align="center" />
        <el-table-column prop="amount_ycf_yz" label="金额" align="center">
          <template #default="{ row }">
            {{ row.amount_ycf_yz }}元
          </template>
        </el-table-column>
        <el-table-column prop="period_ycf_yz" label="周期" align="center" />
        <el-table-column prop="create_time_ycf_yz" label="创建时间" align="center">
          <template #default="{ row }">
            {{ formatTime(row.create_time_ycf_yz) }}
          </template>
        </el-table-column>
        <el-table-column prop="status_ycf_yz" label="状态" align="center">
          <template #default="{ row }">
            <el-tag :type="row.status_ycf_yz === 'paid' ? 'success' : 'warning'">
              {{ row.status_ycf_yz === 'paid' ? '已缴费' : '未缴费' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center">
          <template #default="{ row }">
            <el-button size="small" type="primary" @click="viewDetails(row)">查看详情</el-button>
            <el-button size="small" type="danger" @click="deleteBill(row)" :disabled="row.status_ycf_yz === 'paid'">撤销</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-if="filteredBills.length === 0" description="暂无账单" />
    </div>

    <!-- 添加账单弹窗 -->
    <el-dialog v-model="showAddBill" title="录入新账单" width="400px">
      <el-form :model="newBill" label-width="80px">
        <el-form-item label="账单类型" required>
          <el-select v-model="newBill.type_ycf_yz" placeholder="请选择账单类型">
            <el-option
              v-for="type in billTypes"
              :key="type.id_ycf_yz"
              :label="type.name_ycf_yz"
              :value="type.name_ycf_yz"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="金额" required>
          <el-input-number v-model="newBill.amount_ycf_yz" :min="0.01" :precision="2" :step="0.01" />
        </el-form-item>
        <el-form-item label="周期" required>
          <el-input v-model="newBill.period_ycf_yz" placeholder="例如：2024-03" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddBill = false">取消</el-button>
        <el-button type="primary" @click="addBill" :loading="adding">确认添加</el-button>
      </template>
    </el-dialog>

    <!-- 账单类型管理弹窗 -->
    <el-dialog v-model="showTypeMgr" title="账单类型管理" width="500px">
      <div class="type-mgr">
        <div class="type-list">
          <el-table :data="billTypes" style="width: 100%;">
            <el-table-column prop="name_ycf_yz" label="类型名称" align="center" />
            <el-table-column label="操作" align="center" width="200">
              <template #default="{ row }">
                <el-button size="small" type="primary" @click="editType(row)">编辑</el-button>
                <el-button size="small" type="danger" @click="deleteType(row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div class="type-add">
          <el-input v-model="newTypeName" placeholder="请输入新类型名称" style="width: 200px;" />
          <el-button type="primary" @click="addType" :disabled="!newTypeName">添加</el-button>
        </div>
      </div>
    </el-dialog>

    <!-- 账单详情弹窗 -->
    <el-dialog v-model="showDetails" title="账单详情" width="800px">
      <div v-if="currentBill">
        <div class="bill-info">
          <p><strong>账单类型：</strong>{{ currentBill.type_ycf_yz }}</p>
          <p><strong>金额：</strong>{{ currentBill.amount_ycf_yz }}元</p>
          <p><strong>周期：</strong>{{ currentBill.period_ycf_yz }}</p>
          <p><strong>创建时间：</strong>{{ formatTime(currentBill.create_time_ycf_yz) }}</p>
          <p><strong>状态：</strong>
            <el-tag :type="currentBill.status_ycf_yz === 'paid' ? 'success' : 'warning'">
              {{ currentBill.status_ycf_yz === 'paid' ? '已缴费' : '未缴费' }}
            </el-tag>
          </p>
        </div>
        <h4>缴费明细</h4>
        <el-table :data="paymentList" style="width: 100%;">
          <el-table-column prop="name_ycf_yz" label="姓名" align="center" />
          <el-table-column prop="student_id_ycf_yz" label="学号" align="center" />
          <el-table-column prop="amount_ycf_yz" label="应缴金额" align="center">
            <template #default="{ row }">
              {{ row.amount_ycf_yz }}元
            </template>
          </el-table-column>
          <el-table-column prop="status_ycf_yz" label="状态" align="center">
            <template #default="{ row }">
              <el-tag :type="row.status_ycf_yz === 'paid' ? 'success' : 'danger'">
                {{ row.status_ycf_yz === 'paid' ? '已缴' : '未缴' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="pay_time_ycf_yz" label="缴费时间" align="center">
            <template #default="{ row }">
              {{ row.pay_time_ycf_yz ? formatTime(row.pay_time_ycf_yz) : '-' }}
            </template>
          </el-table-column>
        </el-table>
        <div class="dialog-footer">
          <el-button @click="exportBill(currentBill)">导出账单</el-button>
          <el-button type="primary" @click="showDetails = false">关闭</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<style scoped>
.fee-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.bill-section {
  margin-bottom: 20px;
}

.bill-info {
  margin-bottom: 20px;
  padding: 15px;
  background: #f8f9fa;
  border-radius: 4px;
}

.bill-info p {
  margin: 8px 0;
}

.type-mgr {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.type-list {
  margin-bottom: 20px;
}

.type-add {
  display: flex;
  gap: 10px;
  align-items: center;
}

.dialog-footer {
  margin-top: 20px;
  text-align: right;
}

.filter-bar {
  display: flex;
  align-items: center;
  margin-bottom: 12px;
  gap: 8px;
}
</style> 