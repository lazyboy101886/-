<!-- js脚本  -->
<script setup lang="ts">
import {reactive, ref} from "vue";
import type { FormInstance,FormRules } from  'element-plus'
import type {EmailUser} from "@/api/user/type/user";
import {ElMessage} from "element-plus"
import {emailLogin, getEmailCode} from "@/api/user";
import {useCounterStore} from "@/stores/counter";
import {useRouter} from "vue-router";
//获取路由对象
const router = useRouter();
//获取仓库实例
const store = useCounterStore()

// alt + enter 自动导入
const activeName = ref<string>('email')
// ref 封装的属性 在js中需要通过 属性名.value 来获取值或修改值

//邮箱登录的表单对象 用于调用自带的验证 以及 重置 函数
const formRef = ref<FormInstance>()

//邮箱登录表单的数据对象
const emailForm = reactive<EmailUser>({
  email: '',
  code: '',
  uuid: ''
})
//邮箱登录的验证规则
const emailRules = reactive<FormRules>({
  email:[
    // required 必填项 true 必填 否则非必填
      //message 提示信息
      //trigger 触发方式 blur 失去焦点时 触发
    {required:true ,message:'请输入邮箱号',trigger:'blur'},
    {type:'email' , message: '请输入正确的邮箱号' , trigger:'blur'}
  ],
  code:[
    { required:true ,message:'请输入验证码',trigger:'blur'},
  ]
})
//协议勾选
const flag = ref<boolean>(false)

// 登录
const emailLoginForm = ()=>{
  //validate 验证数据格式是否正确
  //valid 验证结果 true 正确 false 验证失败
   formRef.value?.validate((valid:boolean)=>{
      if(valid){
          if(!flag.value){
              ElMessage.warning("请阅读并勾选协议！")
              return
          }
          emailLogin(emailForm).then((res:any)=>{
            if(res.data.code==200){
              ElMessage.success("登录成功")
              //存储用户信息到pinia中
              //store.userInfo.id = res.data.data.id
              // .....
              Object.assign(store.userInfo, res.data.data)
              //跳转到主页
              router.push('/home')
            }else{
              ElMessage.error(res.data.message)
            }
          })
      }
   })
}
/**************************验证码************************/
const codeInfo  = reactive<any>({
   flag: false, //是否正在倒计时
   num: 10 ,// 倒计时周期
   fun:{}, //倒计时的轮询函数
   text: '获取验证码'
})
//倒计时函数
const countNum = ()=>{
    //改为正在倒计时
    codeInfo.flag = true
    //setInterval 轮询函数     每次执行的操作，多少毫秒执行一次
    codeInfo.fun = setInterval(()=>{
          //判断倒计时是否结束
         if(codeInfo.num <=0 ){
           codeInfo.flag = false
           codeInfo.num = 10
           codeInfo.text = '重获验证码'
           clearInterval(codeInfo.fun)
           return
         }
         codeInfo.num --
    },1000)
}
//获取验证码
const getCode = ()=>{
  //1.验证邮箱格式是否正确

  //validateField 表单验证某一个属性
  formRef.value?.validateField('email',(valid:boolean)=>{
      if(valid){
        //2.判断是否正在倒计时  是 直接返回
        if(codeInfo.flag){
          return
        }
         //3.倒计时
         countNum()
         //4.调用后台获取验证码的接口
         getEmailCode(emailForm.email).then(res=>{
           //res 返回的响应信息
           //res.data 获取后台返回的响应数据
           emailForm.uuid = res.data.data
         })
      }
  })
}

</script>

<!--  标签内容  -->
<template>
    <div class="container">
        <header>
           <div class="logo">
             <img src="../../assets/logo.png"  id="img" alt="">
           </div>
           <div class="home">
             <el-icon><HomeFilled /></el-icon>
             <span>首页</span>
           </div>
        </header>
        <main>
<!--        登录表单的卡片  -->
          <el-card>
              <el-tabs v-model="activeName" >
                  <el-tab-pane name="username">
                     <template #label>
                        <span class="tab-label">账号密码登录</span>
                     </template>
                  </el-tab-pane>
                  <el-tab-pane name="email">
                    <template #label>
                      <span class="tab-label">邮箱登录</span>
                    </template>
                  </el-tab-pane>
              </el-tabs>
