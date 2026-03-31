<template>
  <div id="userRegisterPage">
    <h2 class="title">AI 应用生成 - 用户注册</h2>
    <a-form :model="formState" name="basic" autocomplete="off" @finish="onFinish">
      <a-form-item name="userAccount" :rules="[{ required: true, message: '请输入账号' }]">
        <a-input v-model:value="formState.userAccount" placeholder="请输入账号" />
      </a-form-item>

      <a-form-item
        name="userPassword"
        :rules="[{ required: true, message: '请输入密码' }, { min: 8, message: '密码长度不能少于 8 位' }]"
      >
        <a-input-password v-model:value="formState.userPassword" placeholder="请输入密码" />
      </a-form-item>

      <a-form-item
        name="checkPassword"
        :rules="[
          { required: true, message: '请再次输入密码' },
          { min: 8, message: '密码长度不能少于 8 位' },
          { validator: validateConfirmPassword, trigger: 'change' }
        ]"
      >
        <a-input-password v-model:value="formState.checkPassword" placeholder="请再次输入密码" />
      </a-form-item>

      <div class="tips">
        已有账号
        <router-link to="/user/login">立即登录</router-link>
      </div>

      <a-form-item>
        <a-button type="primary" html-type="submit" style="width: 100%">注册</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>
<script lang="ts" setup>
import { reactive } from 'vue'
import { register } from '@/api/userController.ts'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import type { Rule } from 'ant-design-vue/es/form'

const formState = reactive<API.UserRegisterRequest & { checkPassword: string }>({
  userAccount: '',
  userPassword: '',
  checkPassword: ''
})

const router = useRouter()

/**
 * 验证确认密码
 */
const validateConfirmPassword = async (rule: Rule, value: string) => {
  if (value && value !== formState.userPassword) {
    throw new Error('两次输入的密码不一致')
  }
}

/**
 * 注册表单提交
 */
const onFinish = async (values: any) => {
  const registerData = {
    userAccount: formState.userAccount,
    userPassword: formState.userPassword,
    checkPassword: formState.checkPassword
  }
  const res = await register(registerData)
  if (res.data.code === 0 && res.data.data) {
    message.success('注册成功')
    await router.push({
      path: '/user/login',
      replace: true
    })
  } else {
    message.error('注册失败，' + res.data.message)
  }
}
</script>

<style scoped>
#userRegisterPage {
  max-width: 400px;
  margin: 50px auto;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.title {
  text-align: center;
  margin-bottom: 30px;
  color: #1890ff;
  font-size: 24px;
}

.tips {
  text-align: right;
  margin-bottom: 16px;
  font-size: 14px;
}

.tips a {
  color: #1890ff;
}
</style>
