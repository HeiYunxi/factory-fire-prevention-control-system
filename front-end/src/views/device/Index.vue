<template>
    <el-row :gutter="10">
        <el-col :span="17">

            <el-card class="deviceCard">
                <template #header>
                    设备管理
                    <el-button type="primary" @click="openDialog">添加设备</el-button>
                </template>

                <div class="search">
                    <el-select v-model="searchForm.typeId" filterable placeholder="请选择设备类型" @change="searchDevice">
                        <template #prefix>
                            设备类型
                        </template>
                        <el-option label="全部设备类型" :value=-1 />
                        <el-option v-for="item in typeList" :key="item.deviceTypeId" :label="item.typeName"
                            :value="item.deviceTypeId" />
                    </el-select>
                    <el-input @clear="searchDevice" clearable v-model="searchForm.deviceName" placeholder="请输入设备名称">
                        <template #append>
                            <el-button icon="Search" @click="searchDevice" />
                        </template>
                    </el-input>
                </div>

                <el-divider />
                <el-table :data="tableData" border>
                    <el-table-column prop="deviceId" label="id" v-if="show" />
                    <el-table-column prop="deviceName" label="设备名称" />
                    <el-table-column prop="deviceNo" label="设备编号" />
                    <el-table-column prop="typeName" label="类型" />
                    <el-table-column prop="initiation" 
                                    label="启用情况" 
                                    :filters="[
                                        { text: '停用', value: 1 },
                                        { text: '启用', value: 2 },
                                    ]" 
                                    :filter-method="filterTag" 
                                    filter-placement="right"
                    >
                        <template #default="scope">
                            <el-tag v-if="scope.row.initiation == 1" type="info" disable-transitions>
                                <el-icon>
                                    <WarnTriangleFilled />
                                </el-icon> 停用
                            </el-tag>
                            <el-tag v-else-if="scope.row.initiation == 2" type="success" disable-transitions>
                                <el-icon>
                                    <SuccessFilled />
                                </el-icon> 启用
                            </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column prop="deviceStatus" 
                                    label="设备状态" 
                                    :filters="[
                                        { text: '正常', value: 1 },
                                        { text: '故障', value: 2 },
                                        { text: '临期', value: 3 },
                                    ]" 
                                    :filter-method="filterStatus" 
                                    filter-placement="right">
                        <template #default="scope">
                            <el-tag v-if="scope.row.initiation == 1 && scope.row.deviceStatus == 2" type="info"
                                disable-transitions>
                                关闭 故障
                            </el-tag>
                            <el-tag v-else-if="scope.row.initiation == 1 && scope.row.deviceStatus == 1" type="info"
                                disable-transitions>
                                关闭 正常
                            </el-tag>
                            <el-tag v-else-if="scope.row.initiation == 1 && scope.row.deviceStatus == 3" type="info"
                                disable-transitions>
                                关闭 临期
                            </el-tag>
                            <el-tag v-else-if="scope.row.deviceStatus == 1" type="success" disable-transitions>
                                <el-icon>
                                    <SuccessFilled />
                                </el-icon> 正常
                            </el-tag>
                            <el-tag v-else-if="scope.row.deviceStatus == 2" type="warning" disable-transitions>
                                <el-icon>
                                    <WarnTriangleFilled />
                                </el-icon> 故障
                            </el-tag>
                            <el-tag v-else-if="scope.row.deviceStatus == 3" type="danger" disable-transitions>
                                <el-icon>
                                    <AlarmClock />
                                </el-icon> 临期
                            </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column prop="expirationDate" label="有效期至" />
                    <el-table-column prop="period" label="检查周期" />
                    <el-table-column prop="areaName" label="所在厂区" />
                    <el-table-column align="center" label="更多内容">
                        <template #default="scope">
                            <el-button link type="primary" @click.prevent="detailDevice(scope.row.deviceId)">
                                <el-icon>
                                    <Postcard />
                                </el-icon>
                            </el-button>
                            <el-button link type="success" @click.prevent="openDeviceEditDialog(scope.row.deviceId)">
                                <el-icon>
                                    <Edit />
                                </el-icon>
                            </el-button>
                            <el-button link type="danger"
                                @click.prevent="deleteDevice({ deviceId: scope.row.deviceId })">
                                <el-icon>
                                    <Delete />
                                </el-icon>
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <!-- 分页 -->
                <el-pagination :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
                    :page-sizes="[10, 20, 30, 40]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
                    @size-change="handleSizeChange" @current-change="handleCurrentChange" />
            </el-card>
        </el-col>

        <el-col :span="7">
            <el-card class="deviceTypeCard">
                <template #header>
                    <p>类别</p>
                    <!-- <el-button type="primary"  @click="openDialog">添加设备</el-button> -->
                </template>
                <el-input @clear="getTypeList" clearable v-model="searchTypeForm.typeName" placeholder="请输入设备类型">
                    <template #append>
                        <el-button icon="Search" @click="getTypeList" />
                    </template>
                </el-input>
                <el-table :data="typeTableData" style="width: 100%" max-height="570">
                    <el-table-column label="设备类型" prop="typeName">
                    </el-table-column>
                    <el-table-column label="描述" align="center" prop="description">
                    </el-table-column>
                    <el-table-column label="数量" align="center" prop="num">
                    </el-table-column>
                    <el-table-column fixed="right" align="center" label="更多内容">
                        <template #default="scope">
                            <el-button link type="success" @click.prevent="openTypeEditDialog(scope.row.deviceTypeId)">
                                <el-icon>
                                    <Edit />
                                </el-icon>
                            </el-button>
                            <el-button link type="danger"
                                @click.prevent="deleteDeviceType({ deviceTypeId: scope.row.deviceTypeId })">
                                <el-icon>
                                    <Delete />
                                </el-icon>
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <template #footer>
                    <el-button style="width: 100%;margin-top: 10px;" @click="openTypeDialog">
                        新的类别
                    </el-button>
                </template>
            </el-card>
        </el-col>
    </el-row>

    <!-- 弹窗 -->
    <el-dialog title="添加设备" v-model="dialogVisible" @close="addDialogResetForm()">
            <el-form :model="addForm" ref="AddDialogRef" :rules="rules">
                <el-form-item prop="deviceName" label="设备名称:">
                    <el-input v-model="addForm.deviceName" placeholder="请输入设备名称"></el-input>
                </el-form-item>
                <el-form-item prop="deviceNo" label="设备编号:">
                    <el-input v-model="addForm.deviceNo" placeholder="请输入设备编号"></el-input>
                </el-form-item>
                <el-form-item prop="deviceInfo" label="设备描述:">
                    <el-input v-model="addForm.deviceInfo" placeholder="请填写设备描述"></el-input>
                </el-form-item>

                <el-form-item prop="typeId" label="设备类型:">
                    <el-select v-model="addForm.typeId" filterable placeholder="请选择设备类型">
                        <el-option v-for="item in typeList" :key="item.deviceTypeId" :label="item.typeName"
                            :value="item.deviceTypeId" />
                    </el-select>
                </el-form-item>

                <el-form-item prop="period" label="检查周期:">
                    <el-space>
                        <el-input-number v-model="addForm.period_month" :min="0">
                            <template #suffix>
                                <span>月</span>
                            </template>
                        </el-input-number>
                        <el-input-number v-model="addForm.period_day" :min="0" :max="30">
                            <template #suffix>
                                <span>日</span>
                            </template>
                        </el-input-number>
                    </el-space>
                </el-form-item>

                <el-form-item prop="expirationDate" label="有效期至:">
                    <el-date-picker v-model="addForm.expirationDate" type="date" placeholder="Pick a day"
                        :disabled-date="disabledDate" :shortcuts="shortcuts" :size="size" />
                </el-form-item>

                <el-form-item prop="enable" label="状态:">
                    <el-switch v-model="enable" style="margin-left: 24px" inline-prompt active-text="启用"
                        inactive-text="关闭" />
                </el-form-item>
                <el-form-item prop="area" label="使用厂区:" v-if="enable">
                    <el-select v-model="deviceArea.areaId" filterable placeholder="请分配使用厂区">
                        <el-option v-for="areaIdItem in areaList" :key="areaIdItem.areaId" :label="areaIdItem.areaName"
                            :value="areaIdItem.areaId" />
                    </el-select>
                </el-form-item>

                <el-button type="primary" @click="addDialogOnSubmit()">保存</el-button>
                <el-button type="primary" @click="addDialogResetForm()">重置</el-button>
            </el-form>
        </el-dialog>

    <el-dialog title="编辑设备信息" v-model="deviceEditDialogVisible" @close="closeDeviceEditDialog()">
            <el-form :model="deviceDetail" ref="editDialogRef" :rules="editRules">
                <el-form-item prop="deviceId" label="设备ID:" >
                    <el-input v-model="deviceDetail.deviceId" :readonly="true"></el-input>
                </el-form-item>
                <el-form-item prop="deviceNo" label="设备编号:" >
                    <el-input v-model="deviceDetail.deviceNo" placeholder="请输入设备编号" :readonly="true"></el-input>
                </el-form-item>
                <el-form-item prop="deviceName" label="设备名称:">
                    <el-input v-model="deviceDetail.deviceName" placeholder="请输入设备名称"></el-input>
                </el-form-item>

                <el-form-item prop="deviceInfo" label="设备描述:">
                    <el-input v-model="deviceDetail.deviceInfo" placeholder="请填写设备描述"></el-input>
                </el-form-item>

                <el-form-item prop="typeId" label="设备类型:">
                    <el-select v-model="deviceDetail.typeId" filterable placeholder="请选择设备类型">
                        <el-option v-for="item in typeList" :key="item.deviceTypeId" :label="item.typeName"
                            :value="item.deviceTypeId" />
                    </el-select>
                </el-form-item>

                <el-form-item prop="period" label="检查周期:">
                    <el-space>
                        <el-input-number v-model="deviceDetail.period_month" :min="0">
                            <template #suffix>
                                <span>月</span>
                            </template>
                        </el-input-number>
                        <el-input-number v-model="deviceDetail.period_day" :min="0" :max="30">
                            <template #suffix>
                                <span>日</span>
                            </template>
                        </el-input-number>
                    </el-space>
                </el-form-item>

                <el-form-item prop="expirationDate" label="有效期至:">
                    <el-date-picker v-model="deviceDetail.expirationDate" type="date" placeholder="Pick a day"
                        :disabled-date="disabledDate" :shortcuts="shortcuts" :size="size" />
                </el-form-item>

                <el-form-item prop="enable" label="状态:">
                    <el-switch v-model="enable" style="margin-left: 24px" inline-prompt active-text="启用"
                        inactive-text="关闭" />
                </el-form-item>
                <el-form-item prop="area" label="使用厂区:" v-if="enable">
                    <el-select v-model="deviceArea.areaId" filterable placeholder="请分配使用厂区">
                        <el-option v-for="areaIdItem in areaList" :key="areaIdItem.areaId" :label="areaIdItem.areaName"
                            :value="areaIdItem.areaId" />
                    </el-select>
                </el-form-item>

                <el-button type="primary" @click="editDialogOnSubmit">保存</el-button>
                <el-button type="primary" @click="editDialogResetForm">重置</el-button>
            </el-form>
        </el-dialog>
    <deviceTypeAddDialog ref="typeDialogRef" />
    <deviceTypeEditDialog ref="typeEditDialogRef" />


