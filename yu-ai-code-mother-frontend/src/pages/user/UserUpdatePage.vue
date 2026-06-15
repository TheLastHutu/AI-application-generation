<template>
  <div id="userUpdatePage">
    <h2 class="title">个人中心</h2>
    <div class="desc">查看并更新你的账户信息</div>

    <div class="profile-card">
      <a-avatar :size="72" :src="loginUserStore.loginUser.userAvatar" class="avatar">
        {{ avatarText }}
      </a-avatar>

      <div class="profile-meta">
        <div class="meta-row">
          <span class="meta-label">账号</span>
          <span class="meta-value">{{ loginUserStore.loginUser.userAccount || '-' }}</span>
        </div>
        <div class="meta-row">
          <span class="meta-label">昵称</span>
          <span class="meta-value">{{ loginUserStore.loginUser.userName || '-' }}</span>
        </div>
        <div class="meta-row">
          <span class="meta-label">简介</span>
          <span class="meta-value">{{ loginUserStore.loginUser.userProfile || '-' }}</span>
        </div>
      </div>
    </div>

    <a-form :model="formState" layout="vertical" autocomplete="off" @finish="handleSubmit">
      <a-form-item label="昵称" name="userName">
        <a-input v-model:value="formState.userName" placeholder="请输入昵称" />
      </a-form-item>

      <a-form-item label="头像地址" name="userAvatar">
        <a-input v-model:value="formState.userAvatar" placeholder="请输入头像地址" />
      </a-form-item>

      <a-form-item label="个人简介" name="userProfile">
        <a-textarea
          v-model:value="formState.userProfile"
          :auto-size="{ minRows: 4, maxRows: 6 }"
          placeholder="请输入个人简介"
        />
      </a-form-item>

      <a-form-item>
        <a-button type="primary" html-type="submit" block>保存修改</a-button>
      </a-form-item>

      <a-form-item>
        <a-button block @click="goHome">返回主页</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import { updateUser } from '@/api/userController.ts'
import { useLoginUserStore } from '@/stores/loginUser.ts'

const router = useRouter()
const loginUserStore = useLoginUserStore()

const formState = reactive<API.UserUpdateRequest>({
  id: undefined,
  userName: '',
  userAvatar: '',
  userProfile: '',
})

const avatarText = computed(() => {
  const name = loginUserStore.loginUser.userName || loginUserStore.loginUser.userAccount || 'U'
  return name.slice(0, 1).toUpperCase()
})

const syncForm = () => {
  formState.id = loginUserStore.loginUser.id
  formState.userName = loginUserStore.loginUser.userName || ''
  formState.userAvatar = loginUserStore.loginUser.userAvatar || ''
  formState.userProfile = loginUserStore.loginUser.userProfile || ''
}

onMounted(async () => {
  if (!loginUserStore.loginUser.id) {
    await loginUserStore.fetchLoginUser()
  }
  if (!loginUserStore.loginUser.id) {
    message.warning('请先登录')
    await router.push('/user/login')
    return
  }
  syncForm()
})

const handleSubmit = async (values: API.UserUpdateRequest) => {
  const res = await updateUser({
    ...values,
    id: loginUserStore.loginUser.id,
  })
  if (res.data.code === 0) {
    message.success('更新成功')
    await loginUserStore.fetchLoginUser()
    syncForm()
  } else {
    message.error('更新失败：' + res.data.message)
  }
}

const goHome = async () => {
  await router.push('/')
}
</script>

<style scoped>
#userUpdatePage {
  --card-w: min(678px, 92vw);
  --content-w: min(508px, 84vw);
  --text-main: #111111;
  --text-sub: #111111;
  position: relative;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 42px 16px;
  overflow: hidden;
}

#userUpdatePage::before {
  content: '';
  position: fixed;
  inset: 0;
  z-index: 0;
  background:
    radial-gradient(circle at 15% 20%, rgba(255, 255, 255, 0.45), rgba(255, 255, 255, 0) 42%),
    radial-gradient(circle at 85% 12%, rgba(188, 228, 255, 0.55), rgba(188, 228, 255, 0) 45%),
    linear-gradient(145deg, #d9f1ff 0%, #bfe6ff 40%, #a8dbff 100%);
}

#userUpdatePage::after {
  content: '';
  position: absolute;
  left: 50%;
  top: 50%;
  z-index: 1;
  transform: translate(-50%, -50%);
  width: var(--card-w);
  min-height: 678px;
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

#userUpdatePage > * {
  position: relative;
  z-index: 2;
  width: var(--content-w);
}

