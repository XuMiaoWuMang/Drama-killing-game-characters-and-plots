<template>
  <div class="role-detail-container">
    <h2>{{ isEdit ? '编辑角色' : '新增角色' }}</h2>
    <el-card>
      <el-form ref="roleFormRef" :model="roleForm" :rules="rules" label-position="top">
        <el-form-item label="角色名称" prop="role_name">
          <el-input v-model="roleForm.role_name" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="roleForm.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="roleForm.age" :min="1" :max="120" placeholder="请输入年龄" />
        </el-form-item>
        <el-form-item label="所属剧本ID" prop="script_id">
          <el-input v-model="roleForm.script_id" placeholder="请输入所属剧本ID" />
        </el-form-item>
        <el-form-item label="角色类型" prop="roleType">
          <el-select v-model="roleForm.roleType" placeholder="请选择角色类型">
            <el-option label="凶手" value="凶手" />
            <el-option label="其他" value="其他" />
          </el-select>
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
  name: 'RoleDetail',
  data() {
    return {
      roleForm: {
        role_id: null,
        role_name: '',
        gender: '男',
        age: null,
        script_id: null,
        is_murderer: 0,
        roleType: ''
      },
      rules: {
        role_name: [
          { required: true, message: '请输入角色名称', trigger: 'blur' }
        ],
        gender: [
          { required: true, message: '请选择性别', trigger: 'change' }
        ],
        age: [
          { required: true, message: '请输入年龄', trigger: 'blur' }
        ],
        script_id: [
          { required: true, message: '请输入所属剧本ID', trigger: 'blur' }
        ],
        roleType: [
          { required: true, message: '请选择角色类型', trigger: 'change' }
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
        this.loadRoleDetail(id)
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
    async loadRoleDetail(id) {
      try {
        // 创建新的cancelTokenSource
        this.cancelTokenSource = this.$http.CancelToken.source()
        const response = await this.$http.get(`/role/get?id=${id}`, {
          cancelToken: this.cancelTokenSource.token
        })
        if (response && response.success && response.data) {
          const data = response.data
          this.roleForm.role_id = data.role_id || null
          this.roleForm.role_name = data.role_name || ''
          this.roleForm.gender = data.gender || '男'
          this.roleForm.age = data.age || null
          this.roleForm.script_id = data.script_id || null
          this.roleForm.is_murderer = data.is_murderer || 0
          this.roleForm.roleType = data.is_murderer === 1 ? '凶手' : '其他'
        } else {
          console.error('获取角色详情失败，响应数据格式错误:', response)
          this.$message.error('获取角色详情失败: 数据格式错误')
        }
      } catch (error) {
        if (this.$http.isCancel(error)) {
          console.log('请求已取消:', error.message)
        } else {
          console.error('获取角色详情失败', error)
          this.$message.error('获取角色详情失败: ' + (error.message || '未知错误'))
        }
      }
    },
    async handleSave() {
      try {
        if (!this.$refs || !this.$refs.roleFormRef) {
          console.error('表单引用不存在')
          this.$message.error('表单引用不存在')
          return
        }
        
        await this.$refs.roleFormRef.validate()
        this.loading = true
        
        // 转换角色类型为is_murderer
        this.roleForm.is_murderer = this.roleForm.roleType === '凶手' ? 1 : 0
        
        const formData = {
          role_id: this.roleForm.role_id,
          role_name: this.roleForm.role_name,
          gender: this.roleForm.gender,
          age: this.roleForm.age,
          script_id: this.roleForm.script_id,
          is_murderer: this.roleForm.is_murderer
        }
        console.log('表单提交数据:', formData);
        
        let response
        if (this.isEdit) {
          response = await this.$http.post('/role/update', formData)
        } else {
          response = await this.$http.post('/role/add', formData)
        }
        
        if (response.data && response.data.success) {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          if (this.$router) {
            this.$router.push('/roles')
          }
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
        this.$router.push('/roles')
      }
    }
  }
}
</script>

<style scoped>
.role-detail-container {
  margin-bottom: 20px;
}
</style>