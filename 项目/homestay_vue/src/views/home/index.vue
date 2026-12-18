<script setup lang="ts">
import {useCounterStore} from "@/stores/counter";
import {reactive, ref} from "vue";
import {selectList} from "@/api/homestay";
import {useRouter} from "vue-router";
const router = useRouter()
const store  = useCounterStore()
//把日期格式化为 YYYY-MM-DD
const formatDate = (date: Date) => {
  const y = date.getFullYear()
  const m = (date.getMonth() + 1).toString().padStart(2, '0')
  const d = date.getDate().toString().padStart(2, '0')
  return `${y}-${m}-${d}`
}
//默认入住日期：明天
const tomorrow = () => {
  const date = new Date()
  date.setDate(date.getDate() + 1)
  return formatDate(date)
}
const params = reactive<any>({
  pageNum: 1, //当前页
  pageSize: 5, //每页记录数
  destination:'济南', //目的地
  rooms:1, //入住房间数
  checkInTime: tomorrow(), //入住时间
  keyword:'', //关键字
})
//总记录数
const total = ref<number>(0)
//列表数据
const list = ref<Array<any>>([])
//查询方法
const query = ()=>{
    selectList(params).then((res:any)=>{
      if(res.data.code==200){
        //es6 ... 分离运算符
        list.value = [...list.value,...res.data.data.rows]
        console.log(list.value)
        total.value = res.data.data.total
      }
    })
}
query()
//退出登录
const exit = ()=>{
  console.log("aaa")
  //清空用户信息
   store.userInfo = {}
}
const disabledDate = (time:Date)=>{
  return time.getTime() < Date.now()
}
const loadMore = ()=>{
  if(list.value.length == total.value){
    return
  }
  params.pageNum++
  query()
}
//点击查询按钮：重置分页后重新查询
const search = ()=>{
  params.pageNum = 1
  list.value = []
  query()
}
//跳转到民宿详情页，并把当前查询条件带过去
const toDetail = (h:any)=>{
  router.push({
    path: '/detail/' + h.id,
    query: {
      checkInTime: params.checkInTime,
      rooms: params.rooms
    }
  })
}
const getEvaluate = (score:number)=>{
  if(score==5)
    return '超级棒'
  if(score==4.9)
    return '很棒'
  if(score==4.8)
    return '棒'
  if(score==4.7)
    return '很好'
  if(score<=4.6)
    return  '还行'
}

</script>

