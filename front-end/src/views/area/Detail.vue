<template>
  <el-row :gutter="10">
    <el-col :span="10">
      <el-card class="areaDescriptionCard">
        <template #header>
          <el-page-header @click="router.go(-1)"></el-page-header>
        </template>
        <el-descriptions border :column="4" style="margin-bottom: 20px;" label-width="100px">
          <el-descriptions-item label="厂区名称" :span="2">{{ areaTableData.areaName }}</el-descriptions-item>
          <el-descriptions-item label="负责人" :span="2">{{ areaTableData.userName }}
          </el-descriptions-item>
          <el-descriptions-item label="厂区信息" :span="4">{{ areaTableData.description }}</el-descriptions-item>
          <el-descriptions-item label="厂区地址" :span="4">
            {{ areaTableData.areaPosition }}
          </el-descriptions-item>

          <el-descriptions-item label="负责人电话" :span="2">{{ areaTableData.phone }}
          </el-descriptions-item>
          <el-descriptions-item label="负责人邮箱" :span="2">{{ areaTableData.email }}
          </el-descriptions-item>
        </el-descriptions>

        <el-table :data="tableData" border>
          <el-table-column prop="deviceId" label="id" v-if="show" />
          <el-table-column prop="deviceName" label="设备名称" />
          <el-table-column prop="deviceNo" label="设备编号" />
          <el-table-column prop="typeName" label="类型" />
          <el-table-column prop="deviceStatus" label="状态">
            <template #default="scope">
              <el-tag v-if="scope.row.deviceStatus == 1" type="success" disable-transitions>
                <el-icon>
                  <SuccessFilled />
                </el-icon> 正常
              </el-tag>
              <el-tag v-else-if="scope.row.deviceStatus == 2" type="warning" disable-transitions>
                <el-icon>
                  <WarnTriangleFilled />
                </el-icon> 故障
              </el-tag>
              <el-tag v-else-if="scope.row.deviceStatus == 3" type="primary" disable-transitions>
                <el-icon>
                  <AlarmClock />
                </el-icon> 临期
              </el-tag>
            </template>
          </el-table-column>
          <!-- <el-table-column prop="expirationDate" label="有效期至" /> -->
          <el-table-column prop="period" label="检查周期" />
        </el-table>
      </el-card>
    </el-col>
    <el-col :span="14">
      <el-card class="detectCard">

        <div class="imgBlock">
          <div class="inputImgDiv">
            <img class="inputImg" :src="inputImgUrl" v-show="showImg(inputImgUrl)" />
            <el-empty description="请上传图片" v-show="!showImg(inputImgUrl)" />
          </div>
          <div class="resultImgDiv">
            <img class="resultImg" :src="resultImgUrl" v-show="showImg(resultImgUrl)" />
            <el-empty description="请开始识别" v-show="!showImg(resultImgUrl)" />
          </div>
        </div>
        <div class="btnBlock">
          <el-upload ref="upload" class="upload" action="" :limit="1" :on-exceed="handleExceed" :on-change="changeFile"
            :auto-upload="false" :show-file-list="false">
            <template #trigger>
              <el-button type="primary">选择文件</el-button>
            </template>
            <template #tip>
              <div class="el-upload__tip text-red">
                上传文件格式为jpg、png的图片，限制上传一张图片，新图片会覆盖原图片
              </div>
            </template>
          </el-upload>
          <el-button @click="detect" :disabled="noInput">开始识别</el-button>
        </div>
        <el-divider content-position="left">识别信息</el-divider>
        <el-descriptions border :column="4" style="margin-top: 20px;">
          <el-descriptions-item label="识别火焰数量" :span="2" label-width="130px">{{ detection.fireNum
            }}</el-descriptions-item>
          <el-descriptions-item label="识别浓烟数量" :span="2" label-width="130px">{{ detection.smokeNum
            }}</el-descriptions-item>
          <el-descriptions-item label="输入图片地址" :span="4">{{ detection.inputImgUrl }}</el-descriptions-item>
          <el-descriptions-item label="结果图片地址" :span="4">{{ detection.resultImgUrl }}</el-descriptions-item>
        </el-descriptions>
        <!-- <div class="resultBlock">
          {{ detection.result }}
        </div> -->

        <el-button @click="goMyDetect()" class="goMyDetectBtn">查看该厂区的识别记录</el-button>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup>
import { ElMessage } from "element-plus";
import userApi from "../../api/api";
import { onBeforeMount, reactive, ref, nextTick } from "vue";
import { useRoute, useRouter } from 'vue-router';
const route = useRoute();
const router = useRouter();