</template>


<script setup>
import userApi from "../../api/api";
import { onMounted, reactive, ref, onBeforeMount  } from "vue";
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus';

import deviceTypeAddDialog from '../../components/deviceTypeAddDialog.vue';
import deviceTypeEditDialog from '../../components/deviceTypeEditDialog.vue';

onBeforeMount(async () => {
    addForm.deviceName = '';
    addForm.deviceNo = '';
    addForm.deviceInfo = '';
    addForm.typeId = '';
    addForm.period_month = 0;
    addForm.period_day = 0;
    addForm.expirationDate = '';

    emptyDeviceDetail();
})
const router = useRouter();
const show = false;
let tableData = ref([]);
let typeTableData = ref([]);
let total = ref(0);
const typeList = ref([]);

// 调用后端getTypeList方法，需要有key为typeName的map类型参数（用于设备类型卡片中的模糊查找），
// 这里需要显示所有类型，构造空input作为参数
const getDeviceType = async () => {
    const res = await userApi.getTypeList({ typeName: '' });
    const areaListRes = await userApi.getAreaOptList();
    typeList.value = res.data.data;
    areaList.value = areaListRes.data.areaList;
};

const searchForm = reactive({
    pageNum: 1,
    pageSize: 10,
    deviceName: '',
    typeId: -1
})
const searchTypeForm = reactive({
    typeName: ''
})
const refresh = () => {
    getDeviceList();
    getTypeList();
    getDeviceType();
};
onMounted(() => {
    refresh();
})
const getDeviceList = async () => {
    const res = await userApi.getDeviceList(searchForm);

    tableData.value = res.data.data;
    total.value = res.data.total;
}
const getTypeList = async () => {
    const res = await userApi.getTypeList(searchTypeForm);
    console.log(res);
    typeTableData.value = res.data.data;
}