<template>
  <div class="home">
      <el-container>
         <el-header>
              <div class="center">
                  <div class="logo">
                    <img src="../../assets/logo.png" width="200" height="50" alt="">
                  </div>
                  <div class="right">
                     <el-button @click="router.push('/')" round size="small" v-if="!store.userInfo.id">
                       <el-icon  ><UserFilled /></el-icon>
                        <a style="padding-left: 4px">请登录</a>
                     </el-button>
                    <div v-else>
                     <el-dropdown style="margin-right: 10px" >
                        <span style="font-size: 14px">
                          尊敬的{{store.userInfo.nickname}}用户
                          <el-icon><ArrowDown /></el-icon>
                        </span>
                         <template #dropdown>
                            <el-dropdown-menu>
                              <el-dropdown-item @click.native="exit">退出登录</el-dropdown-item>
                            </el-dropdown-menu>
                         </template>
                     </el-dropdown>
                      <el-dropdown >
                        <span style="font-size: 14px">
                          我的订单
                          <el-icon><ArrowDown /></el-icon>
                        </span>
                        <template #dropdown>
                          <el-dropdown-menu>
                            <el-dropdown-item  >全部订单</el-dropdown-item>
                          </el-dropdown-menu>
                        </template>
                      </el-dropdown>
                    </div>
                  </div>
              </div>
            <div class="query">
                <el-form >
                    <el-row>
                        <el-col :span="6">
                          <label for="destination">目的地</label>
                          <input type="text" id="destination"
                                 v-model="params.destination"
                                 class="show-input" placeholder="城市"
                          >
                        </el-col>
                        <el-col :span="5">
                          <label >入住时间</label>
                          <el-date-picker
                            v-model="params.checkInTime"
                            type="date"
                            placeholder="选择入住时间"
                            format="MM月DD日"
                            value-format="YYYY-MM-DD"
                            :disabled-date="disabledDate"
                          ></el-date-picker>
                        </el-col>
                        <el-col :span="5">
                          <label >入住房间</label>
                          <el-collapse accordion>
                              <el-collapse-item>
                                <template #title>
                                  <span>{{params.rooms}}间</span>
                                </template>
                                <div style="display: flex;justify-content: space-around;margin-top: 10px">
                                  <span>房间数：</span>
                                  <el-input-number v-model="params.rooms"
                                                   controls-position="right"
                                                   size="small"
                                                   :min="1"
                                                   :max="10"
                                  ></el-input-number>
                                </div>
                              </el-collapse-item>
                          </el-collapse>
                        </el-col>
                        <el-col :span="7">
                          <label for="keyword">关键字</label>
                          <input type="text" v-model="params.keyword" class="show-input"
                            placeholder="标签、民宿名称或地表"
                          >
                        </el-col>
                        <el-col :span="1" class="search-btn" @click.native="search">
                          <el-icon><Search /></el-icon>
                        </el-col>
                    </el-row>
                </el-form>
            </div>
         </el-header>
         <el-main>
           <div class="main">
             <div style="min-width: 780px">
               <el-scrollbar height="calc( 100% - 10px )" @end-reached="loadMore">
                 <div v-for="h in list" :key="h.id">
                   <el-card class="box-card">
                     <el-row>
                       <el-col :span="16">
                         <el-row>
                           <el-col :span="10">
                             <div style="width: 192px;height: 172px">
                               <!--                                    `${属性}` 模板字符串  es6 拼接复杂的字符串    -->
                               <div class="img" :style="`background-image:url('${h.pic}')`"></div>
                             </div>
                           </el-col>
                           <el-col :span="14">
                             <div style="padding-left: 10px">
                               <!--                                   民宿名称  -->
                               <div>
                                 <span class="homestay-name" @click="toDetail(h)">{{h.name}}</span>
                               </div>
                               <!--                                  星级 与 地标   -->
                               <div style="display: flex;align-items: center;gap:6px;margin: 4px 0 2px">
                                 <el-rate class="rate" v-model="h.starLevel" disabled></el-rate>
                                 <span class="area">{{h.area}}</span>
                               </div>
                               <!--                                  标签  -->
                               <div>
                                 <el-tag v-for="tag in h.tag.split(',')" :key="tag"
                                         type="warning" size="small" class="tag"
                                 >
                                   {{ tag}}
                                 </el-tag>
                               </div>
                             </div>

                           </el-col>
                         </el-row>
                       </el-col>
                       <el-col :span="1">
                        <el-divider direction="vertical"></el-divider>
                       </el-col>
                       <el-col :span="7">
<!--                       评分 / 评价  -->
                          <div style="display: flex;justify-content: end">
                            <span class="evaluate">{{getEvaluate(h.score) }}</span>
                            <el-button type="primary" size="small">{{ h.score}}</el-button>
                          </div>
                          <div class="button-price">
                              <span class="price-info">
                                <span class="price">￥{{ h.price}}</span>
                                <span class="text">起</span>
                              </span>
                            <el-tag type="warning" size="small"  style="margin:5px 0"
                            >黄金贵宾价</el-tag>
                            <el-button type="primary" @click="toDetail(h)">查看详情</el-button>
                          </div>
                       </el-col>
                     </el-row>
                   </el-card>
                 </div>
<!--              当前所有数据都查询完之后 需要显示没有更多   -->
                 <div style="font-size: 20px;font-weight: 600;text-align: center" v-show="list.length===total">
                    无更多结果
                 </div>
               </el-scrollbar>
             </div>
             <div style="margin-left: 10px;width: 400px;height: 400px">
                <el-calendar></el-calendar>
             </div>
           </div>
         </el-main>
      </el-container>
  </div>

</template>