let areaId = ref();
const show = false;
let tableData = ref([]);
let areaTableData = reactive({
  areaName: '',
  description: '',
  areaPosition: '',
  safetyStatus: '',
  userName: '',
  email: '',
  phone: ''
})
let detection = reactive({
  fireNum: '',
  smokeNum: '',
  inputImgUrl: '',
  resultImgUrl: '',
  result: '',
})
let upload = ref();


let inputImgUrl = ref();
let resultImgUrl = ref();

onBeforeMount(async () => {
  if (null != route.query.areaId) {
    areaId.value = route.query.areaId;
  }
  if (null == route.query.areaId) {
    areaId.value = sessionStorage.getItem("areaId");
  }

  getDeviceListByArea({ areaId: areaId.value });
  getAreaAndManagerByAreaId({ areaId: areaId.value });

  sessionStorage.setItem('areaId', areaId.value);

})

const getDeviceListByArea = async (areaId) => {
  const res = await userApi.getDeviceListByArea(areaId);
  tableData.value = res.data.data;
}
const getAreaAndManagerByAreaId = async (areaId) => {
  const res = await userApi.getAreaAndManagerByAreaId(areaId);

  areaTableData.areaName = res.data.data[0].areaName;
  areaTableData.description = res.data.data[0].description;
  areaTableData.areaPosition = res.data.data[0].areaPosition;
  areaTableData.safetyStatus = res.data.data[0].safetyStatus;
  areaTableData.userName = res.data.data[0].userName;
  areaTableData.email = res.data.data[0].email;
  areaTableData.phone = res.data.data[0].phone;
}
const noInput = ref(true);

const changeFile = (file) => {
  const fileSuffix = file.name.substring(file.name.lastIndexOf(".") + 1);
  if (['jpg', 'png'].indexOf(fileSuffix) === -1) {
    ElMessage.error('请上传文件格式为jpg、png的图片！');
    return;
  }
  imgFormData.set('file', file.raw);
  let reader = new FileReader();   //读文件的对象 FileReader
  // readAsDataURL file 将文件读取为 DataURL
  reader.readAsDataURL(file.raw)
  reader.onload = (e) => {
    // 读取文件内容
    inputImgUrl.value = e.target.result;
  }
  noInput.value = false;

}

const handleExceed = (files) => {
  upload.value.clearFiles()
  nextTick(() => {
    upload.value.handleStart(files[0])
  })
}
const imgFormData = new FormData()

const detect = async () => {
  const detectImgUploadRes = await userApi.detectUpload(imgFormData);
  const detectRes = await userApi.detect({ path: detectImgUploadRes.data.path, http: detectImgUploadRes.data.http, areaId: areaId.value });

  resultImgUrl.value = detectRes.data.resultImgUrl;
  detection.fireNum = detectRes.data.fireNum;
  detection.smokeNum = detectRes.data.smokeNum;
  detection.inputImgUrl = detectRes.data.inputImgUrl;
  detection.resultImgUrl = detectRes.data.resultImgUrl;
  detection.result = detectRes.data.result

  noInput.value = true;
}

const showImg = (data) => {
  if (data == undefined) {
    return false;
  } else {
    return true;
  }
}
const goMyDetect = () => {
  router.push({ path: '/detect/myDetect' });
}
</script>

<style scoped>
.areaDescriptionCard {
  height: 88vh;
}

.detectCard {
  height: 88vh;
}

.imgBlock {
  display: flex;
  justify-content: space-around;
  margin-bottom: 20px;
}

.inputImgDiv {
  border: 0.5px solid #c2c2c2;
  height: 350px;
  width: 49.5%;
  display: flex;
  justify-content: center;
  align-items: center;

}

.inputImg {
  width: 97%;
  height: 97%;
  object-fit: contain;
  margin: auto;

}

.resultImgDiv {
  border: 0.5px solid #c2c2c2;
  height: 350px;
  width: 49.5%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.resultImg {
  width: 97%;
  height: 97%;
  object-fit: contain;
}

.btnBlock {
  display: flex;
  justify-content: space-between;
  margin-bottom: 60px;
}

.resultBlock {
  color: #3e3e3e;
  border: 0.5px solid #c2c2c2;
  padding: 5px;
  margin-top: 20px;
  height: 100px;
  overflow: auto;
}

.goMyDetectBtn {
  margin-top: 40px;
  float: right;
}
</style>