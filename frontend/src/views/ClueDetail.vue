<template>
  <div class="clue-detail-container">
    <h2>{{ isEdit ? '编辑线索' : '新增线索' }}</h2>
    <el-card>
      <el-form ref="clueForm" :model="clueForm" :rules="rules" label-position="top">
        <el-form-item label="所属剧本ID" prop="script_id">
          <el-input v-model="clueForm.script_id" placeholder="请输入剧本ID" />
        </el-form-item>
        <el-form-item label="关联角色ID" prop="related_role_id">
          <el-input v-model="clueForm.related_role_id" placeholder="请输入关联角色ID" />
        </el-form-item>
        <el-form-item label="线索内容" prop="clue_content">
          <el-input v-model="clueForm.clue_content" type="textarea" :rows="5" placeholder="请输入线索内容" />
        </el-form-item>
        <el-form-item label="解锁条件" prop="unlock_condition">
          <el-input v-model="clueForm.unlock_condition" type="textarea" :rows="3" placeholder="请输入解锁条件" />
        </el-form-item>
        <el-form-item label="出现回合" prop="appear_round">
          <el-input-number v-model="clueForm.appear_round" :min="1" placeholder="请输入出现回合" />
        </el-form-item>
        <el-form-item label="是否解锁" prop="is_unlocked">
          <el-radio-group v-model="clueForm.is_unlocked">
            <el-radio :label="1">是</el-radio>
            <el-radio :label="0">否</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="游戏会话ID" prop="game_session_id">
          <el-input v-model="clueForm.game_session_id" placeholder="请输入游戏会话ID" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSave" :loading="loading">保存</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ClueDetail',
  data() {
    return {
      clueForm: {
        id: null,
        script_id: null,
        related_role_id: null,
        clue_content: '',
        unlock_condition: '',
        appear_round: 1,
        is_unlocked: 0,
        game_session_id: null
      },
      rules: {
        script_id: [
          { required: true, message: '请输入所属剧本ID', trigger: 'blur' }
        ],
        clue_content: [
          { required: true, message: '请输入线索内容', trigger: 'blur' }
        ]
      },
      loading: false,
      isEdit: false,
      cancelTokenSource: null
    }
  },
  created() {
    if (this.$route && this.$route.params) {
      const id = this.$route.params.id
      if (id && id !== 'new') {
        this.isEdit = true
        this.loadClueDetail(id)
      }
    }
  },
  beforeUnmount() {
    // 组件销毁时取消未完成的请求
    if (this.cancelTokenSource) {
      this.cancelTokenSource.cancel('组件已销毁')
    }
  },
  methods: {
    async loadClueDetail(id) {
      try {
        // 创建新的cancelTokenSource
        this.cancelTokenSource = this.$http.CancelToken.source()
        const response = await this.$http.get(`/clue/get?id=${id}`, {
          cancelToken: this.cancelTokenSource.token
        })
        if (response && response.success) {
          const data = response.data
          this.clueForm.id = data.clue_id || null
          this.clueForm.script_id = data.script_id || null
          this.clueForm.related_role_id = data.related_role_id || null
          this.clueForm.clue_content = data.clue_content || ''
          this.clueForm.unlock_condition = data.unlock_condition || ''
          this.clueForm.appear_round = data.appear_round || 1
          this.clueForm.is_unlocked = data.is_unlocked || 0
          this.clueForm.game_session_id = data.game_session_id || null
        }
      } catch (error) {
        if (this.$http.isCancel(error)) {
          console.log('请求已取消:', error.message)
        } else {
          console.error('获取线索详情失败', error)
          this.$message.error('获取线索详情失败')
        }
      }
    },
    async handleSave() {
      try {
        if (!this.$refs || !this.$refs.clueForm) {
          console.error('表单引用不存在')
          this.$message.error('表单引用不存在')
          return
        }
        
        await this.$refs.clueForm.validate()
        this.loading = true
        
        const formData = {
          clue_id: this.clueForm.id,
          script_id: this.clueForm.script_id,
          related_role_id: this.clueForm.related_role_id,
          clue_content: this.clueForm.clue_content,
          unlock_condition: this.clueForm.unlock_condition,
          appear_round: this.clueForm.appear_round,
          is_unlocked: this.clueForm.is_unlocked,
          game_session_id: this.clueForm.game_session_id
        }
        
        let response
        // 新增时不传递clue_id字段，由数据库自动生成
        const submitData = this.isEdit ? formData : {
          script_id: formData.script_id,
          related_role_id: formData.related_role_id,
          clue_content: formData.clue_content,
          unlock_condition: formData.unlock_condition,
          appear_round: formData.appear_round,
          is_unlocked: formData.is_unlocked,
          game_session_id: formData.game_session_id
        }
        
        if (this.isEdit) {
          response = await this.$http.post('/clue/update', submitData)
        } else {
          response = await this.$http.post('/clue/add', submitData)
        }
        
        if (response && response.success) {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          if (this.$router) {
            this.$router.push('/clues')
          }
        } else {
          console.error('保存失败响应:', response)
          this.$message.error((this.isEdit ? '更新' : '创建') + '失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        console.error('保存失败', error)
        this.$message.error('保存失败')
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      if (this.$router) {
        this.$router.push('/clues')
      }
    }
  }
}
</script>

<style scoped>
.clue-detail-container {
  margin-bottom: 20px;
}
</style>