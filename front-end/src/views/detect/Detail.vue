<template>
    <el-card style="height: 87vh;">
        <template #header>
            <el-page-header @click="router.go(-1)"></el-page-header>
        </template>
        <div style="padding-left: 30px;">
            <el-row :gutter="10">
                <el-col :span="13">
                    <el-descriptions title="识别信息" border :column="4" label-width="130px">
                        <el-descriptions-item label="识别ID" :span="4">{{ detectId }}</el-descriptions-item>
                        <el-descriptions-item label="识别火焰数量" :span="4">{{ detection.fireNum }}</el-descriptions-item>
                        <el-descriptions-item label="识别浓烟数量" :span="4">{{ detection.smokeNum }}</el-descriptions-item>
                        <el-descriptions-item label="输入图片地址" :span="4"> {{ detection.inputImgUrl }}
                        </el-descriptions-item>

                        <el-descriptions-item label="输出图片地址" :span="4"> {{ detection.resultImgUrl }}
                        </el-descriptions-item>

                    </el-descriptions>
                    <p>识别记录</p>
                    <div class="resultBlock">
                        {{ detection.result }}
                    </div>
                </el-col>
                <el-col :span="11">
                    <div class="imgDiv">
                        <img class="inputImg" :src="inputImgUrl" v-show="showImg(inputImgUrl)" />
                        <el-empty description="请上传图片" v-show="!showImg(inputImgUrl)" />
                    </div>
                    <div class="imgDiv">
                        <img class="resultImg" :src="resultImgUrl" v-show="showImg(resultImgUrl)" />
                        <el-empty description="请开始识别" v-show="!showImg(resultImgUrl)" />
                    </div>
                </el-col>

            </el-row>
        </div>
    </el-card>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router';
import userApi from "../../api/api";
import { onBeforeMount, reactive, ref } from "vue";

const route = useRoute();
const router = useRouter();
let detectId = ref();

let detection = reactive({
    fireNum: '',
    smokeNum: '',
    inputImgUrl: '',
    resultImgUrl: '',
    result: '',
})
let inputImgUrl = ref();
let resultImgUrl = ref();
const showImg = (data) => {
    if (data == undefined) {
        return false;
    } else {
        return true;
    }
}
onBeforeMount(async () => {
    if (null != route.query.detectId) {
        detectId.value = route.query.detectId;
    }
    if (null == route.query.detectId) {
        detectId.value = sessionStorage.getItem("detectId");
    }

    getDetect({ detectId: detectId.value });
})
const getDetect = async (data) => {
    const detectRes = await userApi.getDetectDetail(data);

    detection.fireNum = detectRes.data.fireNum;
    detection.smokeNum = detectRes.data.smokeNum;
    detection.inputImgUrl = detectRes.data.inputImgUrl;
    detection.resultImgUrl = detectRes.data.resultImgUrl;
    detection.result = detectRes.data.detectionStr
    inputImgUrl.value = detectRes.data.inputImgUrl;
    resultImgUrl.value = detectRes.data.resultImgUrl;

    console.log(detectRes);
}
</script>

<style scoped>
.imgDiv {
    border: 0.5px solid #c2c2c2;
    width: 80%;
    height: 30vh;
    margin-top: 30px;
    margin-left: 60px;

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

.resultImg {
    width: 97%;
    height: 97%;
    object-fit: contain;
}

.resultBlock {
    color: #3e3e3e;
    border: 0.5px solid #c2c2c2;
    padding: 5px;
    margin-top: 20px;
    height: 300px;
    line-height: 1.5;
    font-size: 15px;
    overflow: auto;
}
</style>