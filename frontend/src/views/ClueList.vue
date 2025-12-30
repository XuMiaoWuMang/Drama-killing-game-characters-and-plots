<template>
  <div class="clue-list-container">
    <h2>线索管理</h2>
    <el-card>
      <div class="card-header">
        <el-input
          v-model="searchQuery"
          placeholder="请输入线索名称搜索"
          prefix-icon="Search"
          clearable
          style="width: 300px"
          @input="handleSearch"
        />
        <el-button type="primary" @click="handleAddClue">
          <el-icon><Plus /></el-icon> 新增线索
        </el-button>
      </div>
      <el-table :data="clues" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="script_id" label="所属剧本" />
        <el-table-column prop="related_role_id" label="关联角色" />
        <el-table-column prop="clue_content" label="线索内容" :show-overflow-tooltip="true" />
        <el-table-column prop="unlock_condition" label="解锁条件" :show-overflow-tooltip="true" />
        <el-table-column prop="appear_round" label="出现回合" />
        <el-table-column prop="is_unlocked" label="是否解锁" />
        <el-table-column label="操作" width="200px" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleViewDetail(scope.row.id)">
              查看详情
            </el-button>
            <el-button size="small" type="warning" @click="handleEditClue(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteClue(scope.row.id)">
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
  name: 'ClueList',
  components: {
    Plus
  },
  data() {
    return {
      clues: [],
      searchQuery: '',
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  },
  mounted() {
    this.loadClues()
  },
  activated() {
    this.loadClues()
  },
  methods: {
    async loadClues() {
      try {
        const response = await this.$http.post('/clue/list/page', {
          current: this.currentPage,
          pageSize: this.pageSize,
          name: this.searchQuery
        })
        console.log('后端返回的线索列表:', response)
        // 处理后端返回的字段，将clue_id映射为id，clue_name映射为name，并使用fallback值
        this.clues = (response.data.records || []).map(clue => {
          return {
            id: clue.clue_id || clue.id,
            ...clue
          }
        })
        this.total = response.data.total || 0
      } catch (error) {
        console.error('获取线索列表失败', error)
        this.$message.error('获取线索列表失败')
      }
    },
    
    handleSearch() {
      this.currentPage = 1
      this.loadClues()
    },
    
    handleSizeChange(size) {
      this.pageSize = size
      this.loadClues()
    },
    
    handleCurrentChange(page) {
      this.currentPage = page
      this.loadClues()
    },
    
    handleAddClue() {
      this.$router.push('/clue/detail/new')
    },
    
    handleViewDetail(id) {
      this.$router.push(`/clue/detail/${id}`)
    },
    
    handleEditClue(clue) {
      this.$router.push({ path: `/clue/detail/${clue.id}`, state: { clue } })
    },
    
    async handleDeleteClue(id) {
      try {
        await this.$confirm('确定要删除这个线索吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        // 使用请求体发送删除请求，与后端接口保持一致
        const response = await this.$http.post('/clue/delete', { id })
        if (response && response.success) {
          this.$message.success('删除成功')
          this.loadClues()
        } else {
          console.error('删除线索失败响应:', response)
          this.$message.error('删除失败: ' + (response?.message || '未知错误'))
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除线索失败', error)
          this.$message.error('删除失败')
        }
      }
    }
  }
}
</script>

<style scoped>
.clue-list-container {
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