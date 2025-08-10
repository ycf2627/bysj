<template>
  <div class="fee-main">
    <div class="fee-card">
      <!-- 宿舍余额展示与充值 -->
      <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:24px;">
        <div>
          <span style="font-size:18px;font-weight:bold;">当前宿舍余额：</span>
          <span :style="{color: balance_ycf_yz < 0 ? 'red' : '#409EFF', fontWeight: 'bold', fontSize: '20px'}">￥{{ typeof balance_ycf_yz === 'number' ? balance_ycf_yz.toFixed(2) : '0.00' }}</span>
        </div>
        <el-button type="primary" size="small" @click="showRecharge_ycf_yz = true">充值</el-button>
        <el-button type="info" size="small" @click="() => { showRechargeBill_ycf_yz = true; fetchRechargeBill_ycf_yz(); }" style="margin-left:8px;">账单</el-button>
      </div>
      <!-- 简单余额柱状图 -->
      <div style="margin-bottom:32px;">
        <h2 class="fee-title">宿舍余额柱状图</h2>
        <v-chart :option="chartOption_ycf_yz" autoresize style="height:220px;width:100%;margin-top:8px;" />
      </div>
      <div style="display:flex;justify-content:space-between;align-items:center;">
      <h2 class="fee-title">水电费缴纳</h2>
        <el-button type="primary" @click="showHistory = true">个人缴费历史</el-button>
      </div>
      <el-table :data="pagedBills" style="width: 100%; margin-bottom: 24px;">
        <el-table-column prop="type_ycf_yz" label="账单类型" align="center" />
        <el-table-column prop="amount_ycf_yz" label="金额" align="center">
          <template #default="{ row }">
            {{ row.amount_ycf_yz }}元
          </template>
        </el-table-column>
        <el-table-column prop="period_ycf_yz" label="账单周期" align="center" />
        <el-table-column prop="status_ycf_yz" label="状态" align="center">
          <template #default="{ row }">
            <el-tag :type="getBillPaidStatus(row) === 'paid' ? 'success' : 'danger'">
              {{ getBillPaidStatus(row) === 'paid' ? '已缴费' : '未缴费' }}
            </el-tag>
            <el-button type="text" size="small" @click="viewDetail(row)">查看详细</el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center">
          <template #default="{ row }">
            <el-button v-if="getBillPaidStatus(row) === 'unpaid'" type="primary" size="small" @click="payBill(row)">支付</el-button>
            <el-tag v-else type="success">已缴费</el-tag>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        background
        layout="prev, pager, next"
        :total="bills_ycf_yz.length"
        :page-size="pageSize"
        v-model:current-page="currentPage"
        style="margin-bottom: 24px; text-align: right;" />
      <div v-if="bills_ycf_yz.length === 0" style="text-align:center;margin:32px 0;">
        <el-empty description="暂无账单" />
      </div>
      <!-- 账单详细弹窗 -->
      <el-dialog v-model="showDetailDialog" title="账单缴费明细" width="600px">
        <el-table :data="detailList" style="width:100%">
          <el-table-column prop="name_ycf_yz" label="姓名" align="center" />
          <el-table-column prop="student_id_ycf_yz" label="学号" align="center" />
          <el-table-column prop="amount_ycf_yz" label="金额" align="center">
            <template #default="{ row }">{{ row.amount_ycf_yz }}元</template>
          </el-table-column>
          <el-table-column prop="pay_time_ycf_yz" label="缴费时间" align="center" />
          <el-table-column prop="status_ycf_yz" label="状态" align="center">
            <template #default="{ row }">
              <el-tag :type="row.status_ycf_yz === 'paid' ? 'success' : 'danger'">
                {{ row.status_ycf_yz === 'paid' ? '已缴费' : '未缴费' }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>
        <div v-if="detailList.length === 0" style="text-align:center;margin:16px 0;color:#999;">暂无缴费记录</div>
        <template #footer>
          <el-button @click="showDetailDialog = false">关闭</el-button>
        </template>
      </el-dialog>
      <!-- 个人缴费历史弹窗 -->
      <el-dialog v-model="showHistory" title="个人缴费历史" width="600px">
        <el-table :data="paidHistoryList" style="width:100%">
          <el-table-column prop="type_ycf_yz" label="账单类型" align="center" />
          <el-table-column prop="amount_ycf_yz" label="金额" align="center">
            <template #default="{ row }">{{ row.amount_ycf_yz }}元</template>
          </el-table-column>
          <el-table-column prop="student_id_ycf_yz" label="学号" align="center" />
          <el-table-column prop="name_ycf_yz" label="姓名" align="center" />
          <el-table-column prop="pay_time_ycf_yz" label="缴费时间" align="center" />
          <el-table-column prop="status_ycf_yz" label="状态" align="center">
            <template #default="{ row }">
              <el-tag :type="row.status_ycf_yz === 'paid' ? 'success' : 'danger'">
                {{ row.status_ycf_yz === 'paid' ? '已缴费' : '未缴费' }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>
        <template #footer>
          <el-button @click="showHistory = false">关闭</el-button>
        </template>
      </el-dialog>
    </div>
    <!-- 充值弹窗 -->
    <el-dialog v-model="showRecharge_ycf_yz" title="宿舍充值" width="320px" @close="rechargeAmount_ycf_yz = ''">
      <el-input v-model="rechargeAmount_ycf_yz" placeholder="请输入充值金额" type="number" min="0.01" />
      <template #footer>
        <el-button @click="showRecharge_ycf_yz = false">取消</el-button>
        <el-button type="primary" @click="handleRecharge_ycf_yz">确认充值</el-button>
      </template>
    </el-dialog>
    <!-- 充值账单弹窗 -->
    <el-dialog v-model="showRechargeBill_ycf_yz" title="宿舍充值账单" width="500px">
      <el-table :data="rechargeBillList_ycf_yz">
        <el-table-column prop="amount_ycf_yz" label="金额" />
        <el-table-column prop="student_id_ycf_yz" label="学号" />
        <el-table-column prop="name_ycf_yz" label="姓名" />
        <el-table-column prop="recharge_time_ycf_yz" label="时间">
          <template #default="{ row }">
            {{ formatTime(row.recharge_time_ycf_yz) }}
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <el-button @click="showRechargeBill_ycf_yz = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, watch } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { use } from 'echarts/core';
import VChart from 'vue-echarts';
import { BarChart, PieChart } from 'echarts/charts';
import { TitleComponent, TooltipComponent, LegendComponent, GridComponent } from 'echarts/components';
import { CanvasRenderer } from 'echarts/renderers';
import dayjs from 'dayjs';
use([BarChart, PieChart, TitleComponent, TooltipComponent, LegendComponent, GridComponent, CanvasRenderer]);

const bills_ycf_yz = ref([]);
const studentId_ycf_yz = localStorage.getItem('student_id_ycf_yz') || '';
const studentPkId_ycf_yz = ref(null);
const dormId_ycf_yz = ref(null);
const showDetailDialog = ref(false);
const detailList = ref([]);
const showHistory = ref(false);
const historyList = ref([]);
const paidHistoryList = computed(() => historyList.value.filter(item => item.status_ycf_yz === 'paid'));
const paymentMap = ref({}); // {bill_id_ycf_yz: FeePayment}
const billPaymentDetailMap = ref({}); // {bill_id_ycf_yz: FeePayment[]}
const studentName_ycf_yz = ref('');
const currentPage = ref(1);
const pageSize = 5;
const pagedBills = computed(() => {
  const start = (currentPage.value - 1) * pageSize;
  return bills_ycf_yz.value.slice(start, start + pageSize);
});
// 图表相关
const chartType_ycf_yz = ref('bar');
const dormFeeList_ycf_yz = ref([]); // 宿舍所有学生的缴费明细
const rechargeStats_ycf_yz = ref([]);
const balance_ycf_yz = ref(0);
const showRecharge_ycf_yz = ref(false);
const rechargeAmount_ycf_yz = ref('');
const chartOption_ycf_yz = ref({});
const showRechargeBill_ycf_yz = ref(false);
const rechargeBillList_ycf_yz = ref([]);

const formatTime = (val) => {
  if (!val) return '';
  return dayjs(val).format('YYYY年MM月DD日 HH:mm:ss');
};

const fetchStudentInfo = async () => {
  if (!studentId_ycf_yz) {
    ElMessage.error('未获取到学号，请重新登录');
    return;
  }
  const res = await fetch(`/api/students/studentId/${studentId_ycf_yz}`);
  const data = await res.json();
  if ((data.code === 200 || data.code_ycf_yz === 200) && data.data) {
    dormId_ycf_yz.value = data.data.dorm_id_ycf_yz;
    studentPkId_ycf_yz.value = data.data.id_ycf_yz || data.data.pkId || data.data.id;
    // 拿到宿舍ID后再查余额和充值统计
    fetchBalance_ycf_yz();
    fetchRechargeStats_ycf_yz();
  } else {
    // 新增：尝试从localStorage解析id_ycf_yz
    try {
      const stuStr = localStorage.getItem('student_ycf_yz');
      if (stuStr) {
        const stuObj = JSON.parse(stuStr);
        if (stuObj.id_ycf_yz) {
          studentPkId_ycf_yz.value = stuObj.id_ycf_yz;
        }
        if (stuObj.dorm_id_ycf_yz) {
          dormId_ycf_yz.value = stuObj.dorm_id_ycf_yz;
        }
      }
    } catch (e) {}
  }
};

const fetchBalance_ycf_yz = async () => {
  if (!dormId_ycf_yz.value) return;
  const res = await fetch(`/api/dorms/${dormId_ycf_yz.value}/balance_ycf_yz`);
  const data = await res.json();
  if (data.code === 200 || data.code_ycf_yz === 200) {
    balance_ycf_yz.value = data.data ?? data.data_ycf_yz ?? 0;
  }
};

const fetchRechargeStats_ycf_yz = async () => {
  if (!dormId_ycf_yz.value) return;
  const res = await fetch(`/api/dorms/${dormId_ycf_yz.value}/recharge_stats_ycf_yz`);
  const data = await res.json();
  if (data.code === 200 || data.code_ycf_yz === 200) {
    rechargeStats_ycf_yz.value = data.data ?? data.data_ycf_yz ?? [];
    updateChartOption();
  } else {
    rechargeStats_ycf_yz.value = [];
    updateChartOption();
  }
};

const updateChartOption = () => {
  if (!rechargeStats_ycf_yz.value || rechargeStats_ycf_yz.value.length === 0) {
    chartOption_ycf_yz.value = {
      xAxis: { type: 'category', data: [] },
      yAxis: { type: 'value' },
      series: [{ data: [], type: 'bar' }],
      title: { text: '暂无充值数据', left: 'center', top: '40%' }
    };
    return;
  }
  chartOption_ycf_yz.value = {
    tooltip: {},
    xAxis: {
      type: 'category',
      data: rechargeStats_ycf_yz.value.map(item => item.name_ycf_yz || item.student_id_ycf_yz || '未知')
    },
    yAxis: { type: 'value' },
    series: [{
      data: rechargeStats_ycf_yz.value.map(item => item.total_amount_ycf_yz || 0),
      type: 'bar',
      label: { show: true, position: 'top' }
    }],
    title: { text: '宿舍充值统计', left: 'center' }
  };
};

const handleRecharge_ycf_yz = async () => {
  if (!dormId_ycf_yz.value) {
    ElMessage.error('未获取到宿舍ID，无法充值');
    return;
  }
  if (!studentPkId_ycf_yz.value) {
    ElMessage.error('未获取到学生主键ID，无法充值');
    return;
  }
  const amount = parseFloat(rechargeAmount_ycf_yz.value);
  if (!amount || amount <= 0) {
    ElMessage.error('请输入有效的充值金额');
    return;
  }
  const res = await fetch(`/api/dorms/${dormId_ycf_yz.value}/recharge_ycf_yz?amount_ycf_yz=${amount}&student_id_ycf_yz=${studentPkId_ycf_yz.value}`,
    { method: 'POST' });
  const data = await res.json();
  if ((data.code === 200 || data.code_ycf_yz === 200) && (data.data === true || data.data_ycf_yz === true)) {
    ElMessage.success('充值成功');
    showRecharge_ycf_yz.value = false;
    rechargeAmount_ycf_yz.value = '';
    fetchBalance_ycf_yz();
    fetchRechargeStats_ycf_yz();
  } else {
    ElMessage.error('充值失败');
  }
};

const fetchRechargeBill_ycf_yz = async () => {
  if (!dormId_ycf_yz.value) return;
  const res = await fetch(`/api/dorms/${dormId_ycf_yz.value}/recharge_records_ycf_yz`);
  const data = await res.json();
  if (data.code === 200 || data.code_ycf_yz === 200) {
    rechargeBillList_ycf_yz.value = data.data ?? data.data_ycf_yz ?? [];
  } else {
    rechargeBillList_ycf_yz.value = [];
  }
};

async function fetchBills() {
  if (!studentId_ycf_yz) {
    ElMessage.error('未登录');
      return;
    }
  try {
    // 1. 查当前学生信息，拿宿舍ID
    const stuRes = await fetch(`/api/students/studentId/${studentId_ycf_yz}`);
    const stuData = await stuRes.json();
    if (stuData.code_ycf_yz === 200 && stuData.data_ycf_yz) {
      dormId_ycf_yz.value = stuData.data_ycf_yz.dorm_id_ycf_yz;
      studentName_ycf_yz.value = stuData.data_ycf_yz.name_ycf_yz;
    } else {
      ElMessage.error('获取学生信息失败');
        return;
      }
    // 2. 查本宿舍所有账单
    const billRes = await fetch(`/api/fee_bills_ycf_yz/dorm/${dormId_ycf_yz.value}`);
      const billData = await billRes.json();
      if (billData.code_ycf_yz === 200) {
      bills_ycf_yz.value = billData.data_ycf_yz || [];
    } else {
      bills_ycf_yz.value = [];
      ElMessage.error(billData.msg_ycf_yz || '获取账单失败');
      return;
      }
    // 3. 查个人所有缴费记录，做成map方便查状态
    const payRes = await fetch(`/api/fee_payments_ycf_yz?student_id_ycf_yz=${studentId_ycf_yz}`);
    const payData = await payRes.json();
    if (payData.code_ycf_yz === 200) {
      const map = {};
      (payData.data_ycf_yz || []).forEach(item => {
        map[item.bill_id_ycf_yz] = item;
      });
      paymentMap.value = map;
      historyList.value = payData.data_ycf_yz || [];
    } else {
      paymentMap.value = {};
      historyList.value = [];
    }
    // 4. 查所有账单的缴费明细，做成map
    const detailMap = {};
    for (const bill of bills_ycf_yz.value) {
      const res = await fetch(`/api/fee_payments_ycf_yz/bill/${bill.id_ycf_yz}`);
      const data = await res.json();
      if (data.code_ycf_yz === 200) {
        detailMap[bill.id_ycf_yz] = data.data_ycf_yz || [];
      } else {
        detailMap[bill.id_ycf_yz] = [];
      }
    }
    billPaymentDetailMap.value = detailMap;
    // 5. 查本宿舍所有学生的最新缴费明细（用于图表）
    const dormFeeRes = await fetch(`/api/fee_payments_ycf_yz/dorm/${dormId_ycf_yz.value}`);
    const dormFeeData = await dormFeeRes.json();
    if (dormFeeData.code_ycf_yz === 200) {
      dormFeeList_ycf_yz.value = dormFeeData.data_ycf_yz || [];
    } else {
      dormFeeList_ycf_yz.value = [];
    }
  } catch (error) {
    bills_ycf_yz.value = [];
    paymentMap.value = {};
    historyList.value = [];
    billPaymentDetailMap.value = {};
    dormFeeList_ycf_yz.value = [];
    ElMessage.error('获取账单失败');
  }
}

function getBillPaidStatus(bill) {
  const arr = billPaymentDetailMap.value[bill.id_ycf_yz] || [];
  return arr.some(item => item.status_ycf_yz === 'paid') ? 'paid' : 'unpaid';
}

function getMyPaymentId(bill) {
  const pay = paymentMap.value[bill.id_ycf_yz];
  return pay ? pay.id_ycf_yz : null;
}

async function payBill(bill) {
  const id = getMyPaymentId(bill);
  if (!id) {
    ElMessage.error('未找到你的缴费记录');
    return;
  }
  try {
    await ElMessageBox.confirm('确认要支付该账单吗？', '支付确认', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    });
    const res = await fetch('/api/fee_payments_ycf_yz/pay', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id_ycf_yz: id })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      ElMessage.success('缴费成功');
      fetchBills();
    } else {
      ElMessage.error(data.msg_ycf_yz || '缴费失败');
    }
  } catch (e) {
    // 用户取消
  }
}

