<template>
  <div class="dorm-mgr-card">
    <h3>宿舍管理</h3>
    <button class="add-btn" @click="showAdd = true">新增宿舍</button>
    <table class="dorm-table">
      <thead>
        <tr>
          <th>楼栋</th>
          <th>房间号</th>
          <th>容量</th>
          <th>楼层</th>
          <th>类型</th>
          <th>状态</th>
          <th>当前人数</th>
          <th>余额</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in pagedDorms_ycf_yz" :key="item.id_ycf_yz">
          <td>{{ item.building_ycf_yz }}</td>
          <td>{{ item.room_ycf_yz }}</td>
          <td>{{ item.capacity_ycf_yz }}</td>
          <td>{{ item.floor_ycf_yz }}</td>
          <td>{{ item.type_ycf_yz }}</td>
          <td>{{ statusText(item.status_ycf_yz) }}</td>
          <td>{{ item.occupied_ycf_yz || 0 }}</td>
          <td>￥{{ item.balance_ycf_yz?.toFixed(2) ?? '0.00' }}</td>
          <td>
            <button class="edit-btn" @click="edit(item)">编辑</button>
            <button class="del-btn" @click="del(item)">删除</button>
            <button class="edit-btn" @click="showMembers(item)">查看成员</button>
            <button class="edit-btn" @click="openFeeDialog(item)">水电费管理</button>
          </td>
        </tr>
        <tr v-if="dorms_ycf_yz.length===0"><td colspan="8"><el-empty description="暂无宿舍" /></td></tr>
      </tbody>
    </table>
    <el-pagination
      v-if="dorms_ycf_yz.length > dormPageSize_ycf_yz"
      :current-page="dormCurrentPage_ycf_yz"
      :page-size="dormPageSize_ycf_yz"
      :total="dorms_ycf_yz.length"
      @current-change="val => dormCurrentPage_ycf_yz.value = val"
      layout="prev, pager, next"
      style="margin-top:12px; text-align:right;"
    />
    <!-- 新增/编辑弹窗 -->
    <div v-if="showAdd || showEdit" class="modal-bg">
      <div class="modal-card">
        <h4>{{ showAdd ? '新增' : '编辑' }}宿舍</h4>
        <form @submit.prevent="showAdd ? add() : update()">
          <div class="form-row">
            <label>楼栋：</label>
            <input v-model="form.building_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>房间号：</label>
            <input v-model="form.room_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>容量：</label>
            <input v-model.number="form.capacity_ycf_yz" type="number" min="1" required />
          </div>
          <div class="form-row">
            <label>楼层：</label>
            <input v-model.number="form.floor_ycf_yz" type="number" min="1" required />
          </div>
          <div class="form-row">
            <label>类型：</label>
            <input v-model="form.type_ycf_yz" required />
          </div>
          <div class="form-row">
            <label>状态：</label>
            <select v-model="form.status_ycf_yz">
              <option value="available">可用</option>
              <option value="unavailable">不可用</option>
              <option value="full">已满</option>
            </select>
          </div>
          <div class="btn-row">
            <button type="submit">保存</button>
            <button type="button" @click="close">取消</button>
          </div>
        </form>
      </div>
    </div>
    <!-- 删除确认 -->
    <div v-if="delItem" class="modal-bg">
      <div class="modal-card">
        <h4>确认删除？</h4>
        <p>楼栋：{{ delItem.building_ycf_yz }}，房间号：{{ delItem.room_ycf_yz }}</p>
        <div class="btn-row">
          <button @click="doDel">确认</button>
          <button @click="delItem=null">取消</button>
        </div>
      </div>
    </div>
    <!-- 新增成员弹窗 -->
    <div v-if="showMemberModal" class="modal-bg">
      <div class="modal-card member-full-dialog">
        <h3 style="text-align:center;margin-bottom:18px;">宿舍成员 - {{ memberDorm.building_ycf_yz }}-{{ memberDorm.room_ycf_yz }}</h3>
        <button class="close-btn" @click="showMemberModal=false">×</button>
        <div style="border-bottom:1.5px solid #e5e7eb;margin-bottom:18px;"></div>
        <table class="student-table">
          <thead>
            <tr>
              <th>学号</th>
              <th>姓名</th>
              <th>班级</th>
              <th>手机号</th>
              <th>宿舍</th>
              <th>性别</th>
              <th>邮箱</th>
              <th>状态</th>
              <th>创建时间</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="stu in memberList" :key="stu.id_ycf_yz">
              <td>{{ stu.student_id_ycf_yz }}</td>
              <td>{{ stu.name_ycf_yz }}</td>
              <td>{{ stu.class_ycf_yz }}</td>
              <td>{{ stu.phone_ycf_yz }}</td>
              <td>{{ memberDorm.building_ycf_yz + '-' + memberDorm.room_ycf_yz }}</td>
              <td>{{ stu.gender_ycf_yz }}</td>
              <td>{{ stu.email_ycf_yz }}</td>
              <td>{{ stu.status_ycf_yz === 'active' ? '在读' : (stu.status_ycf_yz === 'inactive' ? '非在读' : stu.status_ycf_yz) }}</td>
              <td>{{ stu.created_at_ycf_yz }}</td>
              <td>
                <button class="edit-btn" @click="openTransferDialog(stu)">调宿</button>
                <button class="del-btn" @click="openQuitDialog(stu)">退宿</button>
              </td>
            </tr>
            <tr v-if="memberList.length===0"><td colspan="10" class="empty-tip">暂无成员</td></tr>
          </tbody>
        </table>
      </div>
    </div>
    <!-- 调宿弹窗 -->
    <div v-if="showTransfer" class="modal-bg">
      <div class="modal-card" style="min-width:350px;max-width:90vw;">
        <h4>调宿 - {{ transferStudent.name_ycf_yz }}（{{ transferStudent.student_id_ycf_yz }}）</h4>
        <form @submit.prevent="doTransferDorm">
          <div class="form-row">
            <label>目标宿舍：</label>
            <select v-model="targetDormId" required>
              <option value="" disabled>请选择</option>
              <option v-for="dorm in dorms_ycf_yz" :key="dorm.id_ycf_yz" :value="dorm.id_ycf_yz" :disabled="dorm.occupied_ycf_yz>=dorm.capacity_ycf_yz || dorm.id_ycf_yz===memberDorm.id_ycf_yz">
                {{ dorm.building_ycf_yz + '-' + dorm.room_ycf_yz }}（{{ dorm.occupied_ycf_yz }}/{{ dorm.capacity_ycf_yz }}）
              </option>
            </select>
          </div>
          <div class="btn-row">
            <button type="submit">确认调宿</button>
            <button type="button" @click="showTransfer=false">取消</button>
          </div>
        </form>
      </div>
    </div>
    <!-- 退宿弹窗 -->
    <div v-if="showQuit" class="modal-bg">
      <div class="modal-card" style="min-width:350px;max-width:90vw;">
        <h4>退宿 - {{ quitStudent.name_ycf_yz }}（{{ quitStudent.student_id_ycf_yz }}）</h4>
        <p>确认让该学生退宿吗？</p>
        <div class="btn-row">
          <button @click="doQuitDorm">确认</button>
          <button @click="showQuit=false">取消</button>
        </div>
      </div>
    </div>
    <!-- 水电费缴纳弹窗 -->
    <div v-if="showFeeModal" class="modal-bg">
      <div class="modal-card" style="min-width:600px;max-width:95vw;">
        <h3 style="text-align:center;margin-bottom:18px;">水电费管理 - {{ feeDorm.building_ycf_yz }}-{{ feeDorm.room_ycf_yz }}</h3>
        <button class="close-btn" @click="showFeeModal=false">×</button>
        <div style="margin-bottom:18px;display:flex;justify-content:space-between;align-items:center;">
          <button @click="openAddFeeDialog">录入新账单</button>
          <button @click="showTypeMgr=true">账单类型管理</button>
        </div>
        <table class="bill-table">
          <thead><tr><th>账单类型</th><th>金额</th><th>周期</th><th>创建时间</th><th>状态</th><th>操作</th></tr></thead>
          <tbody>
            <tr v-for="bill in pagedFeeBills" :key="bill.id_ycf_yz">
              <td>{{ bill.type_ycf_yz }}</td>
              <td>{{ bill.amount_ycf_yz }}</td>
              <td>{{ bill.period_ycf_yz }}</td>
              <td>{{ formatTime(bill.create_time_ycf_yz) }}</td>
              <td>
                <el-tag :type="getBillPaidStatus(bill)==='paid'?'success':'danger'">
                  {{ getBillPaidStatus(bill)==='paid'?'已缴费':'未缴费' }}
                </el-tag>
              </td>
              <td>
                <button @click="viewFeeShare(bill)">查看详情</button>
                <button style="margin-left:8px;" @click="deleteBill(bill)" :disabled="deletingBill">删除</button>
              </td>
            </tr>
            <tr v-if="feeBills.length===0"><td colspan="6" class="empty-tip">暂无账单</td></tr>
          </tbody>
        </table>
        <el-pagination
          v-if="feeBills.length > feeBillPageSize"
          v-model:current-page="feeBillCurrentPage"
          :page-size="feeBillPageSize"
          :total="feeBills.length"
          layout="prev, pager, next"
          style="margin-top:12px; text-align:right;" />
        <!-- 新增账单弹窗 -->
        <div v-if="showAddFee" class="modal-bg">
          <div class="modal-card" style="min-width:350px;max-width:90vw;">
            <h4>录入新账单</h4>
            <form @submit.prevent="addFee">
              <div class="form-row">
                <label>账单类型：</label>
                <select v-model="newFee.type_ycf_yz" required>
                  <option v-for="type in billTypes" :key="type.id_ycf_yz" :value="type.name_ycf_yz">{{ type.name_ycf_yz }}</option>
                </select>
              </div>
              <div class="form-row">
                <label>金额：</label>
                <input v-model.number="newFee.amount_ycf_yz" type="number" min="0.01" step="0.01" required />
              </div>
              <div class="form-row">
                <label>周期：</label>
                <input v-model="newFee.period_ycf_yz" readonly />
              </div>
              <div class="btn-row">
                <button type="submit">保存</button>
                <button type="button" @click="showAddFee=false">取消</button>
              </div>
            </form>
          </div>
        </div>
        <!-- 账单类型管理弹窗 -->
        <div v-if="showTypeMgr" class="modal-bg">
          <div class="modal-card" style="min-width:350px;max-width:90vw;">
            <h4>账单类型管理</h4>
            <table class="bill-table">
              <thead><tr><th>类型名称</th><th>操作</th></tr></thead>
              <tbody>
                <tr v-for="type in billTypes" :key="type.id_ycf_yz">
                  <td>
                    <input v-model="type.editName_ycf_yz" :placeholder="type.name_ycf_yz" style="width:120px;" />
                  </td>
                  <td>
                    <button @click="updateType(type)">修改</button>
                    <button @click="deleteType(type)">删除</button>
                  </td>
                </tr>
                <tr>
                  <td><input v-model="newTypeName" placeholder="新类型名称" style="width:120px;" /></td>
                  <td><button @click="addType">新增</button></td>
                </tr>
              </tbody>
            </table>
            <div class="btn-row"><button @click="showTypeMgr=false">关闭</button></div>
          </div>
        </div>
        <!-- 缴费明细弹窗 -->
        <div v-if="showShareModal" class="modal-bg">
          <div class="modal-card" style="min-width:400px;max-width:90vw;">
            <h4>缴费明细 - {{ currentBill.type_ycf_yz }}（{{ currentBill.period_ycf_yz }}）</h4>
            <button class="close-btn" @click="showShareModal=false">×</button>
            <table class="share-table">
              <thead><tr><th>姓名</th><th>学号</th><th>应缴金额</th><th>缴费时间</th><th>状态</th></tr></thead>
              <tbody>
                <tr v-for="payment in payments" :key="payment.id_ycf_yz">
                  <td>{{ payment.name_ycf_yz }}</td>
                  <td>{{ payment.student_id_ycf_yz }}</td>
                  <td>{{ payment.amount_ycf_yz }}</td>
                  <td>{{ formatTime(payment.pay_time_ycf_yz) }}</td>
                  <td>{{ payment.status_ycf_yz==='paid'?'已缴费':'未缴费' }}</td>
                </tr>
                <tr v-if="payments.length===0"><td colspan="5" class="empty-tip">暂无缴费记录</td></tr>
              </tbody>
            </table>
            <div style="text-align:right;margin-top:12px;">
              <button @click="payAllAdmin(currentBill)">模拟全额缴费</button>
              <button style="margin-left:12px;" @click="showShareModal=false">取消</button>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div v-if="msg" class="msg">{{ msg }}</div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch, computed } from 'vue'
