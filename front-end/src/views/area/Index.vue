<template>

  <el-card style="height: 98%;">
    <template #header>
      厂区管理
    </template>

    <div class="search">
      <span></span>
      <el-input @clear="searchArea" clearable v-model="searchForm.areaName" placeholder="请输入厂区名">
        <template #prepend>
          厂区
        </template>
      </el-input>

      <el-select v-model="searchForm.managerId" filterable placeholder="请选择负责职工">
        <template #prefix>
          负责人
        </template>
        <el-option label="全部负责人" :value=-1 />
        <el-option v-for="item in managerList" :key="item.userId" :label="item.userName" :value="item.userId" />
      </el-select>
      <el-button icon="Search" class="onSubmit" @click="searchArea" />
      <el-button @click="showDialog">新建</el-button>
    </div>

    <el-divider />

    <div class="container" style="padding: 15px 20px">

      <el-row :gutter="20">
        <el-col :span="6" v-for="item in tableData" :key="item.areaId" style="margin-bottom: 20px">
          <el-card class="areaCard" shadow="hover">
            <template #header>
              <div class="card_header">
                <div class="card-header" style="font-weight: 550; ">{{ item.areaName }} </div>
                <div>
                  <el-button link @click="handleOpen(item.areaId)">
                    <el-icon size="14px">
                      <Edit />
                    </el-icon>
                  </el-button>
                  <el-button link @click="deleteArea({ areaId: item.areaId })">
                    <el-icon size="14px">
                      <Delete />
                    </el-icon>
                  </el-button>
                </div>
              </div>
            </template>
            <div @click="goArea(item.areaId)">
              <span>
                工厂地址：{{ item.areaPosition }}
              </span>
              <div class="userName">
                负责人：{{ item.userName }}
              </div>
              <div class="description">
                简介：{{ item.description }}
              </div>
            </div>
          </el-card>

        </el-col>
      </el-row>
    </div>
    <template #footer>
      <!-- 分页 -->
      <el-pagination :current-page="searchForm.pageNum" :page-size="searchForm.pageSize" :page-sizes="[8, 12, 16]"
        layout="->,total, sizes, prev, pager, next, jumper" :total="total" @size-change="handleSizeChange"
        @current-change="handleCurrentChange" />
    </template>
  </el-card>

  <!-- 弹窗 -->
  <el-dialog title="添加厂区" v-model="dialogVisible" @close="resetForm()" width="40%">
    <el-form :model="addForm" ref="formRef" :rules="rules">
      <el-form-item prop="areaName" label="厂区名称:">
        <el-input v-model="addForm.areaName" placeholder="请输入厂区名称"></el-input>
      </el-form-item>
      <el-form-item prop="description" label="厂区描述:">
        <el-input v-model="addForm.description" placeholder="请填写厂区描述"></el-input>
      </el-form-item>
      <el-form-item prop="areaPosition" label="厂区地址:">
        <el-input v-model="addForm.areaPosition" placeholder="请输入厂区地址"></el-input>
      </el-form-item>
      <el-form-item prop="managerId" label="负责职工:">
        <el-select v-model="addForm.managerId" filterable placeholder="请选择负责职工">
          <el-option v-for="item in managerList" :key="item.userId" :label="item.userName" :value="item.userId" />
        </el-select>
      </el-form-item>
      <el-button type="primary" @click="onSubmit()">保存</el-button>
      <el-button type="primary" @click="resetForm()">重置</el-button>
    </el-form>
  </el-dialog>

  <!-- 弹窗 -->
  <el-dialog title="编辑厂区信息" v-model="editDialogVisible" width="40%">
    <el-form :model="editForm" ref="editeFormRef" :rules="rules">
      <el-form-item prop="areaId" label="&nbsp&nbsp厂区&nbsp&nbsp ID:">
        <el-input v-model="editForm.areaId" :readonly></el-input>
      </el-form-item>
      <el-form-item prop="areaName" label="厂区名称:">
        <el-input v-model="editForm.areaName" placeholder="请输入厂区名称"></el-input>
      </el-form-item>
      <el-form-item prop="description" label="厂区描述:">
        <el-input v-model="editForm.description" placeholder="请填写厂区描述"></el-input>
      </el-form-item>
      <el-form-item prop="areaPosition" label="厂区地址:">
        <el-input v-model="editForm.areaPosition" placeholder="请输入厂区地址"></el-input>
      </el-form-item>
      <el-form-item prop="managerId" label="负责职工:">
        <el-select v-model="editForm.managerId" filterable placeholder="请选择负责职工">
          <el-option v-for="item in managerList" :key="item.userId" :label="item.userName" :value="item.userId" />
        </el-select>
      </el-form-item>
      <el-button type="primary" @click="onSubmitEditForm()">保存</el-button>
      <el-button type="primary" @click="resetEditForm()">重置</el-button>
    </el-form>
  </el-dialog>



</template>
<script setup>
import userApi from "../../api/api"
import { ref, reactive, onMounted, readonly } from 'vue';
import { ElDialog, ElMessage, ElMessageBox } from 'element-plus'


const tableData = ref([]);
// 搜索条件
let total = ref(0);


