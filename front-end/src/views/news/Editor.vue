<template>
    <div>
        <el-card>
            <template #header>
                <el-page-header @click="router.push('/news/list')">
                    <template #content>
                        <span>发布</span>
                    </template>
                </el-page-header>
            </template>

            <div class="container-content">
                <el-form :model="news" :rules="rules" ref="ruleFormRef">
                    <el-form-item label="标题" prop="title">
                        <el-input v-model="news.title"></el-input>
                    </el-form-item>

                    <el-form-item label="简介" prop="info">
                        <el-input v-model="news.info"></el-input>
                    </el-form-item>

                    <el-form-item label="封面">
                        <el-upload class="img_uploader" action="" :show-file-list="false" :on-exceed="handleExceed" :on-change="changeFile">
                            <img v-if="imageUrl" class="img" :src="imageUrl" />
                            <el-icon v-else class="img_uploader-icon">
                                <Plus />
                            </el-icon>
                        </el-upload>
                    </el-form-item>

                    <div style="border: 1px solid #ccc; margin-top: 10px;margin-bottom: 10px">
                        <Toolbar :editor="editorRef" :defaultConfig="toolbarConfig"
                            style="border-bottom: 1px solid #ccc" />
                        <Editor :defaultConfig="editorConfig" v-model="news.content"
                            style="height: 300px; overflow-y: hidden" @onCreated="handleCreated" @customPaste="customPaste" />
                    </div>


                    <el-button v-if=isDraft&&isNew @click="savePublish">发布</el-button>
                    <el-button v-else-if=isDraft&&!isNew @click="updateNewsInfo(publish)">发布</el-button>
                    <el-button v-else disabled>已发布</el-button>

                    <el-button v-if=isNew @click="saveNewsInfo">保存为草稿</el-button>
                    <el-button v-else @click="updateNewsInfo(!publish)">保存修改</el-button>

                </el-form>
            </div>
        </el-card>
    </div>
</template>

<script setup>
import '@wangeditor/editor/dist/css/style.css';
import { onBeforeMount, onBeforeUnmount, ref, reactive, shallowRef } from 'vue';
import { Editor, Toolbar } from '@wangeditor/editor-for-vue';
import userApi from "../../api/api";
import { useRouter, useRoute } from 'vue-router';
import { UploadFilled, Plus } from '@element-plus/icons-vue'
import { ElMessage } from "element-plus";

const router = useRouter();
const route = useRoute();

const news = reactive({
    newsId: '',
    title: '',
    info: '',
    img_url: '',
    content: '',
    status:0,
    attachment_url: '',
    authorId: ''
})
let isNew = true;
let isDraft = true;
let publish = true;



//----------------------- 组件生命周期----------------------- 
onBeforeMount(async () => {
    if (null != route.query.userId) {
        news.authorId = route.query.userId;
        sessionStorage.setItem("userId", route.query.userId);
    }
    if (null == route.query.userId) {
        news.authorId = sessionStorage.getItem("userId");
    }
    if (null != route.query.newsId) {
        news.newsId = route.query.newsId;
    }

    const res = await userApi.getNewsDetail({ newsId: news.newsId });

    if (res.data.data[0].newsId != '') {
        isNew = false;
    }
    if (res.data.data[0].status != 0) {
        isDraft = false;
        news.status = res.data.data[0].status;
    }

    setTimeout(() => {
        news.title = res.data.data[0].title;
        news.info = res.data.data[0].info;
        imageUrl.value = res.data.data[0].img_url;
        console.log(res.data.data[0].img_url);
        news.content = res.data.data[0].content;
    }, 150);
})

// 组件销毁时，也及时销毁编辑器，重要！
onBeforeUnmount(() => {
    const editor = editorRef.value;
    if (editor == null) return;

    editor.destroy();
});
//------------------------------------------------------------- 



//-----------------------封面图片上传----------------------------
const imageUrl = ref('')

const imgFormData = new FormData()
const changeFile = (file) => {
  imgFormData.set('file', file.raw);
  let reader = new FileReader();   //读文件的对象 FileReader
  // readAsDataURL file 将文件读取为 DataURL
  reader.readAsDataURL(file.raw)
  reader.onload = (e) => {
    // 读取文件内容
    imageUrl.value = e.target.result;
  }
}

const handleExceed = (files) => {
  upload.value.clearFiles()
  nextTick(() => {
    upload.value.handleStart(files[0])
  })
}



//----------------------富文本编辑器--------------------------- 
// 编辑器实例，必须用 shallowRef，重要！
const editorRef = shallowRef();
const toolbarConfig = {
    toolbarKeys: [
        'headerSelect',
        'bold',
        "underline", // 下划线
        "italic", // 斜体
        'through',
        '|',
        'color',
        'bgColor',
        'fontSize',
        'fontFamily',
        '|',
        'bulletedList',
        'numberedList',
        'indent',
        'delIndent',
        {
            key: 'group-justify',
            title: '对齐',
            menuKeys: ['justifyLeft',
                'justifyCenter',
                'justifyRight',
                'justifyJustify']
        },
        'divider',
        '|',
        {
            key: 'group-link',
            title: '链接',
            menuKeys: ['insertLink',
                'editLink',
                'unLink',
                'viewLink']
        },
        {
            key: 'group-table',
            title: '表格',
            menuKeys: ['insertTable',
                'deleteTable',
                'insertTableRow',
                'deleteTableRow',
                'insertTableCol',
                'deleteTableCol',
                'tableHeader',
                'tableFullWidth']
        },
        '|',

        // 'code',
        // 'codeBlock', 
        // 'blockquote',
        '|',
        'redo',
        'undo',
        'clearStyle',
        '|',
        'fullScreen'
    ]
};
const editorConfig = { placeholder: '请输入内容...' };



