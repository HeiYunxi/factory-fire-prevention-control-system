<template>
    <p>菜单管理</p>
    <el-card>
        <el-input @clear="searchMenu" clearable v-model="searchForm.cname" placeholder="请输入菜单名">
            <template #append>
                <el-button icon="Search" @click="searchMenu" />
            </template>
        </el-input>

        <el-table :data="tableData" border>
            <el-table-column prop="cname" label="菜单名称" />
            <el-table-column prop="ename" label="菜单英文名" />
            <el-table-column prop="menuId" label="id" />
            <el-table-column prop="pid" label="父ID" />
            <el-table-column prop="path" label="菜单地址" />
            <el-table-column prop="icon" label="图标">
                <template #default="scope">
                    <el-icon>
                        <component :is="scope.row.icon"> </component>
                    </el-icon>
                    {{ scope.row.icon }}
                </template>
            </el-table-column>
            <el-table-column label="操作" width="330">
                <template #default="scope">
                    <el-button size="small" type="primary" @click="handleOpen(scope.row.menuId)">菜单详情</el-button>
                    <el-button size="small" type="success" @click="editOpen(scope.row.menuId)">编辑菜单图标</el-button>
                </template>
            </el-table-column>
        </el-table>
        <!-- 分页 -->
        <el-pagination :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
            :page-sizes="[10, 20, 30, 40]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
            @size-change="handleSizeChange" @current-change="handleCurrentChange" />
    </el-card>

    <!-- 弹窗 -->
    <el-dialog title="菜单详情" v-model="dialogVisible">
        <el-descriptions border :column="4" label-width="130px">
            <el-descriptions-item label="菜单名称" :span="2">{{ formData.cname }}</el-descriptions-item>
            <el-descriptions-item label="英文名称" :span="2">{{ formData.ename }}</el-descriptions-item>
            <el-descriptions-item label="菜单ID" :span="2">{{ formData.menuId }}</el-descriptions-item>
            <el-descriptions-item label="菜单父ID" :span="2">{{ formData.pid }}</el-descriptions-item>
            <el-descriptions-item label="菜单路径" :span="4">{{ formData.path }}</el-descriptions-item>
            <el-descriptions-item label="菜单ICON" :span="4"><el-icon>
                    <component :is="formData.icon"> </component>
                </el-icon> &nbsp;{{ formData.icon }}</el-descriptions-item>
            <el-descriptions-item label="更新时间" :span="4">{{ formData.update_time }}</el-descriptions-item>

        </el-descriptions>

    </el-dialog>

    <!-- 弹窗 -->
    <el-dialog title="菜单详情" v-model="iconDialogVisible">
        <el-descriptions border :column="2" label-width="130px" style="margin: 30px 5px;">
            <el-descriptions-item label="菜单名称" :span="1">{{ formData.cname }}</el-descriptions-item>
            <el-descriptions-item label="英文名称" :span="1">{{ formData.ename }}</el-descriptions-item>
            <el-descriptions-item label="菜单ID" :span="1">{{ formData.menuId }}</el-descriptions-item>
            <el-descriptions-item label="菜单父ID" :span="1">{{ formData.pid }}</el-descriptions-item>
        </el-descriptions>
        <el-form :model="formData" ref="formRef" :rules="rules">
            <el-form-item prop="menuId" label="id:" v-show="false">
                <el-input v-model="formData.menuId" readonly></el-input>
            </el-form-item>
            <el-select v-model="formData.icon" filterable placeholder="请选择菜单ICON" size="large">
                <template #prefix>
                    请选择图标&nbsp;&nbsp;
                </template>
                <el-option v-for="item in iconList" :key="item.index" :label="item.icon" :value="item.icon">
                    <span style="float: left;">
                        <el-icon>
                            <component :is="item.icon"> </component>
                        </el-icon>
                    </span>
                    <span style="padding-left: 6px;">{{ item.icon }}</span>
                </el-option>
            </el-select>
            <el-button type="primary" @click="onSubmitEditForm()">保存</el-button>
            <el-button type="primary" @click="resetEditForm(formData.menuId)">重置</el-button>
        </el-form>
    </el-dialog>

</template>


<script setup>
import userApi from "../../api/api";
import { onMounted, reactive, ref } from "vue";
import { useRouter } from 'vue-router'
import { ElDialog, ElMessage } from 'element-plus'

const router = useRouter();
const dialogVisible = ref(false);
const iconDialogVisible = ref(false);

onMounted(() => {
    getMenuList();
})
const formRef = ref();

const show = false;
let tableData = ref([]);
let total = ref(0);
const searchForm = reactive({
    pageNum: 1,
    pageSize: 10,
    cname: ''
})

const getMenuList = async () => {
    const res = await userApi.getMenuList(searchForm);
    console.log(res);
    tableData.value = res.data.data;
    console.log(res.data.data);
    total.value = res.data.total;
}
const searchMenu = () => {
    searchForm.pageNum = 1;
    getMenuList();
}
const handleSizeChange = (pageSize) => {
    searchForm.pageSize = pageSize;
    getMenuList();
}
const handleCurrentChange = (pageNum) => {
    searchForm.pageNum = pageNum;
    getMenuList();
}

const formData = reactive({
    menuId: '', cname: '', ename: '', pid: '', path: '', icon: '', update_time: ''
})
const handleOpen = async (menuId) => {
    dialogVisible.value = true;
    //获取当前area数据
    getMenuById(menuId);
};
const editOpen = async (menuId) => {
    iconDialogVisible.value = true;
    //获取当前area数据
    getMenuById(menuId);
};
const closeEditDialog = async () => {
    iconDialogVisible.value = false;
};
const getMenuById = async (data) => {
    const detailRes = await userApi.getMenuDetail({ menuId: data });
    console.log(detailRes);
    formData.menuId = detailRes.data.data[0].menuId;
    formData.cname = detailRes.data.data[0].cname;
    formData.ename = detailRes.data.data[0].ename;
    formData.pid = detailRes.data.data[0].pid;
    formData.path = detailRes.data.data[0].path;
    formData.icon = detailRes.data.data[0].icon;
    formData.update_time = detailRes.data.data[0].update_time;
}
const resetEditForm = async (data) => {
    getMenuById(data);
}
const onSubmitEditForm = async () => {
    if (!formRef) return;
    formRef.value.validate(async (valid) => {
    if (valid) {
      const res = await userApi.updateMenu(formData);
      console.log(res.data.data);
      if (res.data != null) {
        if (res.data) {
          ElMessage.success("修改成功");
          closeEditDialog();
          location.reload();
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
const iconList = [
    {
        index: 1,
        icon: 'House',
    },
    {
        index: 2,
        icon: 'Setting',
    },
    {
        index: 3,
        icon: 'Position',
    },
    {
        index: 4,
        icon: 'HomeFilled',
    },
    {
        index: 5,
        icon: 'Files',
    },
    {
        index: 6,
        icon: 'Monitor',
    },
    {
        index: 7,
        icon: 'VideoCamera',
    },
    {
        index: 8,
        icon: 'Operation',
    },
    {
        index: 9,
        icon: 'Star',
    },
    {
        index: 10,
        icon: 'UploadFilled',
    },{
        index:11,
        icon: 'DocumentChecked',
    }
]
</script>


<style scoped>
.el-input {
    width: 440px;
}

.el-table {
    width: 100%;
    margin-top: 20px;
}

.el-pagination {
    margin-top: 20px
}
.el-select{
    margin-bottom: 30px;
}
</style>