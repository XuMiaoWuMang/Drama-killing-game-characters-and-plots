<template>
  <div class="game-session-list-container">
    <h2>游戏会话管理</h2>
    <el-card>
      <div class="card-header">
        <el-input
          v-model="searchQuery"
          placeholder="请输入会话名称或剧本名称搜索"
          prefix-icon="Search"
          clearable
          style="width: 300px"
          @input="handleSearch"
        />
        <el-button type="primary" @click="handleCreateSession">
          <el-icon><Plus /></el-icon> 创建游戏会话
        </el-button>
      </div>
      <el-table :data="gameSessions" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="script_id" label="剧本ID" />
        <el-table-column prop="host_id" label="主持人ID" />
        <el-table-column prop="start_time" label="开始时间" />
        <el-table-column prop="end_time" label="结束时间" />
        <el-table-column prop="status" label="状态" />
        <el-table-column prop="current_round" label="当前回合" />
        <el-table-column label="操作" width="250px" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleViewDetail(scope.row.id)">
              查看详情
            </el-button>
            <el-button size="small" type="warning" @click="handleEditSession(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleEndSession(scope.row.id)">
              结束会话
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteSession(scope.row.id)">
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
  name: 'GameSessionList',
  components: {
    Plus
  },
  data() {
    return {
      gameSessions: [],
      searchQuery: '',
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  },
  mounted() {
    this.loadGameSessions()
  },
  activated() {
    this.loadGameSessions()
  },
  methods: {
    async loadGameSessions() {
      try {
        const response = await this.$http.post('/game/session/list/page', {
          current: this.currentPage,
          pageSize: this.pageSize,
          keyword: this.searchQuery
        })
        console.log('后端返回的游戏会话列表:', response)
        // 处理后端返回的字段，将session_id映射为id，session_name映射为sessionName，并使用fallback值
        this.gameSessions = (response.data.records || []).map(session => {
          return {
            id: session.session_id || session.id,
            ...session
          }
        })
        this.total = response.data.total || 0
      } catch (error) {
        console.error('获取游戏会话列表失败', error)
        this.$message.error('获取游戏会话列表失败')
      }
    },
    
    handleSearch() {
      this.currentPage = 1
      this.loadGameSessions()
    },
    
    handleSizeChange(size) {
      this.pageSize = size
      this.loadGameSessions()
    },
    
    handleCurrentChange(page) {
      this.currentPage = page
      this.loadGameSessions()
    },
    
    handleCreateSession() {
      this.$router.push('/game/session/create')
    },
    
    handleViewDetail(id) {
      this.$router.push(`/game/session/detail/${id}`)
    },
    
    handleEditSession(session) {
      this.$router.push({ path: `/game/session/edit/${session.id}`, state: { session } })
    },
    
    async handleEndSession(id) {
      try {
        await this.$confirm('确定要结束这个游戏会话吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const response = await this.$http.post(`/game/session/end?id=${id}`)
        if (response && response.success) {
          this.$message.success('游戏会话已结束')
          this.loadGameSessions()
        } else {
          console.error('结束游戏会话失败响应:', response)
          this.$message.error('结束游戏会话失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('结束游戏会话失败', error)
          this.$message.error('结束游戏会话失败')
        }
      }
    },
    async handleDeleteSession(id) {
      try {
        await this.$confirm('确定要删除这个游戏会话吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const response = await this.$http.post('/game/session/delete', { id })
        if (response && response.success) {
          this.$message.success('游戏会话已删除')
          this.loadGameSessions()
        } else {
          console.error('删除游戏会话失败响应:', response)
          this.$message.error('删除游戏会话失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除游戏会话失败', error)
          this.$message.error('删除游戏会话失败')
        }
      }
    }
  }
}
</script>

<style scoped>
.game-session-list-container {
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