// 编辑器回调函数
const handleCreated = (editor) => {
    console.log('created', editor);
    editorRef.value = editor; // 记录 editor 实例，重要！
};

const customPaste = (editor, event, callback) => {
    console.log('ClipboardEvent 粘贴事件对象', event);

    // 自定义插入内容
    // editor.insertText('xxx');

    // 返回值（注意，vue 事件的返回值，不能用 return）
    // callback(false); // 返回 false ，阻止默认粘贴行为
    callback(true) // 返回 true ，继续默认的粘贴行为
};

//----------------------按钮--------------------------- 
const saveNewsInfo = async () => {
    if (news.title==''||news.title==null) {
        ElMessage.error("请输入文章标题");
        return;
      }
      if (news.info==''||news.info==null) {
        ElMessage.error("请输入文章简介");
        return;
      }
    if (imageUrl.value=='' && !imgFormData.has('file')) {
        ElMessage.error("请上传封面图片");
        return;
      }
      if (news.content==''||news.content=="<p><br></p>") {
        ElMessage.error("请输入文章内容");
        return;
      }

    const res = await userApi.saveNewsInfo(news);
    news.newsId = res.data.newsId;
    const imgUploadRes = await userApi.imgUpload(imgFormData);
    news.img_url = imgUploadRes.data.http;
    const saveImgUrlRes = await userApi.saveImgUrl(news);

    if (res.data != null) {
        if (res.data) {
            if (res.data.data == 1 && saveImgUrlRes.data.data == 1) {
                ElMessage.info("新闻保存成功");
                router.push("/news/list");
            } else {
                ElMessage.error("新闻保存失败");
            }
        } else {
            ElMessage.error("新闻保存失败");
        }
    } else {
        ElMessage.error("服务器内部错误");
    }
}
 
const updateNewsInfo = async (publish) => {
    if (news.title==''||news.title==null) {
        ElMessage.error("请输入文章标题");
        return;
      }
      if (news.info==''||news.info==null) {
        ElMessage.error("请输入文章简介");
        return;
      }
      if (news.content==''||news.content=="<p><br></p>") {
        ElMessage.error("请输入文章内容");
        return;
      }
    if(publish){
        news.status=1;
    }
    console.log(news);
   
    const res = await userApi.updateNewsInfo(news);
    console.log(res);

    if (imgFormData.has('file')){
        const imgUploadRes = await userApi.imgUpload(imgFormData);
        news.img_url = imgUploadRes.data.http;
        console.log(news.img_url);
        const saveImgUrlRes = await userApi.saveImgUrl(news);
        // console.log(saveImgUrlRes);
    }
    if(publish){
       location.reload();
    }
}

const savePublish = async () => {
    if (news.title=='') {
        ElMessage.error("请输入文章标题");
        return;
      }
      if (news.info=='') {
        ElMessage.error("请输入文章简介");
        return;
      }
    if (!imgFormData.has('file')) {
        ElMessage.error("请上传封面图片");
        return;
      }
      if (news.content==''||news.content=="<p><br></p>") {
        ElMessage.error("请输入文章内容");
        return;
      }

    news.status=1;
    const res = await userApi.saveNewsInfo(news);
    console.log(res);
    console.log(res.data.newsId);
    news.newsId = res.data.newsId;

    const imgUploadRes = await userApi.imgUpload(imgFormData);
    news.img_url = imgUploadRes.data.http;
    const saveImgUrlRes = await userApi.saveImgUrl(news);
    // console.log(saveImgUrlRes);

    if (res.data != null) {
        if (res.data) {
            if (res.data.data == 1 && saveImgUrlRes.data.data == 1) {
                ElMessage.info("新闻保存并发布成功");
                router.push("/news/list");
                // router.push({path:'/news/editor',query:{newsId :news.newsId }});
            } else {
                ElMessage.error("新闻保存失败");
            }
        } else {
            ElMessage.error("新闻保存失败");
        }
    } else {
        ElMessage.error("服务器内部错误");
    }
}


</script>
<style scoped>
/*container*/
.container {

    /* width: 768px;
    max-width: 100%;
    min-height: 480px; */
}

.container-header {}

::v-deep .el-page-header {
    margin: 5px;
    display: flex;
}

::v-deep .el-page-header__main {
    margin-top: 0;
}

.headerTitle {
    display: flex;
}

.img_uploader {
    width: 300px;
    height: 178px;

    border-radius: 6px;
    border-style:solid;
    border-color: #b2b5b9;
    border-width:1px;

    cursor: pointer;
    position: relative;
    overflow: hidden;

}
.img_uploader :hover {
    border-color: #474747;
}
.img_uploader .img {
    width: 300px;
    height: 178px;
    display: block;
    object-fit: cover;
}

.el-icon.img_uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 300px;
    height: 178px;
    text-align: center;

}

.el-input {
    
}
</style>