<!--
    v-show  vue指令 当后面值为真值时 元素显示  为假值时 元素会增加一个样式 display:none 隐藏元素
     v-if   值 同上  但是 v-if隐藏时 直接不渲染元素
     -->
              <div v-show="activeName === 'username'">
                <h2>账号密码登录👍</h2>
              </div>
<!--      : v-on的语法糖 单项绑定 能把上面定义好的属性的值 直接赋值给标签属性       -->
              <el-form v-if="activeName === 'email'"
                       :model="emailForm"
                       :rules="emailRules"
                       ref="formRef">
                  <el-form-item prop="email">
                      <el-input v-model="emailForm.email" placeholder="请输入邮箱账号"
                      size="large"></el-input>
                  </el-form-item>
                  <el-form-item prop="code">
                  <el-input v-model="emailForm.code" placeholder="请输入验证码"
                            size="large">
<!--                 增加输入框里面 获取验证码的 按钮   -->
                    <template #suffix>
                        <el-button link @click="getCode">
                          {{ codeInfo.flag?codeInfo.num:codeInfo.text }}
                        </el-button>
                    </template>
                  </el-input>
                 </el-form-item>
                 <el-form-item>
<!--                                                            onclick   v-on:事件 @事件      -->
                   <el-button size="large" type="primary" class="login-btn" @click="emailLoginForm" >登 录</el-button>
                 </el-form-item>
              </el-form>
              <div class="agreement">
                 <el-checkbox v-model="flag"></el-checkbox>
                 <span>
                   阅读并同意ET民宿的<a href="#">用户协议</a>和
                   <a href="#">个人信息保护政策</a>
                 </span>
              </div>
              <div class="btns">
<!--             ctrl + d 复制本行内容到下一行   -->
                <a href="#">忘记密码</a>
                <a href="#">免费注册</a>
              </div>
          </el-card>
        </main>
    </div>
</template>

<!-- 样式 -->
<style scoped>
   /*外层容器*/
  .container{
    height: 100%;
    /* 开启弹性布局  默认从左往右排列*/
    display: flex;
    /* 设置从上往下排列 */
    flex-direction: column;
  }
   /* 页眉 */
   header{
     height: 90px;
         /* 上下 左右*/
     padding: 0 140px;
     /* 从左往右排列 */
     display: flex;
     /*两端对齐 */
     justify-content: space-between;
     /* 交叉轴居中 */
     align-items: center;
   }
   .logo img{
      height: 50px;
   }
   .home {
     font-size: 20px;
     display: flex;
     align-items: center;
     color: #66B1FF;
     /* 设置鼠标滑入时 变为小手*/
     cursor: pointer;
   }
   .home span{
     font-size: 15px;
   }
   /* 主体 */
   main{
     /* 占满容器剩余部分 */
     flex:1;
     /* 设置背景图*/
     background: url("../../assets/bg.jpg") no-repeat;
     /* 设置背景大小 */
     background-size: cover;
   }
   .el-card{
     width: 350px;
     /* 右浮动*/
     float: right;
     /* 外边距*/
     margin-top: 7%;
     margin-right: 15%;
   }
   .tab-label{
     font-size: 18px;
     /*设置粗体*/
     font-weight: 600;
   }
   /* 登录按钮 */
   .login-btn{
     width: 100%;
      /* 背景色 */
     background-color: #E6A23C;
     /* 边框颜色 */
     border-color: #E6A23C;
   }
   :deep(.el-card__body){
     padding: 30px;
   }
   .el-form{
     margin-top: 20px;
   }
/*  协议 */
   .agreement{
     display: flex;
     align-items: center;
     /* 设置项目之间的间距*/
     gap:2px;
   }
   .agreement span{
     font-size: 12px;
     color:  #999;
     font-family: sans-serif;
   }
   .agreement a{
     color: #46B6EC;
     font-size: 12px;
     /* 去除下划线*/
     text-decoration: none;
   }
   :deep(.el-checkbox__inner){
     /* 设置圆角 当值过大时 会变成圆*/
     border-radius: 50%;
   }
   .btns{
     display: flex;
     justify-content: space-between;
     align-items: center;
     margin-top: 10px;
   }
   .btns a{
     color: #46B6EC;
     font-size: 14px;
     text-decoration: none;
   }
</style>
