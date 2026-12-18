<script setup lang="ts">
import {computed, reactive, ref} from "vue";
import {useRoute, useRouter} from "vue-router";
import {ElMessage} from "element-plus";
import {selectDetail} from "@/api/homestay";
import {useCounterStore} from "@/stores/counter";

const route = useRoute()
const router = useRouter()
const store = useCounterStore()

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

//民宿id
const id = route.params.id
//查询条件（从列表页带过来）
const params = reactive<any>({
  checkInTime: (route.query.checkInTime as string) || tomorrow(),
  rooms: Number(route.query.rooms) || 1
})

const detail = ref<any>({})       //民宿信息
const roomTypes = ref<Array<any>>([]) //房型列表
const loading = ref<boolean>(false)
//标签数组
const tagList = computed<string[]>(() => {
  return detail.value.tag ? detail.value.tag.split(',') : []
})

//查询详情
const query = () => {
  loading.value = true
  selectDetail({id, checkInTime: params.checkInTime}).then((res: any) => {
    loading.value = false
    if (res.data.code == 200) {
      detail.value = res.data.data
      roomTypes.value = res.data.data.roomTypes
    } else {
      ElMessage.error(res.data.message)
    }
  }).catch(() => {
    loading.value = false
  })
}
query()

//禁止选择今天之前的日期
const disabledDate = (time: Date) => {
  return time.getTime() < Date.now() - 24 * 60 * 60 * 1000
}
//评分对应的评价
const getEvaluate = (score: number) => {
  if (score == 5) return '超级棒'
  if (score >= 4.9) return '很棒'
  if (score >= 4.8) return '棒'
  if (score >= 4.7) return '很好'
  return '还行'
}
//剩余房间数对应的展示文案
const getRemainText = (room: any) => {
  if (room.remain <= 0) return '今日已售罄'
  if (room.remain < params.rooms) return `剩余不足，仅剩${room.remain}间`
  if (room.remain <= 3) return `仅剩${room.remain}间`
  return `剩余${room.remain}间`
}
//剩余房间数对应的标签颜色
const getRemainType = (room: any) => {
  if (room.remain <= 0) return 'info'
  if (room.remain < params.rooms || room.remain <= 3) return 'danger'
  return 'success'
}
//是否可以预订：剩余房间数必须大于等于入住房间数
const canBook = (room: any) => room.remain > 0 && room.remain >= params.rooms

//预订（预约下单在阶段三实现）
const book = (room: any) => {
  ElMessage.success(`已选择「${room.name}」，${params.checkInTime} 入住 ${params.rooms} 间`)
}

//返回列表
const back = () => {
  router.push({path: '/home'})
}
//退出登录
const exit = () => {
  store.userInfo = {}
  ElMessage.success('已退出登录')
}
</script>