const searchDevice = () => {
    searchForm.pageNum = 1;
    getDeviceList();
}
const handleSizeChange = (pageSize) => {
    searchForm.pageSize = pageSize;
    getDeviceList();
}
const handleCurrentChange = (pageNum) => {
    searchForm.pageNum = pageNum;
    getDeviceList();
}

const deleteDevice = async (data) => {
    ElMessageBox.confirm(
        '请确认当前设备以停用。删除设备同时该设备检查记录也会删除，确定要删除该设备信息吗?',
        {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(async () => {
        const deleteRes = await userApi.deleteDevice(data);
        console.log(deleteRes.data);
        if (deleteRes != null) {
            if (deleteRes.data.data == -1) {
                // ElMessage.error(deleteRes.data.msg);
                ElMessageBox.alert(deleteRes.data.msg, '设备删除失败', {
                    confirmButtonText: '确定',
                    type: 'error',
                });
            } else if (deleteRes.data.data == 1) {
                ElMessage.success("设备删除成功");
            }
        }
        getDeviceList();
    }).catch(() => {
        ElMessage({
            type: 'info',
            message: '取消',
        })
    })
}

const deleteDeviceType = async (data) => {
    ElMessageBox.confirm(
        '请确认没有该类型设备。确定要删除该设备类型吗?',
        {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(async () => {
        const typeDeleteRes = await userApi.deleteDeviceType(data);
        console.log(typeDeleteRes.data);
        if (typeDeleteRes != null) {
            if (typeDeleteRes.data.data == -1) {
                // ElMessage.error(typeDeleteRes.data.msg);
                ElMessageBox.alert(typeDeleteRes.data.msg, '设备类型删除失败', {
                    confirmButtonText: '确定',
                    type: 'error',
                });
            } else if (typeDeleteRes.data.data == 1) {
                ElMessage.success("设备类型删除成功");
            }
        }
        getTypeList();
    }).catch(() => {
        ElMessage({
            type: 'info',
            message: '取消',
        })
    })
}

const detailDevice = (deviceId) => {
    router.push({ path: '/device/detail', query: { deviceId: deviceId } });
}



const typeDialogRef = ref(null);
function openTypeDialog() {
    typeDialogRef.value.showTypeDialog();
};

const typeEditDialogRef = ref(null);
function openTypeEditDialog(date) {
    typeEditDialogRef.value.showTypeEditDialog(date);
};

const filterTag = (value, row) => {
    return row.initiation === value
}

const filterStatus = (value, row) => {
    if (value == 1) {
        return row.deviceStatus == 1;
    } else if (value == 2) {
        return row.deviceStatus == 2;
    } else if (value == 3) {
        return row.deviceStatus == 3;
    }
}

// ****************************************************************
const AddDialogRef = ref();
const enable = ref(false);

const addForm = reactive({
    deviceName: '', deviceNo: '', deviceInfo: '', typeId: '', period_month: 0, period_day: 0, expirationDate: '', initiation: 1
});
const deviceArea = reactive({
    deviceId: '', areaId: ''
});
const rules = reactive({
    deviceName: [{ required: true, message: "请填写设备名称", trigger: "blur" }],
    deviceNo: [{ required: true, message: "请填写设备编号", trigger: "blur" }],
    deviceInfo: [{ required: true, message: "请填写设备描述", trigger: "blur" }],
    typeId: [{ required: true, message: "请选择设备类型", trigger: "blur" }],
    period: [{
        validator: function (rule, value, callback) {
            if (addForm.period_month == 0 && addForm.period_day == 0) {
                callback(new Error("请填写检查周期"));
            } else {
                callback();
            }
        },
        trigger: "change"
    }],
    expirationDate: [{ required: true, message: "请选择有效期", trigger: "blur" }],
    area: [{
        validator: function (rule, value, callback) {
            if (!deviceArea.areaId) {
                callback(new Error("请选择分配厂区"));
            } else {
                callback();
            }
        }, trigger: "blur"
    }],
});
const areaList = ref([]);

const addDialogOnSubmit = () => {
    console.log(enable.value);
    if (enable.value) {
        addForm.initiation = 2;
    }
    if (!AddDialogRef) return;
    AddDialogRef.value.validate(async (valid) => {
        if (valid) {
            console.log(addForm);

            const res = await userApi.saveDevice(addForm);
            console.log(res.data);
            if (res.data != null) {
                if (res.data.data == 0) {
                    ElMessage.error("该设备已存在（设备编号重复）");
                } else {
                    if (res.data) {
                        ElMessage.success("新增设备成功");
                        deviceArea.deviceId = res.data.deviceId;
                        console.log("新增设备成功");
                        if (enable.value) {
                            const deviceAreaRes = await userApi.saveDeviceArea(deviceArea);
                            if (deviceAreaRes.data != null) {
                                if (res.data.data == 1) {
                                    ElMessage.success("设备分配成功");
                                }
                            }
                        }
                        closeDialog();
                        refresh();
                    } else {
                        ElMessage.error("新增设备失败");
                    }
                }
            } else {
                ElMessage.error("服务器内部错误");
            }
        } else {
            return false;
        }
    });
};
const addDialogResetForm = () => {
    console.log("reset")
    if (!AddDialogRef) return;
    AddDialogRef.value.resetFields();
};

const dialogVisible = ref(false)
function openDialog() {
    dialogVisible.value = true
};
const closeDialog = () => {
    addDialogResetForm();
    dialogVisible.value = false;
}
// ****************************************************************
const editDialogRef = ref();
const deviceEditDialogVisible = ref(false);
const editDeviceId = ref();
function openDeviceEditDialog(date) {
    deviceEditDialogVisible.value = true;
    editDeviceId.value = date;
    getDeviceById(editDeviceId.value);
};
let oldDeviceArea = ref();
let oldInitiation = ref();
const deviceDetail = reactive({
    deviceId: '',
    deviceName: '',
    deviceNo: '',
    deviceInfo: '',
    typeId: '',
    period_month: 0,
    period_day: 0,
    expirationDate: '',
    initiation: 0
});
const emptyDeviceDetail = async () => {
    deviceDetail.deviceName = '';
    deviceDetail.deviceNo = '';
    deviceDetail.deviceInfo = '';
    deviceDetail.typeId = '';
    deviceDetail.period_month = 0;
    deviceDetail.period_day = 0;
    deviceDetail.expirationDate = '';
}
const getDeviceById = async (data) => {
    const deviceDetailRes = await userApi.getDevice({ deviceId: data });
    console.log(deviceDetailRes);

    deviceDetail.deviceId = deviceDetailRes.data.data.deviceId;
    deviceDetail.deviceName = deviceDetailRes.data.data.deviceName;
    deviceDetail.deviceNo = deviceDetailRes.data.data.deviceNo;
    deviceDetail.deviceInfo = deviceDetailRes.data.data.deviceInfo;
    deviceDetail.typeId = deviceDetailRes.data.data.typeId;
    deviceDetail.period_month = deviceDetailRes.data.data.period_month;
    deviceDetail.period_day = deviceDetailRes.data.data.period_day;
    deviceDetail.expirationDate = deviceDetailRes.data.data.expirationDate;
    deviceDetail.initiation = deviceDetailRes.data.data.initiation;

    deviceArea.areaId = deviceDetailRes.data.data.areaId;

    oldDeviceArea.value = deviceDetailRes.data.data.areaId;//记录设备原厂区
    oldInitiation.value = deviceDetailRes.data.data.initiation;//记录设备原状态

    if (deviceDetail.initiation == 2) {
        enable.value = true;
    } else if (deviceDetail.initiation == 1) {
        enable.value = false;
    }
};
const editRules = reactive({
    deviceName: [{ required: true, message: "请填写设备名称", trigger: "blur" }],
    deviceNo: [{ required: true, message: "请填写设备编号", trigger: "blur" }],
    deviceInfo: [{ required: true, message: "请填写设备描述", trigger: "blur" }],
    typeId: [{ required: true, message: "请选择设备类型", trigger: "blur" }],
    period: [{
      validator: function (rule, value, callback) {
        if (deviceDetail.period_month==0&&deviceDetail.period_day==0) {
          callback(new Error("请填写检查周期"));
        } else {
          callback();
        }
      },
      trigger: "change"
    }],
    expirationDate: [{ required: true, message: "请选择有效期", trigger: "blur" }],
    area: [{
      validator: function (rule, value, callback) {
        if (!deviceArea.areaId) {
          callback(new Error("请选择分配厂区"));
        } else {
          callback();
        }
      },trigger: "blur" }],
});
const editDialogOnSubmit = () => {
    console.log(enable.value);
    deviceArea.deviceId = deviceDetail.deviceId;//记录da中间表的deviceId，用于处理中间表数据

    if (enable.value) {
        deviceDetail.initiation = 2;
    } else {
        deviceDetail.initiation = 1;
    }

    if (!editDialogRef) return;
    editDialogRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.updateDevice(deviceDetail);
            console.log(res.data);
            if (res.data != null) {
                if (res.data) {
                    ElMessage.success("设备信息修改成功");
                    // 所有可能得状态
                    // 需要更改的：启用->停用、启用更改厂区、停用->启用
                    // 不需要更改的：保持停用、保持启用且为更改厂区
                    if (oldInitiation.value == 1 && deviceDetail.initiation == 1) {
                        console.log("用户没有调整设备状态，设备一直处于停用状态，不做处理");
                    } else if (oldInitiation.value == 2 && deviceDetail.initiation == 2 && oldDeviceArea.value == deviceArea.areaId) {
                        console.log("设备一直处于启用状态，用户没有调整设备使用厂区，不做处理");
                    }
                    else {
                        // 需要更改的情况：启用->停用、启用更改厂区、停用->启用
                        //不管如何更改，先删除device_area表中原数据，然后判断是否添加新的数据
                        // 停用->启用原则上不需要进行删除，但是进行删除可以对数据做一次保证
                        const deletedeviceAreaRes = await userApi.deleteDeviceArea(deviceArea);

                        if (oldInitiation.value == 1 && deviceDetail.initiation == 2) {
                            // 停用->启用
                            const deviceAreaRes = await userApi.saveDeviceArea(deviceArea);
                            if (deviceAreaRes.data != null) {
                                if (res.data.data == 1) {
                                    ElMessage.success("设备分配成功");
                                }
                            }
                        } else if (deletedeviceAreaRes.data.data == 1 && enable.value) {
                            //如果是启用更改厂区，先判断删掉了之前的并且当前启用
                            console.log(deviceArea)
                            const deviceAreaRes = await userApi.saveDeviceArea(deviceArea);
                            if (deviceAreaRes.data != null) {
                                if (res.data.data == 1) {
                                    ElMessage.success("设备分配成功");
                                }
                            }
                        }
                    }
                    closeDeviceEditDialog();
                    refresh();
                } else {
                    ElMessage.error("设备信息修改失败");
                }

            } else {
                ElMessage.error("服务器内部错误");
            }
        } else {
            return false;
        }
    });
};
const editDialogResetForm = () => {
    const data = deviceDetail.deviceId;
    getDeviceById(data);
}

const closeDeviceEditDialog = () => {
    if (!editDialogRef) return;
    editDialogRef.value.resetFields();
    deviceEditDialogVisible.value = false;
}
</script>


<style scoped>
::v-deep .el-card__header {
    display: flex;
    align-items: center;
    justify-content: space-between;
}


.search {

    .el-input {
        padding-left: 30px;
        width: 40%;
    }

    .el-select {
        width: 40%;
        
    }

    .onSubmit {
        size: large;
        margin-left: 30px;
    }
}

.el-table {
    margin-top: 20px;
}

.el-pagination {
    margin-top: 20px
}

.deviceTypeCard {
    height: 100%;
}
</style>