.title {
  text-align: center;
  margin: 0 0 8px;
  color: var(--text-main);
  font-size: 34px;
  font-weight: 700;
  letter-spacing: 0.3px;
  text-shadow: 0 3px 14px rgba(90, 144, 190, 0.25);
}

.desc {
  text-align: center;
  color: var(--text-sub);
  margin-bottom: 20px;
  font-size: 14px;
}

.profile-card {
  display: flex;
  gap: 16px;
  align-items: center;
  margin-bottom: 18px;
  padding: 16px;
  border-radius: 18px;
  background: rgba(255, 255, 255, 0.16);
  box-shadow: 0 0 0 1px rgba(255, 255, 255, 0.18) inset;
  color: var(--text-main);
}

.avatar {
  flex: none;
  border: 2px solid rgba(255, 255, 255, 0.7);
  box-shadow: 0 8px 18px rgba(73, 132, 175, 0.2);
}

.profile-meta {
  flex: 1;
  min-width: 0;
}

.meta-row {
  display: flex;
  gap: 10px;
  margin-bottom: 8px;
  color: var(--text-main);
}

.meta-row:last-child {
  margin-bottom: 0;
}

.meta-label {
  width: 48px;
  flex: none;
  color: var(--text-main);
}

.meta-value {
  flex: 1;
  min-width: 0;
  word-break: break-all;
}

:deep(.ant-form) {
  position: relative;
  z-index: 2;
}

:deep(.ant-form-item) {
  margin-bottom: 16px;
}

:deep(.ant-form-item-label > label) {
  color: var(--text-main);
}

:deep(.ant-input),
:deep(.ant-input-affix-wrapper),
:deep(.ant-input-textarea-affix-wrapper) {
  background: rgba(255, 255, 255, 0.2);
  border: none;
  border-radius: 0;
  padding: 0 14px;
  height: 42px;
  color: var(--text-main);
  box-shadow: 0 0 0 1px rgba(255, 255, 255, 0.3) inset;
  transition: box-shadow 0.2s ease, background 0.2s ease;
}

:deep(.ant-input::placeholder),
:deep(.ant-input-textarea::placeholder) {
  color: rgba(17, 17, 17, 0.55);
}

:deep(.ant-input),
:deep(.ant-input-affix-wrapper input.ant-input),
:deep(.ant-input-textarea textarea.ant-input) {
  background: transparent;
  color: var(--text-main);
}

:deep(.ant-input-textarea) {
  border-radius: 0;
  padding: 10px 14px;
  min-height: 108px;
}

:deep(.ant-input:hover),
:deep(.ant-input-affix-wrapper:hover),
:deep(.ant-input-textarea-affix-wrapper:hover) {
  background: rgba(255, 255, 255, 0.25);
  box-shadow: 0 0 0 1px rgba(255, 255, 255, 0.45) inset;
}

:deep(.ant-input:focus),
:deep(.ant-input-focused),
:deep(.ant-input-affix-wrapper-focused),
:deep(.ant-input-textarea-affix-wrapper-focused) {
  background: rgba(255, 255, 255, 0.26);
  box-shadow:
    0 0 0 1px rgba(255, 255, 255, 0.65) inset,
    0 0 0 3px rgba(193, 228, 255, 0.38);
}

:deep(.ant-btn-primary) {
  height: 44px;
  border: 0;
  border-radius: 0;
  background: linear-gradient(90deg, #5eb7ff, #7ecbff);
  color: #111111;
  box-shadow: 0 10px 25px rgba(77, 156, 219, 0.4);
  font-weight: 700;
  letter-spacing: 0.4px;
  transition: all 0.2s ease;
}

:deep(.ant-btn-primary:hover),
:deep(.ant-btn-primary:focus) {
  background: linear-gradient(90deg, #54affb, #73c4fb);
  color: #111111;
  transform: translateY(-1px);
  box-shadow: 0 14px 28px rgba(77, 156, 219, 0.44);
}

@media (max-width: 768px) {
  #userUpdatePage {
    padding: 28px 12px;
  }

  #userUpdatePage::after {
    width: min(678px, 94vw);
    min-height: 746px;
    border-radius: 18px;
  }

  #userUpdatePage > * {
    --content-w: min(340px, 80vw);
  }

  .title {
    font-size: 28px;
  }

  .profile-card {
    flex-direction: column;
    text-align: center;
  }

  .meta-row {
    justify-content: center;
  }

  .meta-label {
    width: auto;
  }
}
</style>
