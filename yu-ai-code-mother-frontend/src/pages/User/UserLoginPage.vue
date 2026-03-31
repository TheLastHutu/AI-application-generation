<template>
  <div id="userLoginPage">
    <h2 class="title">AI应用生成 - 用户登录</h2>
    <a-form :model="formState" name="basic" autocomplete="off" @finish="onFinish">
      <a-form-item name="userAccount" :rules="[{ required: true, message: '请输入账号' }]">
        <a-input v-model:value="formState.userAccount" placeholder="请输入账号" />
      </a-form-item>

      <a-form-item
        name="userPassword"
        :rules="[{ required: true, message: '请输入密码' }, { min: 8, message: '密码长度不能少于8位' }]"
      >
        <a-input-password v-model:value="formState.userPassword" />
      </a-form-item>

      <div class = "tips">
        没有账号
        <router-link to="/user/register">立即注册</router-link>
      </div>

      <a-form-item>
        <a-button type="primary" html-type="submit" style="width: 100%">登录</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>
<script lang="ts" setup>
import { reactive } from 'vue'
import { userLogin } from '@/api/userController.ts'
import { useLoginUserStore } from '@/stores/loginUser.ts'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'

const formState = reactive<API.UserLoginRequest>({
  userAccount: '',
  userPassword: '',
})

const router = useRouter()
const userLoginStore = useLoginUserStore();

/**
 * 登录表单提交
 */
const onFinish =  async (values: any) => {
  const res = await userLogin(values)
  if(res.data.code === 0 && res.data.data){
    await userLoginStore.fetchLoginUser()
    message.success('登录成功')
    await router.push({
      path: '/',
      replace: true,
    })
  }else{
    message.error("登录失败," + res.data.message)
  }
}
</script>
