<template>
  <div class="game-session-detail-container">
    <h2>游戏会话详情</h2>
    <el-card>
      <el-form ref="sessionForm" :model="sessionInfo" label-position="top">
        <el-form-item label="会话ID" prop="session_id">
          <el-input v-model="sessionInfo.session_id" disabled />
        </el-form-item>
        <el-form-item label="剧本ID" prop="script_id">
          <el-input v-model="sessionInfo.script_id" disabled />
        </el-form-item>
        <el-form-item label="主持人ID" prop="host_id">
          <el-input v-model="sessionInfo.host_id" disabled />
        </el-form-item>
        <el-form-item label="开始时间" prop="start_time">
          <el-input v-model="sessionInfo.start_time" disabled />
        </el-form-item>
        <el-form-item label="结束时间" prop="end_time">
          <el-input v-model="sessionInfo.end_time" disabled />
        </el-form-item>
        <el-form-item label="当前轮次" prop="current_round">
          <el-input v-model="sessionInfo.current_round" disabled />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-input v-model="sessionInfo.status" disabled />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleBack">返回列表</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'GameSessionDetail',
  data() {
    return {
      sessionInfo: {
        session_id: null,
        script_id: null,
        host_id: null,
        start_time: '',
        end_time: '',
        status: '',
        current_round: null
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
    // 取消未完成的请求
    if (this.cancelTokenSource) {
      this.cancelTokenSource.cancel('组件已销毁');
    }
  },
  methods: {
    async loadSessionDetail(id) {
      try {
        this.loading = true
        console.log('请求游戏会话详情，ID:', id)
        // 创建新的cancel token源
        this.cancelTokenSource = this.$http.CancelToken.source();
        const response = await this.$http.get(`/game/session/get?id=${id}`, {
          cancelToken: this.cancelTokenSource.token
        })
        console.log('获取到的游戏会话详情响应:', response)
        // 检查响应是否成功
        if (response && response.success && response.data) {
          // 将BaseResponse的data部分赋值给sessionInfo
          this.sessionInfo = response.data
          console.log('设置后的sessionInfo:', this.sessionInfo)
        } else {
          console.error('响应数据格式错误:', response)
          this.$message.error('获取游戏会话详情失败: 数据格式错误')
        }
      } catch (error) {
        console.error('获取游戏会话详情失败', error)
        this.$message.error('获取游戏会话详情失败: ' + (error.message || '未知错误'))
      } finally {
        this.loading = false
        console.log('加载完成，loading:', this.loading)
      }
    },
    handleBack() {
      this.$router.push('/game/sessions')
    }
  }
}
</script>

<style scoped>
.game-session-detail-container {
  margin-bottom: 20px;
}
</style>