<script>
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import axios from 'axios';

export default {
  name: 'AdminFeeType',
  setup() {
    const loading = ref(false);
    const typeList = ref([]);
    const showAddType = ref(false);
    const newType = ref({
      name_ycf_yz: '',
      description_ycf_yz: ''
    });

    const fetchTypeList = async () => {
      loading.value = true;
      try {
        const res = await axios.get('/api/fee_bill_types_ycf_yz');
        typeList.value = res.data.data;
      } catch (error) {
        ElMessage.error('获取账单类型列表失败');
      } finally {
        loading.value = false;
      }
    };

    const addType = async () => {
      if (!newType.value.name_ycf_yz) {
        ElMessage.warning('请填写类型名称');
        return;
      }
      try {
        await axios.post('/api/fee_bill_types_ycf_yz', newType.value);
        ElMessage.success('添加成功');
        showAddType.value = false;
        newType.value = { name_ycf_yz: '', description_ycf_yz: '' };
        await fetchTypeList();
      } catch (error) {
        ElMessage.error('添加失败');
      }
    };

    const deleteType = async (id) => {
      try {
        await axios.delete(`/api/fee_bill_types_ycf_yz/${id}`);
        ElMessage.success('删除成功');
        await fetchTypeList();
      } catch (error) {
        ElMessage.error('删除失败');
      }
    };

    onMounted(fetchTypeList);

    return {
      loading,
      typeList,
      showAddType,
      newType,
      addType,
      deleteType
    };
  }
};
</script>

<template>
  <div class="type-card">
    <h2>账单类型管理</h2>
    <div class="type-section">
      <div style="text-align:right;margin-bottom:8px;">
        <button @click="fetchTypeList" :disabled="loading">刷新</button>
        <button @click="showAddType=true" style="margin-left:12px;">添加类型</button>
      </div>
      <h3>类型列表</h3>
      <table class="type-table">
        <thead>
          <tr>
            <th>类型名称</th>
            <th>描述</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="type in typeList" :key="type.id_ycf_yz">
            <td>{{ type.name_ycf_yz }}</td>
            <td>{{ type.description_ycf_yz }}</td>
            <td>
              <button @click="deleteType(type.id_ycf_yz)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加类型弹窗 -->
    <div v-if="showAddType" class="modal-bg" style="z-index:2200;">
      <div class="modal-card" style="width:400px;">
        <h3 style="text-align:center;margin-bottom:18px;">添加账单类型</h3>
        <button class="close-btn" @click="showAddType=false">×</button>
        <div class="form-item">
          <label>类型名称</label>
          <input type="text" v-model="newType.name_ycf_yz" placeholder="请输入类型名称">
        </div>
        <div class="form-item">
          <label>描述</label>
          <input type="text" v-model="newType.description_ycf_yz" placeholder="请输入描述">
        </div>
        <div class="form-actions">
          <button @click="addType">确认添加</button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.type-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.type-section {
  margin-bottom: 20px;
}

.type-table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 10px;
}

.type-table th, .type-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: center;
}

.type-table th {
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