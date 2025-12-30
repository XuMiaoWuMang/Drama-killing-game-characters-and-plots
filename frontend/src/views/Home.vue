<template>
  <div class="home-container">
    <el-container>
      <el-header class="header">
        <div class="header-left">
          <h1>剧本杀管理系统</h1>
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info">
              <el-avatar :size="36" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" />
              <span>{{ userInfo.nickname }}</span>
              <el-icon class="el-icon--right"><arrow-down /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="$router.push('/user/info')">个人信息</el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-container>
        <el-aside class="aside" width="200px">
          <el-menu
            :default-active="activeMenu"
            class="el-menu-vertical-demo"
            background-color="#545c64"
            text-color="#fff"
            active-text-color="#ffd04b"
            router
          >
            <el-menu-item index="/scripts">
              <el-icon><document /></el-icon>
              <span>剧本管理</span>
            </el-menu-item>
            <el-menu-item index="/roles">
              <el-icon><user /></el-icon>
              <span>角色管理</span>
            </el-menu-item>
            <el-menu-item index="/game/sessions">
              <el-icon><video-play /></el-icon>
              <span>游戏会话</span>
            </el-menu-item>
            <el-menu-item index="/clues">
              <el-icon><help /></el-icon>
              <span>线索管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main class="main">
          <keep-alive>
            <div>
              <router-view />
            </div>
          </keep-alive>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
import { ArrowDown, Document, User, VideoPlay, Help } from '@element-plus/icons-vue'

export default {
  name: 'Home',
  components: {
    ArrowDown,
    Document,
    User,
    VideoPlay,
    Help
  },
  data() {
    return {
      userInfo: {
        nickname: ''
      }
    }
  },
  computed: {
    activeMenu() {
      return this.$route ? this.$route.path : '/scripts'
    }
  },
  mounted() {
    try {
      const info = localStorage.getItem('userInfo')
      if (info) {
        const parsedInfo = JSON.parse(info)
        this.userInfo = parsedInfo || { nickname: '' }
      }
    } catch (error) {
      console.error('解析用户信息失败', error)
      this.userInfo = { nickname: '' }
    }
  },
  methods: {
    handleLogout() {
      try {
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        if (this.$router) {
          this.$router.push('/login')
        }
        this.$message.success('退出登录成功')
      } catch (error) {
        console.error('退出登录失败', error)
        this.$message.error('退出登录失败')
      }
    }
  }
}
</script>

<style scoped>
.home-container {
  height: 100vh;
  overflow: auto;
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #e0e0e0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.header-left h1 {
  margin: 0;
  font-size: 20px;
  color: #303133;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.user-info span {
  margin: 0 8px;
}

.aside {
  background-color: #545c64;
}

.main {
  padding: 20px;
  background-color: #f5f7fa;
  overflow-y: auto;
}
</style>