<style scoped>
  .home,.el-container{
    height: 100%;
  }
  /* 页眉-logo*/
  /* !important 强制 优先级最高*/
  .el-header{
    height: 150px !important;
    background-color: white;
    padding: 5px 0;
  }
  .center{
    display: flex;
    justify-content: space-between;
    align-items: center;
    min-width: 1080px;
    max-width: 1180px;
    margin: 0 auto;
  }
  /* 页眉-条件查询*/
  .query{
    min-width: 1080px;
    max-width: 1180px;
    margin: 0 auto;
  }
  .query .el-row .el-col{
    border:  1px solid #dadfe6;
    height: 58px;
    position: inherit;
    margin-top: 20px;
  }
  label{
    position: absolute;
    top: 8px;
    left: 12px;
    font-size: 14px;
    color:#8592a6;
  }
  /* 查询条件-输入框*/
  .show-input{
    height: 100%;
    /*内边距  上 左右 下*/
    padding: 28px 12px 0;
    width: 100%;
    border: none;
    /* 选中时的边框*/
    outline: none;
    border-bottom: 2px solid transparent;
    font-weight: 700;
    font-size: 16px;
    color: #0f294d !important;
    /* 文字溢出时： 显示省略符号代表被修剪得文本*/
    text-overflow: ellipsis;
    /* 设置 边框和内容边距 也视为内容一部分*/
    box-sizing: border-box;
    line-height: 22px;
    /*字符间距*/
    letter-spacing: 0;
    /* 文本：左对齐*/
    text-align: left;
  }
  /*条件  - 入住时间 */
  :deep(.el-date-editor.el-input){
    margin-top: 26px;
    width: 100%;
  }
  :deep(.el-date-editor .el-input__inner){
    border: none;
    height: 29px !important;
    color: black;
    font-weight: 600;
  }
  :deep(.el-date-editor .el-input__wrapper){
    /* 去除阴影*/
    box-shadow: none;
    border-bottom: 1px solid #dadfe6;
    border-radius: 0;
  }
  /* 条件-入住房间 */
  .el-collapse{
    margin-top: 26px;
    border-top: 0;
  }
  :deep(.el-collapse-item__header){
    min-height: 32px;
    height: 32px;
    box-sizing: border-box;
    padding:  0 10px;
  }
  :deep(.el-collapse-item__wrap){
    border:1px solid #dadfe6;
    border-top:0;
  }
 /*条件查询-查询按钮*/
  .search-btn{
    background-color: #409eff;
    color: white;
    font-size: 33px;
    padding: 7px;
    display: flex;
    justify-content: center;
    align-items: center;
  }
  /* 民宿列表*/
  .box-card{
    width: 770px;
    margin-bottom: 5px;
    box-shadow: 0 0 0 0;
  }
 /* 民宿列表-封面*/
  .img{
    width: 100%;
    height: 100%;
    /* 背景图片将仅显示一次 不会重复*/
    background-repeat: no-repeat;
    /*占满区域 比例不变（图片部分内容会缺失）*/
    background-size: cover;
  }
  .el-main{
    background-color: #f5f7fa;
    width: 100%;
  }
  .main{
    height: 100%;
    max-width: 1180px;
    min-width: 1080px;
    margin: 0 auto;
    display: flex;
  }
/* 民宿名称*/
  .homestay-name{
    font-weight: 600;
    font-size: 18px;
    color: #0f294d;
    line-height: 24px;
    margin-bottom: 8px;
    /* 鼠标滑入时变为小手*/
    cursor: pointer;
  }
  /*民宿列表-星级 */
  .rate{
    display: inline-block;
    padding-left: 0;
    height: 20px;
  }
  /*民宿列表-地标*/
  .area{
    font-size: 13px;
    color: #666;
  }
  /*民宿列表-标签*/
  .tag{
    margin: 5px 5px 0 0 ;
  }
  /* 民宿列表-分割线*/
  .el-divider--vertical{
    height: 11em;
  }
  /*  评分 - 评价*/
  .evaluate{
    font-size: 14px;
    color: #4978ce;
    line-height: 18px;
    font-weight: 600;
    padding-right: 10px;
  }
  .button-price{
    display: flex;
    flex-direction: column;
    align-items: flex-end;
    position: absolute;
    bottom: 0;
    right: 0;
  }
  .price{
    font-size: 24px;
    color:#287dfa;
    text-align: right;
    font-weight: 600;
  }
  .text{
    font-weight: 400;
    color:#0f294d;
    font-size: 14px;
    margin-left: 1px;
  }
</style>