<template>
  <div class="detail">
    <el-container>
      <!-- 页眉 -->
      <el-header>
        <div class="center">
          <div class="logo" @click="back">
            <img src="../../assets/logo.png" width="200" height="50" alt="">
          </div>
          <div class="right">
            <el-button round size="small" @click="back">
              <el-icon><Back /></el-icon>
              <span style="padding-left: 4px">返回列表</span>
            </el-button>
            <div v-if="store.userInfo.id" style="margin-left: 16px">
              <el-dropdown>
                <span style="font-size: 14px">
                  尊敬的{{ store.userInfo.nickname }}用户
                  <el-icon><ArrowDown /></el-icon>
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click.native="exit">退出登录</el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </div>
            <el-button v-else text type="primary" style="margin-left: 12px" @click="router.push('/')">
              请登录
            </el-button>
          </div>
        </div>
      </el-header>

      <el-main v-loading="loading">
        <div class="main">
          <!-- 面包屑 -->
          <el-breadcrumb separator="/" style="margin: 15px 0">
            <el-breadcrumb-item :to="{path:'/home'}">民宿列表</el-breadcrumb-item>
            <el-breadcrumb-item>{{ detail.name }}</el-breadcrumb-item>
          </el-breadcrumb>

          <!-- 民宿基础信息 -->
          <el-card class="hero-card" shadow="never">
            <el-row :gutter="24">
              <el-col :span="11">
                <div class="hero-img" :style="`background-image:url('${detail.pic}')`"></div>
              </el-col>
              <el-col :span="13">
                <div class="hero-info">
                  <div style="display: flex;align-items: center;gap: 8px">
                    <span class="detail-name">{{ detail.name }}</span>
                    <el-rate :model-value="detail.starLevel" disabled></el-rate>
                    <el-tag type="warning" size="small">{{ detail.starLevel }}星级民宿</el-tag>
                  </div>
                  <div class="score-line">
                    <span class="evaluate">{{ getEvaluate(detail.score) }}</span>
                    <el-button type="primary" size="small">{{ detail.score }}分</el-button>
                  </div>
                  <div class="address">
                    <el-icon><LocationFilled /></el-icon>
                    <span>{{ detail.area }} · {{ detail.address }}</span>
                  </div>
                  <div style="margin: 12px 0">
                    <el-tag v-for="tag in tagList" :key="tag" type="warning" effect="plain"
                            size="small" class="tag">{{ tag }}
                    </el-tag>
                  </div>
                  <el-divider style="margin: 12px 0"></el-divider>
                  <div class="introduce">{{ detail.introduce }}</div>
                  <div class="tips">
                    <span><el-icon><CircleCheck /></el-icon> 免费停车</span>
                    <span><el-icon><CircleCheck /></el-icon> 24小时前台</span>
                    <span><el-icon><CircleCheck /></el-icon> 支持在线发票</span>
                  </div>
                </div>
              </el-col>
            </el-row>
          </el-card>

          <el-row :gutter="16" style="margin-top: 16px">
            <!-- 房型列表 -->
            <el-col :span="17">
              <el-card shadow="never">
                <template #header>
                  <div class="card-header">
                    <span class="card-title">选择房型</span>
                    <span class="card-sub">共 {{ roomTypes.length }} 种房型，价格为 {{ params.checkInTime }} 入住价</span>
                  </div>
                </template>

                <div v-for="room in roomTypes" :key="room.id" class="room-card">
                  <el-row :gutter="16">
                    <el-col :span="7">
                      <div class="room-img" :style="`background-image:url('${room.pic}')`"></div>
                    </el-col>
                    <el-col :span="11">
                      <div class="room-name">{{ room.name }}</div>
                      <div class="room-info">
                        <span><el-icon><Bed /></el-icon> {{ room.bed }}</span>
                        <span><el-icon><User /></el-icon> 可住 {{ room.people }} 人</span>
                        <span><el-icon><NoSmoking /></el-icon> {{ room.smoke == 0 ? '禁烟' : '可吸烟' }}</span>
                      </div>
                      <div style="margin-top: 6px">
                        <el-tag v-if="room.breakfast == 1" size="small" type="success" effect="plain">含双早</el-tag>
                        <el-tag size="small" type="info" effect="plain" style="margin-left: 6px">免费取消</el-tag>
                        <el-tag size="small" type="info" effect="plain" style="margin-left: 6px">在线付</el-tag>
                      </div>
                      <div class="remain" :class="{sold: room.remain <= 0}">
                        <el-tag :type="getRemainType(room)" size="small" effect="dark">
                          {{ getRemainText(room) }}
                        </el-tag>
                        <span v-if="room.remain > 0" class="remain-text">
                          该房型共 {{ room.rooms }} 间，今日可订 {{ room.remain }} 间
                        </span>
                        <span v-else class="remain-text">该房型今日房间已被订完，请选择其他房型或日期</span>
                      </div>
                    </el-col>
                    <el-col :span="6" class="room-price">
                      <div>
                        <span class="original">￥{{ room.originalPrice }}</span>
                        <span class="price">￥{{ room.presentPrice }}</span>
                        <span class="text">起</span>
                      </div>
                      <el-button v-if="canBook(room)" type="primary" @click="book(room)">预 订</el-button>
                      <el-button v-else-if="room.remain <= 0" disabled>已售罄</el-button>
                      <el-button v-else disabled>房量不足</el-button>
                    </el-col>
                  </el-row>
                </div>

                <el-empty v-if="roomTypes.length == 0" description="该民宿暂未上架房型"></el-empty>
              </el-card>
            </el-col>

            <!-- 右侧预订栏 -->
            <el-col :span="7">
              <el-card shadow="never" class="book-card">
                <div class="book-title">预订信息</div>
                <div class="book-item">
                  <label>入住日期</label>
                  <el-date-picker
                      v-model="params.checkInTime"
                      type="date"
                      placeholder="选择入住时间"
                      format="YYYY年MM月DD日"
                      value-format="YYYY-MM-DD"
                      :disabled-date="disabledDate"
                      style="width: 100%"
                      @change="query"
                  ></el-date-picker>
                </div>
                <div class="book-item">
                  <label>入住房间</label>
                  <el-input-number v-model="params.rooms" :min="1" :max="10"
                                   controls-position="right" style="width: 100%"
                                   @change="query"></el-input-number>
                </div>
                <el-divider></el-divider>
                <div class="book-row">
                  <span>入住</span><span>{{ params.checkInTime }}</span>
                </div>
                <div class="book-row">
                  <span>离店</span><span>次日 12:00 前</span>
                </div>
                <div class="book-row">
                  <span>房间数</span><span>{{ params.rooms }} 间</span>
                </div>
                <el-alert type="warning" :closable="false" show-icon
                          title="房间数量有限，预订从速" style="margin-top: 12px">
                </el-alert>
                <div class="service">
                  <div><el-icon color="#67c23a"><CircleCheck /></el-icon> 到店无房，赔付首晚房费</div>
                  <div><el-icon color="#67c23a"><CircleCheck /></el-icon> 入住前一天 18:00 前免费取消</div>
                  <div><el-icon color="#67c23a"><CircleCheck /></el-icon> 专业保洁，一客一换</div>
                </div>
              </el-card>
            </el-col>
          </el-row>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.detail, .el-container {
  height: 100%;
}

