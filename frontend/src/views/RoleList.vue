<template>
  <div class="role-list-container">
    <h2>角色管理</h2>
    <el-card>
      <div class="card-header">
        <el-input
          v-model="searchQuery"
          placeholder="请输入角色名称搜索"
          prefix-icon="Search"
          clearable
          style="width: 300px"
          @input="handleSearch"
        />
        <el-button type="primary" @click="handleAddRole">
          <el-icon><Plus /></el-icon> 新增角色
        </el-button>
      </div>
      <el-table :data="roles" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="角色名称" />
        <el-table-column prop="gender" label="性别" />
        <el-table-column prop="age" label="年龄" />
        <el-table-column prop="script_id" label="所属剧本ID" />
        <el-table-column prop="roleType" label="角色类型" />

        <el-table-column label="操作" width="200px" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleViewDetail(scope.row.id)">
              查看详情
            </el-button>
            <el-button size="small" type="warning" @click="handleEditRole(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteRole(scope.row.id)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
        />
      </div>
    </el-card>
  </div>
</template>

<script>
import { Plus } from '@element-plus/icons-vue'

export default {
  name: 'RoleList',
  components: {
    Plus
  },
  data() {
    return {
      roles: [],
      searchQuery: '',
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  },
  mounted() {
    this.loadRoles()
  },
  activated() {
    this.loadRoles()
  },
  methods: {
    async loadRoles() {
      try {
        const response = await this.$http.post('/role/list/page', {
          current: this.currentPage,
          pageSize: this.pageSize,
          name: this.searchQuery
        })
        console.log('后端返回的角色列表:', response)
        // 处理后端返回的字段，将role_id映射为id，role_name映射为name
        this.roles = (response.data.records || []).map(role => {
          return {
            id: role.role_id || role.id,
            name: role.role_name || role.name,
            gender: role.gender,
            age: role.age,
            script_id: role.script_id,
            roleType: role.is_murderer === 1 ? '凶手' : '其他',
            ...role
          }
        })
        this.total = response.data.total || 0
      } catch (error) {
        console.error('获取角色列表失败', error)
        this.$message.error('获取角色列表失败')
      }
    },
    
    handleSearch() {
      this.currentPage = 1
      this.loadRoles()
    },
    
    handleSizeChange(size) {
      this.pageSize = size
      this.loadRoles()
    },
    
    handleCurrentChange(page) {
      this.currentPage = page
      this.loadRoles()
    },
    
    handleAddRole() {
      // 跳转到角色详情页面，用于新增角色
      this.$router.push('/role/detail/new')
    },
    
    handleViewDetail(id) {
      this.$router.push(`/role/detail/${id}`)
    },
    
    handleEditRole(role) {
      this.$router.push({ path: `/role/detail/${role.id}`, state: { role } })
    },
    
    async handleDeleteRole(id) {
      try {
        await this.$confirm('确定要删除这个角色吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const response = await this.$http.post('/role/delete', { id })
        if (response && response.success) {
          this.$message.success('删除成功')
          this.loadRoles()
        } else {
          console.error('删除失败响应:', response)
          this.$message.error('删除失败: ' + (response.message || '未知错误'))
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除失败', error)
          this.$message.error('删除失败')
        }
      }
    }
  }
}
</script>

<style scoped>
.role-list-container {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>