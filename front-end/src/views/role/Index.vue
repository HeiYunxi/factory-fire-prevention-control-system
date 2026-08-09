<template>

  <p>角色管理</p>
  <el-card>
    <el-input style="width:440px" class="input-with-select" @clear="searchRole" clearable v-model="searchForm.roleName"
      placeholder="请输入角色">
      <template #append>
        <el-button icon="Search" @click="searchRole" />
      </template>
    </el-input>

    <el-table :data="tableData" border>
      <el-table-column prop="roleId" label="id" v-if="show" />
      <el-table-column prop="roleName" label="角色名称" />
      <el-table-column prop="description" label="角色描述" />
      <el-table-column label="操作">
        <template #default="scope">
          <!-- <el-button type="danger"  size="small"  @click="deleteRole(scope.row.roleId)">删除</el-button> -->
          <el-button type="primary" size="small" @click="handleOpen(scope.row.roleId)">角色详情
          </el-button>
          <el-button type="success" size="small"
            @click="editHandleOpen(scope.row.roleId)">
            编辑角色信息
          </el-button>
          <el-button size="small" @click="showDialog(scope.row.roleId)">编辑角色菜单
          </el-button>

        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <el-pagination style="margin-top:20px" :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
      :page-sizes="[10, 20, 30, 40]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
      @size-change="handleSizeChange" @current-change="handleCurrentChange" />
  </el-card>

  <!-- 弹窗 -->
  <el-dialog v-model="roleDialogVisible">
    <el-descriptions title="角色信息" border :column="4" label-width="130px">
      <el-descriptions-item label="角色ID" :span="4">{{ roleData.roleId }}</el-descriptions-item>
      <el-descriptions-item label="角色名" :span="4">{{ roleData.roleName }}</el-descriptions-item>
      <el-descriptions-item label="角色描述" :span="4">{{ roleData.description }}</el-descriptions-item>
    </el-descriptions>
    <el-divider />
    <h1>当前角色用户列表</h1>
    <el-table :data="userRoleData" border height="250">
      <el-table-column prop="account" label="用户账号" />
      <el-table-column prop="userName" label="用户姓名" />
      <el-table-column prop="roleName" label="用户角色" />
    </el-table>
  </el-dialog>


  <el-dialog title="选择菜单，可多选" v-model="dialogVisible" width="700px" :before-close="handleClose">
    <div style="text-align:center;">
      <el-tree :data="treeData" :check-strictly="true" show-checkbox :default-expand-all="true" ref="treeRef"
        node-key="id" :default-expanded-keys="defaultExpandedKeys" :default-checked-keys="defaultCheckedKeys"
        :props="defaultProps">
      </el-tree>
    </div>
    <div slot="footer" class="dialog-footer" style="text-align:center;padding-top: 20px;">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="handleConfirm">确 定</el-button>
    </div>
  </el-dialog>

  <!-- 弹窗 -->
  <el-dialog title="编辑角色信息" v-model="editDialogVisible">
    <el-form :model="roleData" ref="formRef" :rules="rules">
      <el-form-item prop="roleId" label="&nbsp角色ID&nbsp&nbsp:">
        <el-input v-model="roleData.roleId" readonly></el-input>
      </el-form-item>
      <el-form-item prop="roleName" label="角色名称:">
        <el-input v-model="roleData.roleName"></el-input>
      </el-form-item>
      <el-form-item prop="description" label="角色描述:">
        <el-input v-model="roleData.description"></el-input>
      </el-form-item>
      <el-button type="primary" @click="onSubmitEditForm()">保存</el-button>
      <el-button type="primary" @click="resetEditForm(roleData.roleId)">重置</el-button>
    </el-form>
  </el-dialog>
</template>


<script setup>
import userApi from "../../api/api";
import { onMounted, reactive, ref, nextTick } from "vue";
import { ElMessage, ElMessageBox, ElTable } from 'element-plus';

// Dom 挂载之后
onMounted(async () => {
  getRoleList();
});

