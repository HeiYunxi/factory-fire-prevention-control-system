<template>
    <div>
        <el-dialog title="编辑设备信息" v-model="deviceEditDialogVisible" @close="closeDeviceEditDialog()">
            <el-form :model="deviceDetail" ref="formRef" :rules="rules">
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

                <el-button type="primary" @click="onSubmit">保存</el-button>
                <el-button type="primary" @click="resetForm">重置</el-button>
            </el-form>
        </el-dialog>
    </div>
</template>

<script setup>
import { ref, reactive, onMounted, onBeforeMount } from 'vue'
import { ElDialog, ElMessage } from 'element-plus'
import userApi from "../api/api";

const formRef = ref();
const enable = ref(false);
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
onBeforeMount(async () => {
    emptyDeviceDetail();
})
onMounted(() => {
    getDeviceType();
});
const typeList = ref([]);
const areaList = ref([]);
// 调用后端getTypeList方法，需要有key为typeName的map类型参数（用于设备类型卡片中的模糊查找），
// 这里需要显示所有类型，构造空input作为参数
const input = reactive({
    typeName: ''
})
const getDeviceType = async () => {
    const typeListRes = await userApi.getTypeList(input);
    const areaListRes = await userApi.getAreaOptList();
    typeList.value = typeListRes.data.data;
    areaList.value = areaListRes.data.areaList;
};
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

const onSubmit = () => {
    console.log(enable.value);
    deviceArea.deviceId = deviceDetail.deviceId;//记录da中间表的deviceId，用于处理中间表数据

    if (enable.value) {
        deviceDetail.initiation = 2;
    } else {
        deviceDetail.initiation = 1;
    }

    if (!formRef) return;
    formRef.value.validate(async (valid) => {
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
const resetForm = () => {
    const data = deviceDetail.deviceId;
    getDeviceById(data);
}


const deviceEditDialogVisible = ref(false);
const editDeviceId = ref();

const showDeviceEditDialog = (date) => {
    deviceEditDialogVisible.value = true;
    editDeviceId.value = date;
    getDeviceById(editDeviceId.value);
}

const closeDeviceEditDialog = () => {
    if (!formRef) return;
    formRef.value.resetFields();
    deviceEditDialogVisible.value = false;
}

//定义暴露出去的函数和变量
defineExpose({
    showDeviceEditDialog, editDeviceId, deviceEditDialogVisible, closeDeviceEditDialog,
})
</script>



<style scoped></style>
