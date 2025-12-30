<template>
  <div class="game-session-edit-container">
    <h2>编辑游戏会话</h2>
    <el-card>
      <el-form ref="sessionForm" :model="sessionForm" :rules="rules" label-position="top">
        <el-form-item label="会话ID" prop="id">
          <el-input v-model="sessionForm.id" disabled />
        </el-form-item>
        <el-form-item label="会话名称" prop="sessionName">
          <el-input v-model="sessionForm.sessionName" placeholder="请输入会话名称" />
        </el-form-item>
        <el-form-item label="剧本ID" prop="scriptId">
          <el-input v-model="sessionForm.scriptId" placeholder="请输入剧本ID" />
        </el-form-item>
        <el-form-item label="剧本名称" prop="scriptName">
          <el-input v-model="sessionForm.scriptName" placeholder="请输入剧本名称" />
        </el-form-item>
        <el-form-item label="玩家列表" prop="playerIds">
          <el-input v-model="sessionForm.playerIds" placeholder="请输入玩家ID列表，用逗号分隔" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="sessionForm.status" placeholder="请选择状态">
            <el-option label="未开始" value="未开始" />
            <el-option label="进行中" value="进行中" />
            <el-option label="已结束" value="已结束" />
          </el-select>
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
  name: 'GameSessionEdit',
  data() {
    return {
      sessionForm: {
        id: null,
        sessionName: '',
        scriptId: null,
        scriptName: '',
        playerIds: '',
        status: ''
      },
      rules: {
        sessionName: [
          { required: true, message: '请输入会话名称', trigger: 'blur' }
        ],
        scriptId: [
          { required: true, message: '请输入剧本ID', trigger: 'blur' }
        ],
        scriptName: [
          { required: true, message: '请输入剧本名称', trigger: 'blur' }
        ],
        playerIds: [
          { required: true, message: '请输入玩家ID列表', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      },
      loading: false,
      cancelTokenSource: null
    }
  },
  created() {
    const id = this.$route.params.id
    if (id) {
      this.loadSessionDetail(id)
    }
  },
  beforeUnmount() {
    // 组件销毁时取消未完成的请求
    if (this.cancelTokenSource) {
      this.cancelTokenSource.cancel('组件已销毁')
    }
  },
  methods: {
    async loadSessionDetail(id) {
      try {
        this.loading = true
        // 创建新的cancelTokenSource
        this.cancelTokenSource = this.$http.CancelToken.source()
        const response = await this.$http.get(`/game/session/get?id=${id}`, {
          cancelToken: this.cancelTokenSource.token
        })
        if (response && response.success) {
          this.sessionForm = response.data
        } else {
          console.error('获取游戏会话详情失败响应:', response)
          this.$message.error('获取游戏会话详情失败')
        }
      } catch (error) {
        if (this.$http.isCancel(error)) {
          console.log('请求已取消:', error.message)
        } else {
          console.error('获取游戏会话详情失败', error)
          this.$message.error('获取游戏会话详情失败')
        }
      } finally {
        this.loading = false
      }
    },
    async handleUpdate() {
      try {
        await this.$refs.sessionForm.validate()
        this.loading = true
        const response = await this.$http.post('/game/session/update', this.sessionForm)
        if (response && response.success) {
          this.$message.success('更新成功')
          this.$router.push('/game/sessions')
        } else {
          console.error('更新游戏会话失败响应:', response)
          this.$message.error('更新失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        console.error('更新游戏会话失败', error)
        this.$message.error('更新失败')
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      this.$router.push('/game/sessions')
    }
  }
}
</script>

<style scoped>
.game-session-edit-container {
  margin-bottom: 20px;
}
</style>