let tableData = ref([]);
let total = ref(0);
const show = false;
// 搜索条件
const searchForm = reactive({
  pageNum: 1,
  pageSize: 10,
  roleName: ''
})
const getRoleList = async () => {
  const res = await userApi.getRoleList(searchForm);
  tableData.value = res.data.data;
  total.value = res.data.total;
}
const searchRole = () => {
  searchForm.pageNum = 1;
  getRoleList();
}
const handleSizeChange = (pageSize) => {
  searchForm.pageSize = pageSize;
  getRoleList();
}
const handleCurrentChange = (pageNum) => {
  searchForm.pageNum = pageNum;
  getRoleList();
}

/********************************************/
let userRoleData = ref([]);
const roleDialogVisible = ref(false); //是否打开弹框
let roleData = reactive({
  roleId: '',
  roleName: '',
  description: '',
})
const handleOpen = async (roleId) => {
  roleDialogVisible.value = true;
  //获取当前role数据
  getRoleById(roleId);
};

const getRoleById = async (data) => {
  const roleRes = await userApi.getRoleDetail({ roleId: data });
  const userList = await userApi.getUserByRole({ roleId: data });

  console.log(roleRes);
  roleData.roleId = data;
  roleData.roleName = roleRes.data.data[0].roleName;
  roleData.description = roleRes.data.data[0].description;

  userRoleData.value = userList.data.data;

}
const editDialogVisible = ref(false); //是否打开弹框
const formRef = ref();
const editHandleOpen= async (roleId) => {
  editDialogVisible.value = true;
  //获取当前role数据
  getRoleById(roleId);
};
const resetEditForm = async (data) => {
  getRoleById(data);
}
const onSubmitEditForm = async () => {
    if (!formRef) return;
    formRef.value.validate(async (valid) => {
    if (valid) {
      const res = await userApi.updateRole(roleData);
      console.log(res.data.data);
      if (res.data != null) {
        if (res.data) {
          ElMessage.success("修改成功");
          closeEditDialog();
          getRoleList();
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
const closeEditDialog = async () => {
  editDialogVisible.value = false;
};
/******************树开始********************/
const dialogVisible = ref(false); //是否打开弹框

const treeData = ref([])
const defaultProps = reactive({
  children: 'children',
  label: 'label'
})

const defaultCheckedKeys = ref([]);//默认选中的数组
const defaultExpandedKeys = ref([]);//默认展开的数组数组


const treeRef = ref(null);//选中的项的id的数组
let oldroleId = ref();

//
const showDialog = async (roleId) => {
  clearCache();
  //获取所有菜单列表
  const res = await userApi.getMenuAll();
  oldroleId = roleId;
  if (res.data != null) {
    treeData.value = res.data.data;
    console.log(treeData.value);
  }
  //所有选中的角色对应菜单
  const resrole = await userApi.getRoleMenu({ roleId: roleId });
  if (resrole.data != null) {
    defaultCheckedKeys.value = resrole.data.data;
  }
  dialogVisible.value = true;
};

const handleConfirm = async () => {
  if (treeRef.value) {
    const checkedKeys = treeRef.value.getCheckedKeys(); // 调用 Element Plus Tree 组件的 getCheckedKeys 方法

    console.log('选中的键:', checkedKeys);

    const res = await userApi.saveRoleMenu({ roleId: oldroleId, menuList: checkedKeys });
    if (res.data) {
      ElMessage.success("设置角色菜单成功")
    } else {
      ElMessage.error("角色菜单失败")
    }
    dialogVisible.value = false;
  }
  if (treeRef.value) {
    const checkedNodes = treeRef.value.getCheckedNodes(); // 调用 Element Plus Tree 组件的 getCheckedNodes 方法
    console.log('选中的node:', checkedNodes);
  }
};
//清除缓存
const clearCache = () => {
  //treeData.value = []
  defaultCheckedKeys.value = []
  defaultExpandedKeys.value = []
};
</script>


<style scoped>
.input-with-select {}

.el-table {
  width: 100%;
  margin-top: 20px
}
</style>