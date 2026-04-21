<template>
  <div id="userRegisterPage">
    <h2 class="title">鱼皮 AI 应用生成 - 用户注册</h2>
    <div class="desc">不写一行代码，生成完整应用</div>
    <a-form :model="formState" name="basic" autocomplete="off" @finish="handleSubmit">
      <a-form-item name="userAccount" :rules="[{ required: true, message: '请输入账号' }]">
        <a-input v-model:value="formState.userAccount" placeholder="请输入账号" />
      </a-form-item>
      <a-form-item
        name="userPassword"
        :rules="[
          { required: true, message: '请输入密码' },
          { min: 8, message: '密码不能小于 8 位' },
        ]"
      >
        <a-input-password v-model:value="formState.userPassword" placeholder="请输入密码" />
      </a-form-item>
      <a-form-item
        name="checkPassword"
        :rules="[
          { required: true, message: '请确认密码' },
          { min: 8, message: '密码不能小于 8 位' },
          { validator: validateCheckPassword },
        ]"
      >
        <a-input-password v-model:value="formState.checkPassword" placeholder="请确认密码" />
      </a-form-item>
      <div class="tips">
        已有账号？
        <RouterLink to="/user/login">去登录</RouterLink>
      </div>
      <a-form-item>
        <a-button type="primary" html-type="submit" style="width: 100%">注册</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { userRegister } from '@/api/userController.ts'
import { message } from 'ant-design-vue'
import { reactive } from 'vue'

const router = useRouter()

const formState = reactive<API.UserRegisterRequest>({
  userAccount: '',
  userPassword: '',
  checkPassword: '',
})

/**
 * 验证确认密码
 * @param rule
 * @param value
 * @param callback
 */
const validateCheckPassword = (rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (value && value !== formState.userPassword) {
    callback(new Error('两次输入密码不一致'))
  } else {
    callback()
  }
}

/**
 * 提交表单
 * @param values
 */
const handleSubmit = async (values: API.UserRegisterRequest) => {
  const res = await userRegister(values)
  // 注册成功，跳转到登录页面
  if (res.data.code === 0) {
    message.success('注册成功')
    router.push({
      path: '/user/login',
      replace: true,
    })
  } else {
    message.error('注册失败，' + res.data.message)
  }
}
</script>

<style scoped>
#userRegisterPage {
  --card-w: min(460px, 92vw);
  --content-w: min(360px, 82vw);
  --text-main: #f7fbff;
  --text-sub: rgba(239, 247, 255, 0.9);
  --line: rgba(237, 246, 255, 0.7);
  position: relative;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 42px 16px;
  overflow: hidden;
}

#userRegisterPage::before {
  content: '';
  position: fixed;
  inset: 0;
  z-index: 0;
  background:
    radial-gradient(circle at 15% 20%, rgba(255, 255, 255, 0.45), rgba(255, 255, 255, 0) 42%),
    radial-gradient(circle at 85% 12%, rgba(188, 228, 255, 0.55), rgba(188, 228, 255, 0) 45%),
    linear-gradient(145deg, #d9f1ff 0%, #bfe6ff 40%, #a8dbff 100%);
}

#userRegisterPage::after {
  content: '';
  position: absolute;
  left: 50%;
  top: 50%;
  z-index: 1;
  transform: translate(-50%, -50%);
  width: var(--card-w);
  height: clamp(460px, 68vh, 620px);
  border-radius: 22px;
  border: 1px solid rgba(255, 255, 255, 0.45);
  background: linear-gradient(
    135deg,
    rgba(255, 255, 255, 0.28),
    rgba(255, 255, 255, 0.12) 40%,
    rgba(176, 216, 255, 0.2) 100%
  );
  box-shadow:
    0 25px 55px rgba(73, 132, 175, 0.28),
    0 0 0 1px rgba(255, 255, 255, 0.14) inset;
  backdrop-filter: blur(12px);
  pointer-events: none;
}

