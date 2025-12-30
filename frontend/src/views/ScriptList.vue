<template>
  <div class="script-list-container">
    <h2>剧本管理</h2>
    <el-card>
      <div class="card-header">
        <el-input
          v-model="searchQuery"
          placeholder="请输入剧本名称搜索"
          prefix-icon="Search"
          clearable
          style="width: 300px"
          @input="handleSearch"
        />
        <el-button type="primary" @click="handleAddScript">
          <el-icon><Plus /></el-icon> 新增剧本
        </el-button>
      </div>
      <el-table :data="scripts" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="剧本名称" />
        <el-table-column prop="author" label="作者" />
        <el-table-column prop="difficulty" label="难度" />
        <el-table-column prop="duration" label="时长(分钟)" />
        <el-table-column label="操作" width="200px" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleViewDetail(scope.row.id)">
              查看详情
            </el-button>
            <el-button size="small" type="warning" @click="handleEditScript(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteScript(scope.row.id)">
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
  name: 'ScriptList',
  components: {
    Plus
  },
  data() {
    return {
      scripts: [],
      searchQuery: '',
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  },
  mounted() {
    this.loadScripts()
  },
  activated() {
    this.loadScripts()
  },
  methods: {
    async loadScripts() {
      try {
        const response = await this.$http.post('/script/list/page', {
          current: this.currentPage,
          pageSize: this.pageSize,
          name: this.searchQuery
        })
        // 处理后端返回的字段，将script_id映射为id，script_name映射为name
        console.log('后端返回的剧本列表:', response)
        this.scripts = (response.data.records || []).map(script => {
          return {
            id: script.script_id || script.id,
            name: script.script_name || script.name,
            ...script
          }
        })
        this.total = response.data.total || 0
      } catch (error) {
        console.error('获取剧本列表失败', error)
        this.$message.error('获取剧本列表失败')
      }
    },
    
    handleSearch() {
      this.currentPage = 1
      this.loadScripts()
    },
    
    handleSizeChange(size) {
      this.pageSize = size
      this.loadScripts()
    },
    
    handleCurrentChange(page) {
      this.currentPage = page
      this.loadScripts()
    },
    
    handleAddScript() {
      this.$router.push('/script/detail/new')
    },
    
    handleViewDetail(id) {
      this.$router.push(`/script/detail/${id}`)
    },
    
    handleEditScript(script) {
      this.$router.push({ path: `/script/detail/${script.id}`, state: { script } })
    },
    
    async handleDeleteScript(id) {
      try {
        await this.$confirm('确定要删除这个剧本吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const response = await this.$http.post('/script/delete', { id })
        if (response && response.success) {
          this.$message.success('删除成功')
          this.loadScripts()
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除失败', error)
        }
      }
    }
  }
}
</script>

<style scoped>
.script-list-container {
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