async function viewDetail(bill) {
  // 获取本账单下所有缴费明细，只显示已缴费的
  try {
    const res = await fetch(`/api/fee_payments_ycf_yz/bill/${bill.id_ycf_yz}`);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      // 只显示已缴费的缴费记录
      const paidList = (data.data_ycf_yz || []).filter(item => item.status_ycf_yz === 'paid');
      detailList.value = paidList;
      showDetailDialog.value = true;
    } else {
      detailList.value = [];
      showDetailDialog.value = false;
      ElMessage.error(data.msg_ycf_yz || '获取明细失败');
    }
  } catch (error) {
    detailList.value = [];
    showDetailDialog.value = false;
    ElMessage.error('获取明细失败');
  }
}

watch(dormId_ycf_yz, (newVal) => {
  if (newVal) {
    fetchBalance_ycf_yz();
    fetchRechargeStats_ycf_yz();
  }
});

onMounted(() => {
  fetchStudentInfo();
  fetchBills();
});
</script>

<style scoped>
.fee-main {
  display: flex;
  justify-content: center;
  align-items: flex-start;
  min-height: 80vh;
  background: #f7f8fa;
  padding: 32px 0;
}
.fee-card {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.06);
  padding: 32px 36px 24px 36px;
  min-width: 600px;
  max-width: 700px;
}
.fee-title {
  font-size: 26px;
  font-weight: bold;
  text-align: center;
  margin-bottom: 28px;
  letter-spacing: 2px;
}
</style> 