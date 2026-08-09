    <template>
        <el-carousel :interval="4000" type="card" height="300px">
            <el-carousel-item v-for="item in carouselList" :key="item" @click="go(item.newsId)">
                <h3 :title="item.title">{{ item.title }}</h3>
                <img :src="item.img_url" class="img" alt="图片丢失了" :title="item.title" />
            </el-carousel-item>
        </el-carousel>

        <div class="article-container" 
             v-infinite-scroll="load" 
            :infinite-scroll-disabled="loading || noMore"
            infinite-scroll-immediate='false'>
            <div class="article-item" v-for="item in tableList" :key="item">
                <div class="article-item-block" @click="go(item.newsId)">
                    <div class="article-item-info">
                        <div class="title">{{ item.title }}</div>
                        <div class="authorName">@{{ item.userName }}</div>
                        <div class="info">{{ item.info }}</div>
                    </div>
                    <img :src="item.img_url" class="itemImg"></img>
                </div>
            </div>
        </div>
        <div v-show="noMore" class="wrapper">
            <span class="line"></span>
            <span> 没有更多新闻了 </span>
            <span class="line"></span>
        </div>
    </template>

<script setup>
import { onMounted, onBeforeMount, ref, reactive } from 'vue';
import userApi from "../../api/api";
const listData = ref([]);
const carouselList = ref([]);
const tableList = ref([]);
const offset = reactive({
    data: 10
})
let loading = false;
let noMore = false;

onMounted(() => {
    getMainNewsList();
});
const getMainNewsList = async () => {
    const res = await userApi.getMainNewsList();
    listData.value = res.data.data;
    carouselList.value = listData.value.slice(0, 4);
    tableList.value = listData.value.slice(4);
};

const load = async () => {
    if (loading || offset.data == 0) {
        return;
    }
    if (!noMore) {
        loading = true;
        const res = await userApi.loadMainNewsList(offset);
        tableList.value = tableList.value.concat(res.data.data);
        if (res.data.data.length < 10) {
            noMore = true;
        }
        offset.data += 10;
        loading = false;
    }
}

const go = (newsId) => {
    router.push({ path: "/news/reader", query: { newsId: newsId } });
};
</script>

<style scoped>
.el-carousel {
    margin-bottom: 40px;
}

.el-carousel__item {

    text-align: center;

}

.el-carousel__item--card {
    width: 40%;
    margin-left: 5%;
}

.img {
    width: 100%;
    height: inherit;
    object-fit: cover;
    /* aspect-ratio: 4 / 3; */
}

.el-carousel__item h3 {
    color: #ffffff;
    /* background-color: aqua; */
    background: linear-gradient(to top, #000000, #00000000);

    width: 85%;
    margin: 0;

    padding-top: 30px;
    padding-bottom: 40px;
    padding-left: 30px;
    padding-right: 70px;


    text-align: left;
    position: absolute;
    bottom: 0px;

    overflow: hidden;
    /* 隐藏溢出的内容 */
    white-space: nowrap;
    /* 使文本在一行内显示 */
    text-overflow: ellipsis;
    /* 使用省略号表示溢出的文本 */
}

/* .el-carousel__item:nth-child(2n) {
  background-color: #99a9bf;
}

.el-carousel__item:nth-child(2n + 1) {
  background-color: #d3dce6;
} */
.article-container {
    width: 90%;
    margin: auto;
}

.article-item {
    border-bottom: 1px solid #d1d1d1;
}

.article-item-block {
    display: flex;
    padding: 20px;
    justify-content: space-between;
}

.article-item :hover {
    background-color: rgb(235, 235, 235);
    cursor: pointer;
} 
.article-item-info {
    display: flex;
    flex-direction:column;
    justify-content: space-between;
    margin-left: 40px;
}
.title {
    display: flex;
    align-items: flex-end;
    font-size: 25px;
    font-family: 'Franklin Gothic Medium', 'Arial Narrow', Arial, sans-serif;
    font-weight: bolder;
}

.authorName {
    font-size: 14px;
    font-weight: lighter;
    margin-top: 5px;
    margin-bottom: 5px;
}

.info {
    font-size: 16px;
    margin-bottom: 20px;
    margin-right: 20px;

}

.itemImg {
    height: 120px;
    aspect-ratio: 4 / 3;
    object-fit: cover;
    padding-right: 40px;
}

.wrapper {
    margin: 100px;
    width: 1000px;
    height: 100px;
    line-height: 100px;
    text-align: center;
    background: #f2f2f2;
}

.line {
    display: inline-block;
    width: 400px;
    border-top: 1px dashed rgb(0, 0, 0);
    border-bottom: 1px dashed rgb(0, 0, 0);
    vertical-align: middle;
}
</style>