.title {
  position: relative;
  z-index: 2;
  width: var(--content-w);
  text-align: center;
  margin: 0 0 8px;
  color: var(--text-main);
  font-size: 34px;
  font-weight: 700;
  letter-spacing: 0.3px;
  text-shadow: 0 3px 14px rgba(90, 144, 190, 0.25);
}

.desc {
  position: relative;
  z-index: 2;
  width: var(--content-w);
  text-align: center;
  color: var(--text-sub);
  margin-bottom: 20px;
  font-size: 14px;
}

.tips {
  position: relative;
  z-index: 2;
  width: var(--content-w);
  text-align: center;
  color: rgba(238, 245, 252, 0.96);
  font-size: 13px;
  margin-bottom: 12px;
}

.tips :deep(a) {
  color: #f5f8ff;
  text-decoration: none;
  margin-left: 4px;
  transition: opacity 0.2s ease, color 0.2s ease;
}

.tips :deep(a:hover) {
  opacity: 0.92;
  color: #ffffff;
}

:deep(.ant-form) {
  position: relative;
  z-index: 2;
  width: var(--content-w);
}

:deep(.ant-form-item) {
  margin-bottom: 16px;
}

:deep(.ant-input),
:deep(.ant-input-affix-wrapper) {
  background: rgba(255, 255, 255, 0.2);
  border: none;
  border-radius: 999px;
  padding: 0 14px;
  height: 42px;
  color: #f8fcff;
  box-shadow: 0 0 0 1px rgba(255, 255, 255, 0.3) inset;
  transition: box-shadow 0.2s ease, background 0.2s ease;
}

:deep(.ant-input::placeholder) {
  color: rgba(240, 247, 255, 0.86);
}

:deep(.ant-input-affix-wrapper input.ant-input) {
  background: transparent;
  color: var(--text-main);
  height: 40px;
}

:deep(.ant-input-affix-wrapper .ant-input-password-icon) {
  color: rgba(241, 248, 255, 0.9);
}

:deep(.ant-input-affix-wrapper) {
  padding-inline: 14px 10px;
}

:deep(.ant-input:hover),
:deep(.ant-input-affix-wrapper:hover) {
  background: rgba(255, 255, 255, 0.25);
  box-shadow: 0 0 0 1px rgba(255, 255, 255, 0.45) inset;
}

:deep(.ant-input:focus),
:deep(.ant-input-focused),
:deep(.ant-input-affix-wrapper-focused) {
  background: rgba(255, 255, 255, 0.26);
  box-shadow:
    0 0 0 1px rgba(255, 255, 255, 0.65) inset,
    0 0 0 3px rgba(193, 228, 255, 0.38);
}

:deep(.ant-btn-primary) {
  height: 44px;
  border: 0;
  border-radius: 999px;
  background: linear-gradient(90deg, #5eb7ff, #7ecbff);
  color: #ffffff;
  box-shadow: 0 10px 25px rgba(77, 156, 219, 0.4);
  font-weight: 700;
  letter-spacing: 0.4px;
  transition: all 0.2s ease;
}

:deep(.ant-btn-primary:hover),
:deep(.ant-btn-primary:focus) {
  background: linear-gradient(90deg, #54affb, #73c4fb);
  color: #ffffff;
  transform: translateY(-1px);
  box-shadow: 0 14px 28px rgba(77, 156, 219, 0.44);
}

:deep(.ant-form-item-explain-error) {
  color: #f96082;
}

:deep(.ant-form-item .ant-form-item-label > label) {
  color: rgba(238, 246, 255, 0.94);
}

@media (max-width: 768px) {
  #userRegisterPage {
    padding: 28px 12px;
  }

  #userRegisterPage::after {
    border-radius: 18px;
    width: min(460px, 94vw);
    height: clamp(440px, 76vh, 620px);
  }

  #userRegisterPage {
    --content-w: min(340px, 80vw);
  }

  .title {
    font-size: 28px;
  }
}
</style>
