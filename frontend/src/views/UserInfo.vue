<template>
  <div class="user-info-container">
    <h2>个人信息</h2>
    <el-card>
      <el-form ref="userForm" :model="userInfo" :rules="rules" label-position="top">
        <el-form-item label="用户ID" prop="id">
          <el-input v-model="userInfo.id" disabled />
        </el-form-item>
        <el-form-item label="昵称" prop="nickname">
          <el-input v-model="userInfo.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="userInfo.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="注册时间" prop="registerTime">
          <el-input v-model="userInfo.registerTime" disabled />
        </el-form-item>
        <el-form-item label="最后登录时间" prop="lastLoginTime">
          <el-input v-model="userInfo.lastLoginTime" disabled />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleUpdate" :loading="loading">保存修改</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'UserInfo',
  data() {
    return {
      userInfo: {
        id: null,
        nickname: '',
        gender: '',
        registerTime: '',
        lastLoginTime: ''
      },
      rules: {
        nickname: [
          { required: true, message: '请输入昵称', trigger: 'blur' }
        ],
        gender: [
          { required: true, message: '请选择性别', trigger: 'change' }
        ]
      },
      loading: false
    }
  },
  created() {
    this.loadUserInfo()
  },
  methods: {
    async loadUserInfo() {
      try {
        // 从本地存储获取用户信息
        const userInfoStr = localStorage.getItem('userInfo')
        if (userInfoStr) {
          this.userInfo = JSON.parse(userInfoStr)
        }
        
        // 从后端获取最新的用户信息
        const response = await this.$http.get('/player/info')
        if (response.success) {
          this.userInfo = response.data
          localStorage.setItem('userInfo', JSON.stringify(response.data))
        }
      } catch (error) {
        console.error('获取用户信息失败', error)
      }
    },
    async handleUpdate() {
      try {
        await this.$refs.userForm.validate()
        this.loading = true
        const response = await this.$http.put('/player/update', this.userInfo)
        if (response.success) {
          this.$message.success('修改成功')
          localStorage.setItem('userInfo', JSON.stringify(this.userInfo))
        }
      } catch (error) {
        console.error('修改失败', error)
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      this.loadUserInfo()
    }
  }
}
</script>

<style scoped>
.user-info-container {
  margin-bottom: 20px;
}
</style>