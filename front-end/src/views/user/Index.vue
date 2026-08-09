<template>
  <div>
    <p>用户管理</p>
    <el-card>
      <el-input style="width:440px" @clear="searchUser" clearable v-model="searchForm.userName" placeholder="请输入用户姓名"
        class="input-with-select">
        <template #append>
          <el-button icon="Search" @click="searchUser" />
        </template>
      </el-input>
      &nbsp;&nbsp;&nbsp;
      <el-button type="primary" @click="openDialog">新增用户</el-button>
      <el-table :data="tableData" border style="width: 100%;margin-top:20px">
        <el-table-column prop="userId" label="id" v-if="show" />
        <el-table-column prop="userName" label="用户名" />
        <el-table-column prop="account" label="账号" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="email" label="电子邮箱" />
        <el-table-column prop="roleName" label="角色" />

        <el-table-column label="操作" width="300px">
          <template #default="scope">
            <el-button type="danger" size="small" @click="deleteUser(scope.row.userId)">删除</el-button>
            <el-button size="small" @click="detailOpen(scope.row.userId)">详情</el-button>
            <el-button size="small" @click="editOpen(scope.row.userId)">编辑</el-button>
            <el-button size="small" @click="handleOpen(scope.row.userId)">角色设置</el-button>
          </template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <el-pagination style="margin-top:20px" :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
        :page-sizes="[10, 20, 30, 40]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
        @size-change="handleSizeChange" @current-change="handleCurrentChange" />
    </el-card>
  </div>

  <el-dialog title="角色设置" v-model="dialogVisible" width="700px" :before-close="handleClose">
    <div style="text-align:center;">
      <el-radio-group v-model="role">
        <el-radio v-for="item in roleList" :value="item.roleId" :key="item.roleId" size="large" border>{{ item.roleName
        }}</el-radio>
      </el-radio-group>
    </div>
    <div slot="footer" class="dialog-footer" style="text-align:center;padding-top: 20px;">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="handleConfirm">确 定</el-button>
    </div>
  </el-dialog>

  <!-- 详情 -->
  <el-dialog v-model="detailDialogVisible" width="650px">
    <el-descriptions title="用户信息" border :column="4" label-width="70px" style="margin-bottom: 30px;">
      <el-descriptions-item :rowspan="4" :width="140" label="头像" align="center">
        <el-image style="width: 100px; height: 100px" :src=avatarUrl />
      </el-descriptions-item>
      <el-descriptions-item label="用户ID" :span="2">{{ userData.userId }}</el-descriptions-item>
      <el-descriptions-item label="账号" :span="2">{{ userData.account }}</el-descriptions-item>
      <el-descriptions-item label="姓名" :span="2">{{ userData.userName }}</el-descriptions-item>
      <el-descriptions-item label="角色" :span="2">{{ userData.roleName }}</el-descriptions-item>

      <el-descriptions-item label="电话" :span="4">{{ userData.phone }}</el-descriptions-item>
      <el-descriptions-item label="邮箱" :span="4">{{ userData.email }}</el-descriptions-item>
    </el-descriptions>
  </el-dialog>

  <!-- 编辑 -->
  <el-dialog title="编辑用户信息" v-model="editDialogVisible" width="650px">
    <el-descriptions border :column="6" label-width="70px">
      <el-descriptions-item label="用户ID" :span="2">{{ userDetail.userId }}</el-descriptions-item>
      <el-descriptions-item label="账号" :span="2">{{ userDetail.account }}</el-descriptions-item>
      <!-- <el-descriptions-item label="角色" :span="2">{{ userDetail.roleName }}</el-descriptions-item> -->
    </el-descriptions>
    <div class="avatarBlock">
      <div class="info">用户头像</div>
      <el-upload class="avatar-uploader" action="" :on-exceed="handleExceed" :on-change="changeFile"
        :show-file-list="false" :auto-upload="false">
        <img v-if="avatar" :src="avatar" class="avatar" />
        <el-icon v-else class="avatar-uploader-icon">
          <Plus />
        </el-icon>
      </el-upload>
    </div>
    <el-form :model="userDetail" :rules="rules" ref="ruleFormRef">
      <el-form-item prop="userName" label="姓&nbsp;&nbsp;&nbsp;&nbsp;名:">
        <el-input v-model="userDetail.userName" style="width:300px" placeholder="请输入姓名"
          class="input-with-select"></el-input>
      </el-form-item>

      <el-form-item prop="phone" label="手机号:">
        <el-input v-model="userDetail.phone" style="width:300px" placeholder="请输入手机号"
          class="input-with-select"></el-input>
      </el-form-item>

      <el-form-item prop="email" label="邮&nbsp;&nbsp;&nbsp;&nbsp;箱:">
        <el-input v-model="userDetail.email" style="width:300px" placeholder="请输入邮箱"
          class="input-with-select"></el-input>
      </el-form-item>
      <el-button type="primary" @click="onSubmit()">保存</el-button>
      <el-button @click="resetEditForm(userDetail.userId)">重置</el-button>

    </el-form>

  </el-dialog>

  <!-- 弹窗 -->
  <userAddDialog ref="dialogRef" />