.el-header {
  height: 70px !important;
  background-color: white;
  padding: 10px 0;
  border-bottom: 1px solid #ebeef5;
}

.center {
  display: flex;
  justify-content: space-between;
  align-items: center;
  min-width: 1080px;
  max-width: 1180px;
  margin: 0 auto;
}

.logo {
  cursor: pointer;
}

.right {
  display: flex;
  align-items: center;
}

.el-main {
  padding: 0;
  background-color: #f5f7fa;
}

.main {
  max-width: 1180px;
  min-width: 1080px;
  margin: 0 auto;
  padding-bottom: 40px;
}

.hero-card {
  border: none;
}

.hero-img {
  width: 100%;
  height: 300px;
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  border-radius: 6px;
}

.hero-info {
  padding: 4px 0 0 6px;
}

.detail-name {
  font-size: 26px;
  font-weight: 700;
  color: #0f294d;
}

.score-line {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 12px;
}

.evaluate {
  font-size: 15px;
  color: #4978ce;
  font-weight: 600;
}

.address {
  display: flex;
  align-items: center;
  gap: 4px;
  margin-top: 10px;
  color: #666;
  font-size: 14px;
}

.tag {
  margin: 0 6px 6px 0;
}

.introduce {
  font-size: 13px;
  line-height: 22px;
  color: #666;
  text-align: justify;
}

.tips {
  display: flex;
  gap: 18px;
  margin-top: 12px;
  font-size: 13px;
  color: #67c23a;
}

.tips span {
  display: flex;
  align-items: center;
  gap: 3px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
}

.card-title {
  font-size: 18px;
  font-weight: 700;
  color: #0f294d;
}

.card-sub {
  font-size: 12px;
  color: #909399;
}

.room-card {
  padding: 16px 0;
  border-bottom: 1px dashed #ebeef5;
}

.room-card:last-child {
  border-bottom: none;
}

.room-img {
  width: 100%;
  height: 130px;
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  border-radius: 6px;
}

.room-name {
  font-size: 17px;
  font-weight: 700;
  color: #0f294d;
}

.room-info {
  display: flex;
  flex-wrap: wrap;
  gap: 14px;
  margin-top: 8px;
  font-size: 13px;
  color: #666;
}

.room-info span {
  display: flex;
  align-items: center;
  gap: 3px;
}

.remain {
  margin-top: 10px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.remain-text {
  font-size: 12px;
  color: #909399;
}

.remain.sold .remain-text {
  color: #f56c6c;
}

.room-price {
  text-align: right;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: flex-end;
  gap: 12px;
}

.original {
  font-size: 13px;
  color: #b0b3b8;
  text-decoration: line-through;
  margin-right: 4px;
}

.price {
  font-size: 24px;
  color: #287dfa;
  font-weight: 600;
}

.text {
  font-size: 13px;
  color: #0f294d;
  margin-left: 1px;
}

.book-title {
  font-size: 17px;
  font-weight: 700;
  color: #0f294d;
  margin-bottom: 14px;
}

.book-item {
  margin-bottom: 12px;
}

.book-item label {
  display: block;
  font-size: 13px;
  color: #8592a6;
  margin-bottom: 6px;
}

.book-row {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #0f294d;
  margin: 8px 0;
}

.book-row span:first-child {
  color: #8592a6;
}

.service {
  margin-top: 14px;
  font-size: 12px;
  color: #666;
  line-height: 24px;
}

.service div {
  display: flex;
  align-items: center;
  gap: 4px;
}
</style>
