<template>
  <el-container class="admin-cleaning-container">
    <el-main>
      <el-card>
        <div class="filter-bar">
          <el-input v-model="filter_dorm_id_ycf_yz" placeholder="宿舍ID" style="width: 120px; margin-right: 10px;" />
          <el-date-picker v-model="filter_date_ycf_yz" type="date" placeholder="打扫日期" style="margin-right: 10px;" />
          <el-button type="primary" @click="fetchRecords_ycf_yz">筛选</el-button>
        </div>
        <el-table :data="records_ycf_yz" style="width: 100%; margin-top: 20px;">
          <el-table-column prop="id_ycf_yz" label="ID" width="60" />
          <el-table-column prop="dorm_id_ycf_yz" label="宿舍ID" width="80" />
          <el-table-column prop="student_id_ycf_yz" label="学生ID" width="100" />
          <el-table-column prop="cleaning_date_ycf_yz" label="打扫日期" width="120" />
          <el-table-column label="照片" width="80">
            <template #default="scope">
              <el-image v-if="scope.row.image_path_ycf_yz" :src="scope.row.image_path_ycf_yz" style="width:40px;height:40px" :preview-src-list="[scope.row.image_path_ycf_yz]" fit="cover" />
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column prop="score_ycf_yz" label="评分" width="80" />
          <el-table-column prop="comment_ycf_yz" label="备注" width="120" />
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button v-if="scope.row.score_ycf_yz == null" size="small" @click="openScoreDialog(scope.row)">评分</el-button>
              <el-button v-else size="small" @click="openScoreDialog(scope.row)">修改</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
      <el-dialog v-model="scoreDialogVisible_ycf_yz" title="评分/备注" width="400px">
        <el-form>
          <el-form-item label="评分">
            <el-input-number v-model="scoreForm_ycf_yz.score_ycf_yz" :min="0" :max="100" />
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="scoreForm_ycf_yz.comment_ycf_yz" type="textarea" />
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="scoreDialogVisible_ycf_yz = false">取消</el-button>
          <el-button type="primary" @click="submitScore_ycf_yz">提交</el-button>
        </template>
      </el-dialog>
    </el-main>
  </el-container>
</template>
<script setup>
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';

const records_ycf_yz = ref([]);
const filter_dorm_id_ycf_yz = ref('');
const filter_date_ycf_yz = ref('');
const scoreDialogVisible_ycf_yz = ref(false);
const scoreForm_ycf_yz = reactive({ id_ycf_yz: null, score_ycf_yz: null, comment_ycf_yz: '' });

async function fetchRecords_ycf_yz() {
  let url;
  if (filter_dorm_id_ycf_yz.value) {
    // 如果有宿舍ID，调用按宿舍查询的API
    url = '/api/cleaning_records_ycf_yz/dorm/' + filter_dorm_id_ycf_yz.value;
    if (filter_date_ycf_yz.value) {
      url += '?cleaning_date_ycf_yz=' + filter_date_ycf_yz.value;
    }
  } else {
    // 如果没有宿舍ID，调用获取所有记录的API
    url = '/api/cleaning_records_ycf_yz';
    if (filter_date_ycf_yz.value) {
      url += '?cleaning_date_ycf_yz=' + filter_date_ycf_yz.value;
    }
  }
  
  try {
    const res = await fetch(url);
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      records_ycf_yz.value = data.data_ycf_yz;
    } else {
      ElMessage.error(data.msg_ycf_yz || '获取失败');
    }
  } catch (e) {
    ElMessage.error('获取失败');
  }
}

function openScoreDialog(row) {
  scoreForm_ycf_yz.id_ycf_yz = row.id_ycf_yz;
  scoreForm_ycf_yz.score_ycf_yz = row.score_ycf_yz;
  scoreForm_ycf_yz.comment_ycf_yz = row.comment_ycf_yz;
  scoreDialogVisible_ycf_yz.value = true;
}

async function submitScore_ycf_yz() {
  if (!scoreForm_ycf_yz.score_ycf_yz) {
    ElMessage.error('请填写评分');
    return;
  }
  try {
    const res = await fetch(`/api/cleaning_records_ycf_yz/${scoreForm_ycf_yz.id_ycf_yz}/score`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        score_ycf_yz: scoreForm_ycf_yz.score_ycf_yz,
        comment_ycf_yz: scoreForm_ycf_yz.comment_ycf_yz
      })
    });
    const data = await res.json();
    if (data.code_ycf_yz === 200) {
      ElMessage.success('评分成功');
      scoreDialogVisible_ycf_yz.value = false;
      fetchRecords_ycf_yz();
    } else {
      ElMessage.error(data.msg_ycf_yz || '评分失败');
    }
  } catch (e) {
    ElMessage.error('评分失败');
  }
}

fetchRecords_ycf_yz();
</script>
<style scoped>
.admin-cleaning-container { padding: 20px; }
.filter-bar { margin-bottom: 10px; }
</style> 