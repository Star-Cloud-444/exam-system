<template>
  <div>
    <!-- 搜索筛选区域 -->
    <el-form :model="searchForm" inline>
      <el-form-item label="请选择题目标类型">
        <el-select v-model="searchForm.quType" placeholder="请选择题目标类型" clearable>
          <el-option label="单选题" value="1" />
          <el-option label="多选题" value="2" />
          <el-option label="判断题" value="3" />
          <el-option label="简答题" value="4" />
        </el-select>
      </el-form-item>

      <el-form-item label="请选择题库ID">
        <el-input v-model.number="searchForm.quBankId" placeholder="请输入题库ID" clearable />
      </el-form-item>

      <el-form-item label="题目内容">
        <el-input v-model="searchForm.quContent" placeholder="题目内容" clearable />
      </el-form-item>
    </el-form>

    <el-button type="primary" @click="handleSearch">搜索</el-button>
    <el-button @click="resetSearch">重置</el-button>
    <el-button type="primary" style="margin:10px 0" @click="openAddDialog">+ 添加</el-button>

    <!-- 表格 -->
    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column type="selection" width="55" />
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="题目类型" prop="quType">
        <template slot-scope="scope">
          <span v-if="scope.row.quType === 1">单选题</span>
          <span v-else-if="scope.row.quType === 2">多选题</span>
          <span v-else-if="scope.row.quType === 3">判断题</span>
          <span v-else-if="scope.row.quType === 4">简答题</span>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="题目内容" prop="quContent" />
      <el-table-column label="难度" prop="level">
        <template slot-scope="scope">
          <span v-if="scope.row.level === 1">简单</span>
          <span v-else-if="scope.row.level === 2">中等</span>
          <span v-else-if="scope.row.level === 3">困难</span>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="所属题库ID" prop="quBankId" />
      <el-table-column label="创建人" prop="createPerson" />
      <el-table-column label="创建时间" prop="createTime" />
      <el-table-column label="操作" width="160">
        <template slot-scope="scope">
          <el-button size="mini" @click="openEditDialog(scope.row)">修改</el-button>
          <el-button type="danger" size="mini" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      style="margin-top: 15px"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="pageNum"
      :page-sizes="[10, 20, 30]"
      :page-size="pageSize"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
    />

    <!-- 新增弹窗 -->
    <el-dialog :title="isEdit ? '修改题目' : '新增题目'" :visible.sync="dialogVisible">
      <el-form :model="form" label-width="100px">
        <el-form-item label="题目类型">
          <el-select v-model="form.quType">
            <el-option label="单选题" value="1" />
            <el-option label="多选题" value="2" />
            <el-option label="判断题" value="3" />
            <el-option label="简答题" value="4" />
          </el-select>
        </el-form-item>
        <el-form-item label="题目内容">
          <el-input v-model="form.quContent" />
        </el-form-item>
        <el-form-item label="难度">
          <el-select v-model="form.level">
            <el-option label="简单" value="1" />
            <el-option label="中等" value="2" />
            <el-option label="困难" value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="所属题库ID">
          <el-input v-model.number="form.quBankId" placeholder="请输入题库ID" clearable />
        </el-form-item>
      </el-form>

      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitQuestion">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { client, updateQuestion, deleteQuestion } from '@/api'

export default {
  data() {
    return {
      searchForm: {
        quType: null,
        quBankId: '',
        quContent: ''
      },
      pageNum: 1,
      pageSize: 10,
      total: 0,
      tableData: [],
      dialogVisible: false,
      isEdit: false,
      form: {
        quType: null,
        quContent: '',
        level: null,
        quBankId: null,
        createPerson: 'jzz'
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    async getList() {
      const params = {
        ...this.searchForm,
        pageNum: this.pageNum,
        pageSize: this.pageSize
      }

      console.log('本次筛选参数：', params)

      try {
        const res = await client.get('/question/page', { params })
        this.tableData = res.data.records || []
        this.total = res.data.total || 0
      } catch (error) {
        console.error('查询接口失败:', error)
        this.$message.error(error.response?.data?.msg || error.message || '请求失败')
      }
    },
    handleSearch() {
      this.pageNum = 1
      this.getList()
    },
    resetSearch() {
      this.searchForm = {
        quType: null,
        quBankId: null,
        quContent: ''
      }
      this.pageNum = 1
      this.getList()
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.getList()
    },
    handleCurrentChange(val) {
      this.pageNum = val
      this.getList()
    },
    openAddDialog() {
      this.isEdit = false
      this.form = {
        quType: null,
        quContent: '',
        level: null,
        quBankId: null,
        createPerson: 'jzz'
      }
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.isEdit = true
      this.form = {
        ...row,
        createPerson: row.createPerson || 'jzz'
      }
      this.dialogVisible = true
    },
    async submitQuestion() {
      try {
        const res = this.isEdit
          ? await updateQuestion(this.form)
          : await client.post('/question/add', this.form)

        if (res.data?.code === 200 || res.status === 200) {
          this.$message.success(this.isEdit ? '修改成功' : '新增成功')
          this.dialogVisible = false
          this.getList()
        } else {
          this.$message.error(res.data?.msg || (this.isEdit ? '修改失败' : '新增失败'))
        }
      } catch (error) {
        console.error(this.isEdit ? '修改接口失败:' : '新增接口失败:', error)
        this.$message.error(error.response?.data?.msg || error.message || (this.isEdit ? '修改失败' : '新增失败'))
      }
    },
    async handleDelete(row) {
      try {
        const id = row.id ?? row.quId
        const res = await deleteQuestion(id)
        if (res.data?.code === 200 || res.status === 200) {
          this.$message.success('删除成功')
          this.getList()
        } else {
          this.$message.error(res.data?.msg || '删除失败')
        }
      } catch (error) {
        console.error('删除接口失败:', error)
        this.$message.error(error.response?.data?.msg || error.message || '删除失败')
      }
    }
  }
}
</script>
