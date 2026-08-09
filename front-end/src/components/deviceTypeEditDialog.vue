<template>
    <div>
        <el-dialog title="修改类别" v-model="typeEditDialogVisible" @close="closeTypeEditDialog">
            <el-form :model="deviceType" ref="editformRef" :rules="rules">
                <el-form-item prop="deviceTypeId" label="设备类型ID:" >
                    <el-input v-model="deviceType.deviceTypeId" :readonly="true"></el-input>
                </el-form-item>
                <el-form-item prop="typeName" label="类别名称:">
                    <el-input v-model="deviceType.typeName" placeholder="请输入类别名称"></el-input>
                </el-form-item>

                <el-form-item prop="description" label="类别描述:">
                    <el-input v-model="deviceType.description" placeholder="请填写类别描述"></el-input>
                </el-form-item>

                <el-button type="primary" @click="onSubmit">保存</el-button>
                <el-button type="primary" @click="resetForm">重置</el-button>
            </el-form>
        </el-dialog>
    </div>

</template>

<script setup>
import { ref, reactive, onBeforeMount } from 'vue'
import { ElDialog, ElMessage } from 'element-plus'

import userApi from "../api/api";

onBeforeMount(async () => {
    emptyDeviceTypeDetail();
})

const editformRef = ref();
const deviceType = reactive({
    deviceTypeId: '', typeName: '', description: ''
})
const rules = reactive({
    typeName: [{ required: true, message: "请填写设备类型名", trigger: "blur" }],
    description: [{ required: true, message: "请填写设备类型描述", trigger: "blur" }],
});

const getDeviceType = async (data) => {
    const deviceDetailRes = await userApi.getDeviceType({ deviceTypeId: data });
    console.log(deviceDetailRes);

    deviceType.deviceTypeId = deviceDetailRes.data.data.deviceTypeId;
    deviceType.typeName = deviceDetailRes.data.data.typeName;
    deviceType.description = deviceDetailRes.data.data.description;
};

const onSubmit = () => {
    if (!editformRef) return;
    editformRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.updateDeviceType(deviceType);
            console.log(res.data.data);
            if (res.data != null) {
                if (res.data) {
                    ElMessage.info("修改成功");
                    closeTypeEditDialog();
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

const emptyDeviceTypeDetail = async () => {
    deviceType.typeName = '';
    deviceType.description = '';
}

const resetForm = () => {
    const data = deviceType.deviceTypeId;
    getDeviceType(data);
};


const typeEditDialogVisible = ref(false);
const deviceTypeId = ref();
const showTypeEditDialog = (date) => {
    typeEditDialogVisible.value = true;
    deviceTypeId.value = date;
    getDeviceType(deviceTypeId.value);
}

const closeTypeEditDialog = () => {
    if (!editformRef) return;
    editformRef.value.resetFields();
    typeEditDialogVisible.value = false;
}

//定义暴露出去的函数和变量
defineExpose({
    showTypeEditDialog, deviceTypeId, typeEditDialogVisible, closeTypeEditDialog,
})
</script>



<style scoped></style>
