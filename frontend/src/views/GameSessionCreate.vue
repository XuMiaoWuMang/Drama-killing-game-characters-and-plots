<template>
  <div class="game-session-create-container">
    <h2>创建游戏会话</h2>
    <el-card>
      <el-form ref="sessionForm" :model="sessionForm" :rules="rules" label-position="top">
        <el-form-item label="剧本ID" prop="script_id">
          <el-input v-model="sessionForm.script_id" placeholder="请输入剧本ID" />
        </el-form-item>
        <el-form-item label="主持人ID" prop="host_id">
          <el-input v-model="sessionForm.host_id" placeholder="请输入主持人ID" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleCreate" :loading="loading">创建</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'GameSessionCreate',
  data() {
    return {
      sessionForm: {
        script_id: null,
        host_id: null
      },
      rules: {
        script_id: [
          { required: true, message: '请输入剧本ID', trigger: 'blur' }
        ],
        host_id: [
          { required: true, message: '请输入主持人ID', trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    async handleCreate() {
      try {
        if (!this.$refs || !this.$refs.sessionForm) {
          console.error('表单引用不存在')
          this.$message.error('表单引用不存在')
          return
        }
        
        await this.$refs.sessionForm.validate()
        this.loading = true
        
        const formData = {
          script_id: this.sessionForm.script_id,
          host_id: this.sessionForm.host_id
        }
        
        const response = await this.$http.post('/game/session/create', formData)
        console.log('创建游戏会话响应:', response)
        if (response && response.success) {
          this.$message.success('创建成功')
          if (this.$router) {
            this.$router.push('/game/sessions')
          }
        } else {
          this.$message.error('创建失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        console.error('创建失败', error)
        this.$message.error('创建失败: ' + (error?.message || '网络错误'))
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      if (this.$router) {
        this.$router.push('/game/sessions')
      }
    }
  }
}
</script>

<style scoped>
.game-session-create-container {
  margin-bottom: 20px;
}
</style>