</template>

<script setup>
import userApi from "../../api/api";
import { onMounted, reactive, ref } from "vue";
import { ElMessage, ElMessageBox } from 'element-plus';
import { useRouter } from 'vue-router';
import userAddDialog from '../../components/userAddDialog.vue';

const show = false;
// Dom 挂载之后
onMounted(() => {
  getUserList();
})
let olduserId = ref();

const data = ref([]);
const transferValue = ref([]);//选中的权限集合
let role = ref();//选中的角色
const roleList = ref([]);//对话框中角色列表
const dialogVisible = ref(false);

// 用户数据
let tableData = ref([]);
let total = ref(0);
// 搜索条件
const searchForm = reactive({
  pageNum: 1,
  pageSize: 10,
  userName: ''
})
// 获取用户列表
const getUserList = async () => {
  const res = await userApi.getUserList(searchForm);
  tableData.value = res.data.data;
  total.value = res.data.total;
}
const handleSizeChange = (pageSize) => {
  searchForm.pageSize = pageSize;
  getUserList();
}
const handleCurrentChange = (pageNum) => {
  searchForm.pageNum = pageNum;
  getUserList();
}
const searchUser = () => {
  searchForm.pageNum = 1;
  getUserList();
}
// 删除用户ID
const deleteUser = (userId) => {
  ElMessageBox.confirm(
    '确定要删除该用户信息吗?',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    const res = await userApi.delUser({ userId: userId });
    if (res.data) {
      if (res.data.data != -1) {
        ElMessage.success("删除成功")
        getUserList();
      }else {
      ElMessageBox.alert(res.data.error, '用户删除失败', {
        confirmButtonText: '确定',
        type: 'error',
      });
    }
    } else {
      ElMessage.error("服务器错误")
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消删除',
    })
  })
}

const handleOpen = async (userId) => {
  //清除缓存
  clearCache();
  olduserId.value = userId;
  dialogVisible.value = true;
  // 获取所有角色数据列表
  const res = await userApi.getRoleMap({ userId: userId });
  roleList.value = res.data.data;

  // 获取当前用户所选中角色数据列表
  const userres = await userApi.getUserRole({ userId: userId });
  role.value = userres.data.data[0].roleId;
};
//点击弹窗右上角叉叉触发触发
const handleClose = (done) => {
  done();
};

//点击弹窗中确定触发
const handleConfirm = async () => {
  //保存用户角色数据
  const res = await userApi.saveUserRole({ userId: olduserId.value, roleId: role.value });
  if (res.data) {
    if (res.data.data != -1) {
      ElMessage.success("用户角色设置成功");
      //关闭窗口
      dialogVisible.value = false;
      getUserList();
    } else {
      // ElMessage.error("用户角色设置失败");
      ElMessageBox.alert(res.data.error, '用户角色设置失败', {
        confirmButtonText: '确定',
        type: 'error',
      });
      //关闭窗口
      dialogVisible.value = false;
    }
  }
};
//清除缓存
const clearCache = () => {
  transferValue.value = []
  data.value = []
};

