<template>
  <div class="script-detail-container">
    <h2>{{ isEdit ? '编辑剧本' : '新增剧本' }}</h2>
    <el-card>
      <el-form ref="scriptForm" :model="scriptForm" :rules="rules" label-position="top">
        <el-form-item label="剧本名称" prop="name">
          <el-input v-model="scriptForm.name" placeholder="请输入剧本名称" />
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input v-model="scriptForm.author" placeholder="请输入作者" />
        </el-form-item>
        <el-form-item label="难度" prop="difficulty">
          <el-select v-model="scriptForm.difficulty" placeholder="请选择难度">
            <el-option label="简单" value="简单" />
            <el-option label="中等" value="中等" />
            <el-option label="困难" value="困难" />
            <el-option label="极难" value="极难" />
          </el-select>
        </el-form-item>
        <el-form-item label="时长(分钟)" prop="duration">
          <el-input-number v-model="scriptForm.duration" :min="30" :max="360" placeholder="请输入时长" />
        </el-form-item>
        <el-form-item label="剧情简介" prop="description">
          <el-input v-model="scriptForm.description" type="textarea" :rows="5" placeholder="请输入剧情简介" />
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
  name: 'ScriptDetail',
  data() {
    return {
      scriptForm: {
        script_id: null,
        name: '',
        author: '',
        difficulty: '',
        duration: null,
        description: ''
      },
      rules: {
        name: [
          { required: true, message: '请输入剧本名称', trigger: 'blur' }
        ],
        author: [
          { required: true, message: '请输入作者', trigger: 'blur' }
        ],
        difficulty: [
          { required: true, message: '请选择难度', trigger: 'change' }
        ],
        duration: [
          { required: true, message: '请输入时长', trigger: 'blur' }
        ],
        description: [
          { required: true, message: '请输入剧情简介', trigger: 'blur' }
        ]
      },
      loading: false,
      isEdit: false,
      cancelTokenSource: null
    }
  },
  created() {
    const id = this.$route.params.id
    if (id && id !== 'new') {
      this.isEdit = true
      this.loadScriptDetail(id)
    }
  },
  beforeUnmount() {
    // 组件销毁时取消未完成的请求
    if (this.cancelTokenSource) {
      this.cancelTokenSource.cancel('组件已销毁')
    }
  },
  methods: {
    async loadScriptDetail(id) {
      try {
        // 创建新的cancelTokenSource
        this.cancelTokenSource = this.$http.CancelToken.source()
        const response = await this.$http.get(`/script/get?id=${id}`, {
          cancelToken: this.cancelTokenSource.token
        })
        if (response.success) {
          this.scriptForm = response.data
        }
      } catch (error) {
        if (this.$http.isCancel(error)) {
          console.log('请求已取消:', error.message)
        } else {
          console.error('获取剧本详情失败', error)
        }
      }
    },
    async handleSave() {
      try {
        await this.$refs.scriptForm.validate()
        this.loading = true
        let response
        if (this.isEdit) {
          response = await this.$http.post('/script/update', this.scriptForm)
        } else {
          response = await this.$http.post('/script/add', this.scriptForm)
        }
        if (response.success) {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          this.$router.push('/scripts')
        }
      } catch (error) {
        console.error('保存失败', error)
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      this.$router.push('/scripts')
    }
  }
}
</script>

<style scoped>
.script-detail-container {
  margin-bottom: 20px;
}
</style>