import dayjs from 'dayjs'
import * as XLSX from 'xlsx'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const dorms_ycf_yz = ref([])
const showAdd = ref(false)
const showEdit = ref(false)
const delItem = ref(null)
const msg = ref('')
const form = reactive({
  id_ycf_yz: null,
  building_ycf_yz: '',
  room_ycf_yz: '',
  capacity_ycf_yz: 4,
  floor_ycf_yz: 1,
  type_ycf_yz: '',
  status_ycf_yz: 'available'
})
const showMemberModal = ref(false)
const memberList = ref([])
const memberDorm = ref({})
const delLoading = ref(false)
const showTypeMgr = ref(false)
const billTypes = ref([])
const newTypeName = ref('')
const payments = ref([])
const billPaymentDetailMap = ref({})
const deletingBill = ref(false)

// 分页相关
const dormPageSize_ycf_yz = 5
const dormCurrentPage_ycf_yz = ref(1)
const pagedDorms_ycf_yz = computed(() => {
  const start = (dormCurrentPage_ycf_yz.value - 1) * dormPageSize_ycf_yz
  return dorms_ycf_yz.value.slice(start, start + dormPageSize_ycf_yz)
})

// 获取所有宿舍（带当前人数）
async function fetchDorms() {
  const res = await fetch('/api/dorms/statistics')
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    // 兼容主键字段
    dorms_ycf_yz.value = data.data_ycf_yz.map(d => ({
      ...d,
      id_ycf_yz: d.id_ycf_yz || d.dorm_id_ycf_yz
    }))
  }
}
onMounted(fetchDorms)