const dialogRef = ref(null);
function openDialog() {
  dialogRef.value.showUserAddDialog();
};

/******************详情**************************/
let userData = ref([]);
const avatarUrl = ref([]);
const detailDialogVisible = ref(false); //是否打开弹框
const detailOpen = async (userId) => {
  detailDialogVisible.value = true;
  getUser(userId);
};
const getUser = async (data) => {
  const res = await userApi.getUserDetail({ userId: data });
  userData.value = res.data.data;
  avatarUrl.value = userData.value.avatar_url;
}
/*******************编辑*************************/
const userDetail = reactive({
  userId: '', userName: '', account: '', email: '', avatar_url: '', phone: '', roleName: ''
})
let avatar = ref();

const editDialogVisible = ref(false); //是否打开弹框
const getUserById = async (data) => {
  const res = await userApi.getUserDetail({ userId: data })
  console.log(res.data.data);
  userDetail.userId = data;
  userDetail.userName = res.data.data.userName;
  userDetail.account = res.data.data.account;
  userDetail.phone = res.data.data.phone;
  userDetail.email = res.data.data.email;
  avatar.value = res.data.data.avatar_url;
  userDetail.userId = res.data.data.userId;

  userDetail.roleName = res.data.data.roleName;
}
const editOpen = async (data) => {
  editDialogVisible.value = true;
  getUserById(data);
};
const closeEditDialog = async () => {
  editDialogVisible.value = false;
};
const resetEditForm = async (data) => {
  imgFormData.delete('file')
  getUserById(data);
}
const ruleFormRef = ref();
const rules = reactive({
  userName: [{ required: true, message: "账号不能为空", trigger: "blur" }],
  phone: [
    { required: true, message: "请输入手机号码", trigger: "blur" },
    {
      validator: function (rule, value, callback) {
        if (/^1[34578]\d{9}$/.test(value) == false) {
          callback(new Error("手机号格式错误"));
        } else {
          callback();
        }
      },
      trigger: "change"
    }
  ],
  email: [
    { required: true, message: "请输入邮箱", trigger: "blur" },
    {
      validator: function (rule, value, callback) {
        if (
          /^\w{1,64}@[a-z0-9\-]{1,256}(\.[a-z]{2,6}){1,2}$/i.test(value) == false
        ) {
          callback(new Error("邮箱格式错误"));
        } else {
          callback();
        }
      },
      trigger: "change"
    }
  ]
});
const changeFile = (file) => {
  imgFormData.set('file', file.raw);
  let reader = new FileReader();   //读文件的对象 FileReader
  // readAsDataURL file 将文件读取为 DataURL
  reader.readAsDataURL(file.raw)
  reader.onload = (e) => {
    // 读取文件内容
    avatar.value = e.target.result;
  }
}

const handleExceed = (files) => {
  upload.value.clearFiles()
  nextTick(() => {
    upload.value.handleStart(files[0])
  })
}
const imgFormData = new FormData()

const onSubmit = () => {
  if (!ruleFormRef) return;
  ruleFormRef.value.validate(async (valid) => {
    if (valid) {

      if (imgFormData.has('file')) {
        const avatarUploadRes = await userApi.avatarUpload(imgFormData);
        userDetail.avatar_url = avatarUploadRes.data.http
      }
      const res = await userApi.updateUser(userDetail);

      if (res.data != null) {
        if (res.data) {
          ElMessage.info("修改成功");
          closeEditDialog();
          getUserList();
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
</script>

<style lang="scss" scoped>
.avatarBlock {
  display: flex;
  margin: 20px 0;
}

.info {
  width: 70px;
  height: 178px;
  line-height: 178px;

}

.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar {
  width: 178px;
  height: 178px;
}

.avatar-uploader .img {
  display: block;
  object-fit: cover;
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>