onMounted(() => {
  getAreaList();
  getAreaManager();
});
const searchForm = reactive({
  pageNum: 1,
  pageSize: 8,
  managerId: -1,
  areaName: ''
})
const getAreaList = async () => {
  const res = await userApi.getAreaList(searchForm);
  tableData.value = res.data.data;
  total.value = res.data.total;
};
const searchArea = async () => {
  console.log(searchForm);
  searchForm.pageNum = 1;
  getAreaList();
};
const handleSizeChange = (pageSize) => {
  searchForm.pageSize = pageSize;
  getAreaList();
}
const handleCurrentChange = (pageNum) => {
  searchForm.pageNum = pageNum;
  getAreaList();
}
const goArea = (areaId) => {
  router.push({ path: "/area/detail", query: { areaId: areaId } });
};

const deleteArea = async (data) => {
  ElMessageBox.confirm(
    '请确认当前厂区未分配设备。确定要删除该厂区信息吗?',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    const deleteRes = await userApi.deleteArea(data);
    if (deleteRes != null) {
      if (deleteRes.data.data == -1) {
        // ElMessage.error(deleteRes.data.msg);
        ElMessageBox.alert(deleteRes.data.msg, '厂区删除失败', {
          confirmButtonText: '确定',
          type: 'error',
        });
      } else if (deleteRes.data.data == 1) {
        ElMessage.success("厂区信息删除成功");
      }
    }
    getAreaList();
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消',
    })
  })
}
// ---------------------------------------------------------------------------

const rules = reactive({
  areaName: [{ required: true, message: "请填写厂区名", trigger: "blur" }],
  description: [{ required: true, message: "请填写厂区描述", trigger: "blur" }],
  areaPosition: [{ required: true, message: "请填写厂区地址", trigger: "blur" }],
  managerId: [{ required: true, message: "请选择负责人", trigger: "blur" }],
});
const managerList = ref([]);
const getAreaManager = async () => {
  const res = await userApi.getAreaManager();
  managerList.value = res.data.data;
};

// ---------------------------------------------------------------------------
const dialogVisible = ref(false)
const formRef = ref();
const addForm = reactive({
  areaName: '', description: '', areaPosition: '', managerId: ''
})
const showDialog = () => {
  dialogVisible.value = true
}
const closeDialog = () => {
  dialogVisible.value = false
}
const onSubmit = () => {
  if (!formRef) return;
  formRef.value.validate(async (valid) => {
    if (valid) {
      const res = await userApi.saveArea(addForm);
      console.log(addForm);

      if (res.data != null) {
        if (res.data) {
          ElMessage.success("创建厂区成功");
          closeDialog();
          getAreaList();
        } else {
          ElMessage.error("创建厂区失败");
        }
      } else {
        ElMessage.error("服务器内部错误");
      }
    } else {
      return false;
    }
  });
};
const resetForm = () => {
  console.log("reset")
  if (!formRef) return;
  formRef.value.resetFields();
};
// ---------------------------------------------------------------------------
const editDialogVisible = ref(false);
const editeFormRef = ref();

const editForm = reactive({
  areaId: '', areaName: '', description: '', areaPosition: '', managerId: ''
})
const handleOpen = async (areaId) => {
  editDialogVisible.value = true;
  //获取当前area数据
  getAreaById(areaId);
};
const closeEditDialog = () => {
  if (!editeFormRef) return;
  editeFormRef.value.resetFields();
  editDialogVisible.value = false;
}
const getAreaById = async (data) => {
  const areaDetailRes = await userApi.getAreaAndManagerByAreaId({ areaId: data });
  console.log(areaDetailRes);
  editForm.areaId = areaDetailRes.data.data[0].areaId;
  editForm.areaName = areaDetailRes.data.data[0].areaName;
  editForm.description = areaDetailRes.data.data[0].description;
  editForm.areaPosition = areaDetailRes.data.data[0].areaPosition;
  editForm.managerId = areaDetailRes.data.data[0].managerId;
}
const onSubmitEditForm = () => {
  if (!editeFormRef) return;
  editeFormRef.value.validate(async (valid) => {
    if (valid) {
      const res = await userApi.updateArea(editForm);
      console.log(res.data.data);
      if (res.data != null) {
        if (res.data) {
          ElMessage.info("修改成功");
          closeEditDialog();
          getAreaList();
        } else {
          ElMessage.error("修改失败");
        }
      } else {
        ElMessage.error("服务器内部错误");
      }
    } else {
      return false;
    }
  });
};
const resetEditForm = () => {
  const data = editForm.areaId;
  getAreaById(data);
};


</script>
<style scoped>
.areaCard {
  width: 100%;
  height: 240px;
  background-color: #ffffff;
  border-color: #cdcdcd;
}

.card_header {
  display: flex;
  justify-content: space-between;
}

.search {

  .el-input {
    width: 30%;
  }

  .el-select {
    width: 30%;
    padding-left: 30px;
  }

  .onSubmit {
    size: large;
    margin-left: 30px;
  }
}

.userName {
  margin-top: 15px;
  color: #353523;
  text-align: left;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  --line-clamp: 4;
}

.description {
  height: 60px;
  margin-top: 15px;
  color: #575757;
  font-size: small;
  font-weight: lighter;
  text-align: left;
  overflow: hidden;
  text-overflow: -o-ellipsis-lastline;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  -webkit-box-orient: vertical;
}
</style>