function close() {
  showAdd.value = false
  showEdit.value = false
  form.id_ycf_yz = null
  form.building_ycf_yz = ''
  form.room_ycf_yz = ''
  form.capacity_ycf_yz = 4
  form.floor_ycf_yz = 1
  form.type_ycf_yz = ''
  form.status_ycf_yz = 'available'
}
function edit(item) {
  form.id_ycf_yz = item.id_ycf_yz
  form.building_ycf_yz = item.building_ycf_yz
  form.room_ycf_yz = item.room_ycf_yz
  form.capacity_ycf_yz = item.capacity_ycf_yz
  form.floor_ycf_yz = item.floor_ycf_yz
  form.type_ycf_yz = item.type_ycf_yz
  form.status_ycf_yz = item.status_ycf_yz
  showEdit.value = true
}
function showMembers(item) {
  // 兼容不同接口返回的主键字段
  const dormId = item.id_ycf_yz || item.dorm_id_ycf_yz;
  if (!dormId) {
    msg.value = '宿舍ID无效，无法查询成员';
    return;
  }
  memberDorm.value = item
  memberList.value = []
  showMemberModal.value = true
  fetch(`/api/students/dorm/${dormId}`).then(res=>res.json()).then(data=>{
    if(data.code_ycf_yz===200) memberList.value = data.data_ycf_yz
  })
}
async function add() {
  const res = await fetch('/api/dorms', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      building_ycf_yz: form.building_ycf_yz,
      room_ycf_yz: form.room_ycf_yz,
      capacity_ycf_yz: form.capacity_ycf_yz,
      floor_ycf_yz: form.floor_ycf_yz,
      type_ycf_yz: form.type_ycf_yz,
      status_ycf_yz: form.status_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '新增成功';
    close();
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '新增失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
async function update() {
  const res = await fetch('/api/dorms', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      id_ycf_yz: form.id_ycf_yz,
      building_ycf_yz: form.building_ycf_yz,
      room_ycf_yz: form.room_ycf_yz,
      capacity_ycf_yz: form.capacity_ycf_yz,
      floor_ycf_yz: form.floor_ycf_yz,
      type_ycf_yz: form.type_ycf_yz,
      status_ycf_yz: form.status_ycf_yz
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '修改成功';
    close();
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '修改失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
function del(item) {
  delItem.value = item
}
async function doDel() {
  if(delItem.value.occupied_ycf_yz && delItem.value.occupied_ycf_yz>0){
    msg.value = '该宿舍有学生入住，不能删除！';
    setTimeout(()=>{msg.value='';delItem.value=null}, 1800)
    return;
  }
  delLoading.value = true
  const res = await fetch(`/api/dorms/${delItem.value.id_ycf_yz}`, { method: 'DELETE' })
  const data = await res.json()
  delLoading.value = false
  if (data.code_ycf_yz === 200) {
    msg.value = '删除成功';
    delItem.value = null;
    fetchDorms();
  } else {
    msg.value = data.message_ycf_yz || '删除失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
// 状态中文映射
function statusText(status) {
  if (status === 'available') return '可用';
  if (status === 'unavailable') return '不可用';
  if (status === 'full') return '已满';
  return status;
}
// 调宿与退宿弹窗相关
const showTransfer = ref(false)
const transferStudent = ref({})
const targetDormId = ref('')
const showQuit = ref(false)
const quitStudent = ref({})
function openTransferDialog(stu) {
  transferStudent.value = stu
  targetDormId.value = ''
  showTransfer.value = true
}
function openQuitDialog(stu) {
  quitStudent.value = stu
  showQuit.value = true
}
async function doTransferDorm() {
  if (!targetDormId.value) {
    msg.value = '请选择目标宿舍';
    return;
  }
  // 先获取学生完整信息
  const resInfo = await fetch(`/api/students/${transferStudent.value.id_ycf_yz}`);
  const dataInfo = await resInfo.json();
  if (dataInfo.code_ycf_yz !== 200 || !dataInfo.data_ycf_yz) {
    msg.value = '获取学生信息失败';
    return;
  }
  const stu = dataInfo.data_ycf_yz;
  // 构造完整数据，修改宿舍ID
  const updateData = {
    ...stu,
    dorm_id_ycf_yz: targetDormId.value
  };
  // 发送全量更新
  const res = await fetch(`/api/students/${transferStudent.value.id_ycf_yz}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(updateData)
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '调宿成功';
    showTransfer.value = false;
    fetchDorms();
    showMembers(memberDorm.value);
  } else {
    msg.value = data.msg_ycf_yz || '调宿失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
async function doQuitDorm() {
  // 发送退宿请求
  const res = await fetch('/api/dorm_quit_applications_ycf_yz', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      student_id_ycf_yz: quitStudent.value.id_ycf_yz,
      dorm_id_ycf_yz: memberDorm.value.id_ycf_yz,
      reason_ycf_yz: '管理员退宿操作'
    })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    msg.value = '退宿申请已提交';
    showQuit.value = false;
    fetchDorms();
    showMembers(memberDorm.value);
  } else {
    msg.value = data.msg_ycf_yz || '退宿失败';
  }
  setTimeout(()=>msg.value='', 1500)
}
// 水电费缴纳相关
const showFeeModal = ref(false)
const feeDorm = ref({})
const feeBills = ref([])
const showAddFee = ref(false)
const newFee = ref({
  type_ycf_yz: '',
  amount_ycf_yz: 0,
  period_ycf_yz: ''
})
const showShareModal = ref(false)
const currentBill = ref({})
const feeBillPageSize = 5
const feeBillCurrentPage = ref(1)
const pagedFeeBills = computed(() => {
  const start = (feeBillCurrentPage.value - 1) * feeBillPageSize
  return feeBills.value.slice(start, start + feeBillPageSize)
})
function openFeeDialog(dorm) {
  // 校验宿舍对象id_ycf_yz
  if (!dorm.id_ycf_yz || isNaN(Number(dorm.id_ycf_yz))) {
    ElMessage.error('当前宿舍ID无效，无法录入账单');
    return;
  }
  feeDorm.value = dorm;
  showFeeModal.value = true;
  fetchFeeBills(dorm.id_ycf_yz);
}
async function fetchFeeBills(dormId) {
  const res = await fetch(`/api/fee_bills_ycf_yz/dorm/${dormId}`)
  const data = await res.json()
  if (data.code_ycf_yz === 200 || data.code_ycf_yz === 200) {
    feeBills.value = (data.data_ycf_yz || []).map(bill => ({
      ...bill,
      type_ycf_yz: bill.type_ycf_yz || '',
      amount_ycf_yz: bill.amount_ycf_yz || 0,
      period_ycf_yz: bill.period_ycf_yz || '',
      create_time_ycf_yz: bill.create_time_ycf_yz || bill.createTime || bill.create_time || '',
      status_ycf_yz: bill.status_ycf_yz || '',
      id_ycf_yz: bill.id_ycf_yz
    }))
    // 查所有账单的缴费明细
    const detailMap = {};
    for (const bill of feeBills.value) {
      const res = await fetch(`/api/fee_payments_ycf_yz/bill/${bill.id_ycf_yz}`);
      const data = await res.json();
      if (data.code_ycf_yz === 200) {
        detailMap[bill.id_ycf_yz] = data.data_ycf_yz || [];
      } else {
        detailMap[bill.id_ycf_yz] = [];
      }
    }
    billPaymentDetailMap.value = detailMap;
  } else {
    feeBills.value = [];
    billPaymentDetailMap.value = {};
  }
}
function openAddFeeDialog() {
  newFee.value = {
    type_ycf_yz: '',
    amount_ycf_yz: 0,
    period_ycf_yz: getCurrentPeriod()
  };
  showAddFee.value = true;
}
async function addFee() {
  // 打印调试参数
  console.log('addFee参数', {
    dorm_id_ycf_yz: feeDorm.value.id_ycf_yz,
    type_ycf_yz: newFee.value.type_ycf_yz,
    amount_ycf_yz: Number(newFee.value.amount_ycf_yz),
    period_ycf_yz: newFee.value.period_ycf_yz
  });
  // 严格校验所有字段
  if (
    !feeDorm.value.id_ycf_yz ||
    !newFee.value.type_ycf_yz ||
    newFee.value.amount_ycf_yz === undefined ||
    newFee.value.amount_ycf_yz === null ||
    newFee.value.amount_ycf_yz === '' ||
    isNaN(Number(newFee.value.amount_ycf_yz)) ||
    Number(newFee.value.amount_ycf_yz) <= 0 ||
    !newFee.value.period_ycf_yz
  ) {
    ElMessage.warning('请填写完整且正确的信息，宿舍ID不能为空');
    return;
  }
  try {
  const res = await fetch('/api/fee_bills_ycf_yz', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      dorm_id_ycf_yz: feeDorm.value.id_ycf_yz,
        type_ycf_yz: newFee.value.type_ycf_yz,
        amount_ycf_yz: Number(newFee.value.amount_ycf_yz),
        period_ycf_yz: newFee.value.period_ycf_yz
    })
  })
    const data = await res.json();
  if (data.code_ycf_yz === 200) {
      ElMessage.success('添加成功');
      showAddFee.value = false;
      newFee.value = { type_ycf_yz: '', amount_ycf_yz: 0, period_ycf_yz: '' };
      await fetchFeeBills(feeDorm.value.id_ycf_yz);
  } else {
      ElMessage.error(data.message_ycf_yz || data.msg_ycf_yz || '添加失败');
    }
  } catch (error) {
    ElMessage.error('添加失败');
  }
}
function viewFeeShare(bill) {
  currentBill.value = bill
  showShareModal.value = true
  fetchPayments(bill.id_ycf_yz)
}
async function fetchPayments(billId) {
  const res = await fetch(`/api/fee_payments_ycf_yz/bill/${billId}`)
  const data = await res.json()
  if (data.code_ycf_yz === 200) payments.value = (data.data_ycf_yz || []).filter(item => item.status_ycf_yz === 'paid')
}
async function payAllAdmin(bill) {
  // 管理员模拟全额缴费
  const res = await fetch('/api/fee_payments_ycf_yz/payAll', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ bill_id_ycf_yz: bill.id_ycf_yz, payer_id_ycf_yz: 'admin' })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    fetchPayments(bill.id_ycf_yz)
    fetchFeeBills(feeDorm.value.id_ycf_yz)
  } else {
    msg.value = data.msg_ycf_yz || '全额缴费失败'
  }
}
// 新增账单弹窗周期自动填充为当前年月
function getCurrentPeriod() {
  const now = new Date();
  return now.getFullYear() + '-' + String(now.getMonth()+1).padStart(2,'0');
}
watch(showAddFee, (val) => {
  if (val) {
    newFee.value.period_ycf_yz = getCurrentPeriod();
    fetchBillTypes();
  }
})
// 获取账单类型
async function fetchBillTypes() {
  const res = await fetch('/api/fee_bill_types_ycf_yz')
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    billTypes.value = (data.data_ycf_yz || []).map(t => ({...t, editName_ycf_yz: t.name_ycf_yz}))
  }
}
// 新增类型
async function addType() {
  if (!newTypeName.value) {
    ElMessage.warning('请输入类型名称');
    return;
  }
  const res = await fetch('/api/fee_bill_types_ycf_yz', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name_ycf_yz: newTypeName.value })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    newTypeName.value = ''
    fetchBillTypes()
    ElMessage.success('添加成功');
  } else {
    ElMessage.error(data.msg_ycf_yz || '添加失败');
  }
}
// 修改类型
async function updateType(type) {
  if (!type.editName_ycf_yz || type.editName_ycf_yz === type.name_ycf_yz) {
    ElMessage.info('未做修改');
    return;
  }
  const res = await fetch('/api/fee_bill_types_ycf_yz', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ id_ycf_yz: type.id_ycf_yz, name_ycf_yz: type.editName_ycf_yz })
  })
  const data = await res.json()
  if (data.code_ycf_yz === 200) {
    fetchBillTypes()
    ElMessage.success('修改成功');
  } else {
    ElMessage.error(data.msg_ycf_yz || '修改失败');
  }
}
// 删除类型
async function deleteType(type) {
  if (!type.id_ycf_yz) return
  try {
    await ElMessageBox.confirm('确定要删除该类型吗？', '提示', { type: 'warning', zIndex: 5000 });
    const res = await fetch(`/api/fee_bill_types_ycf_yz/${type.id_ycf_yz}`, { method: 'DELETE' })
    const data = await res.json()
    if (data.code_ycf_yz === 200) {
      fetchBillTypes()
      ElMessage.success('删除成功');
    } else {
      ElMessage.error(data.msg_ycf_yz || '删除失败');
    }
  } catch (error) {
    if (error !== 'cancel') ElMessage.error('删除失败');
  }
}
// 账单导出
function exportBill(bill) {
  window.open(`/api/fee_payments_ycf_yz/export_ycf_yz/${bill.id_ycf_yz}`)
}
// 账单撤销
async function deleteBill(bill) {
  if (deletingBill.value) return; // 防止重复弹窗
  deletingBill.value = true;
  try {
    await ElMessageBox.confirm('确认要删除该账单吗？', '提示', { type: 'warning', zIndex: 5000 });
    const res = await fetch(`/api/fee_bills_ycf_yz/${bill.id_ycf_yz}`, { method: 'DELETE' });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      ElMessage.success('删除成功');
      fetchFeeBills(feeDorm.value.id_ycf_yz);
    } else {
      ElMessage.error(data.msg_ycf_yz || '删除失败');
    }
  } catch (error) {
    if (error !== 'cancel' && error !== 'close') ElMessage.error('删除失败');
  } finally {
    deletingBill.value = false;
  }
}
// 打开类型管理弹窗时刷新
watch(showTypeMgr, (val) => { if (val) fetchBillTypes() })
function exportShareExcel() {
  if (!currentBill.value) return
  window.open(`/api/fee_payments_ycf_yz/export_ycf_yz/${currentBill.value.id_ycf_yz}`)
}
function getBillPaidStatus(bill) {
  const arr = billPaymentDetailMap.value[bill.id_ycf_yz] || [];
  return arr.some(item => item.status_ycf_yz === 'paid') ? 'paid' : 'unpaid';
}
// 创建时间列格式化
function formatTime(val) {
  if (!val) return '-';
  return dayjs(val).format('YYYY-MM-DD HH:mm:ss');
}
</script>

<style scoped>
.dorm-mgr-card {
  width: 100%;
  max-width: 100vw;
  background: #f9f9fb;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.06);
  padding: 32px 28px 24px 28px;
  position: relative;
}
@media (max-width: 900px) {
  .dorm-mgr-card {
    padding: 12px 4px 12px 4px;
  }
}
h3 {
  text-align: center;
  margin-bottom: 28px;
  color: #222;
  font-weight: 700;
  letter-spacing: 2px;
}
.add-btn {
  background: #42b983;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 8px 22px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  margin-bottom: 18px;
  transition: background 0.2s;
}
.add-btn:hover { background: #369870; }
.dorm-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.dorm-table th, .dorm-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
}
.dorm-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.edit-btn, .del-btn {
  background: #409eff;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 4px 14px;
  font-size: 14px;
  margin-right: 8px;
  cursor: pointer;
  transition: background 0.2s;
}
.edit-btn:hover { background: #3076c9; }
.del-btn { background: #e74c3c; }
.del-btn:hover { background: #c0392b; }
.modal-bg {
  position: fixed;
  left: 0; top: 0; right: 0; bottom: 0;
  background: rgba(0,0,0,0.18);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1001 !important;
}
.modal-card {
  background: #fff;
  border-radius: 10px;
  padding: 32px 28px 18px 28px;
  min-width: 320px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.12);
}
.form-row {
  display: flex;
  align-items: center;
  margin-bottom: 18px;
}
label {
  width: 60px;
  color: #555;
  font-size: 15px;
}
input, select {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 16px;
  transition: border 0.2s;
}
input:focus, select:focus { border: 1.5px solid #42b983; outline: none; }
.btn-row {
  display: flex;
  justify-content: flex-end;
  gap: 18px;
  margin-top: 10px;
}
.msg {
  margin-top: 18px;
  color: #42b983;
  font-size: 15px;
  text-align: center;
}
.member-full-dialog {
  width: 90vw;
  max-width: 1200px;
  min-height: 60vh;
  max-height: 90vh;
  overflow-y: auto;
  position: relative;
  padding: 32px 24px 24px 24px;
}
.close-btn {
  position: absolute;
  right: 18px;
  top: 18px;
  font-size: 28px;
  background: none;
  border: none;
  color: #888;
  cursor: pointer;
}
.student-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.student-table th, .student-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
  text-align: left;
}
.student-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.edit-btn, .del-btn {
  background: #409eff;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 4px 14px;
  font-size: 14px;
  margin-right: 8px;
  cursor: pointer;
  transition: background 0.2s;
}
.edit-btn:hover { background: #3076c9; }
.del-btn { background: #e74c3c; }
.del-btn:hover { background: #c0392b; }
.bill-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.bill-table th, .bill-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
  text-align: left;
}
.bill-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
.share-table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
}
.share-table th, .share-table td {
  padding: 12px 10px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 15px;
  text-align: left;
}
.share-table th {
  background: #f3f7fa;
  color: #333;
  font-weight: 600;
}
</style> 