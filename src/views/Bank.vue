<template>
  <div style="padding:30px">
    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:15px">
      <h2>题库管理列表</h2>
      <el-button @click="$router.push('/user')">返回用户页</el-button>
    </div>

    <el-form :model="searchForm" inline style="margin-bottom: 16px">
      <el-form-item label="题库名称">
        <el-input v-model="searchForm.name" placeholder="请输入题库名称" clearable />
      </el-form-item>
      <el-form-item label="题库ID">
        <el-input v-model.number="searchForm.id" placeholder="请输入题库ID" clearable />
      </el-form-item>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="resetSearch">重置</el-button>
      <el-button type="primary" style="margin-left: 20px" @click="openAddDialog">+ 添加题库</el-button>
    </el-form>

    <el-table :data="tableData" border stripe style="width:100%">
      <el-table-column type="selection" width="55" />
      <el-table-column label="题库ID" prop="bankId" />
      <el-table-column label="题库名称" prop="bankName" />
      <el-table-column label="单选题数量" prop="single" />
      <el-table-column label="多选题数量" prop="multiple" />
      <el-table-column label="判断题数量" prop="judge" />
      <el-table-column label="简答题数量" prop="short" />
      <el-table-column label="操作" width="180">
        <template slot-scope="scope">
          <el-button size="mini" @click="openEditDialog(scope.row)">修改</el-button>
          <el-button type="danger" size="mini" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      style="margin-top:20px"
      @current-change="handlePageChange"
      :current-page="page.pageNum"
      :page-size="page.pageSize"
      :page-sizes="[5, 10, 20]"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
    />

    <el-dialog :title="isEdit ? '修改题库' : '新增题库'" :visible.sync="dialogVisible">
      <el-form :model="form" label-width="100px">
        <el-form-item label="题库名称">
          <el-input v-model="form.name" placeholder="请输入题库名称" />
        </el-form-item>
        <el-form-item label="题库ID">
          <el-input v-model.number="form.id" placeholder="请输入题库ID" />
        </el-form-item>
        <el-form-item label="单选题数量">
          <el-input-number v-model="form.single" :min="0" />
        </el-form-item>
        <el-form-item label="多选题数量">
          <el-input-number v-model="form.multiple" :min="0" />
        </el-form-item>
        <el-form-item label="判断题数量">
          <el-input-number v-model="form.judge" :min="0" />
        </el-form-item>
        <el-form-item label="简答题数量">
          <el-input-number v-model="form.short" :min="0" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitBank">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getBankPage, addBank, updateBank, deleteBank } from '@/api'

export default {
  data() {
    return {
      searchForm: {
        id: null,
        name: ''
      },
      tableData: [],
      page: {
        pageNum: 1,
        pageSize: 5
      },
      total: 0,
      dialogVisible: false,
      isEdit: false,
      form: {
        id: null,
        name: '',
        single: 0,
        multiple: 0,
        judge: 0,
        short: 0
      }
    }
  },
  created() {
    this.getPageData()
  },
  methods: {
    async getPageData() {
      const params = {
        pageNum: this.page.pageNum,
        pageSize: this.page.pageSize,
        id: this.searchForm.id || null,
        name: this.searchForm.name || null
      }

      try {
        const res = await getBankPage(params)
        this.tableData = res.data.records || []
        console.log('获取题库分页数据成功:', res.data)
        this.total = res.data.total || 0
      } catch (error) {
        console.error('获取题库分页数据失败:', error)
        this.$message.error(error.message || '获取题库数据失败')
      }
    },
    handleSearch() {
      this.page.pageNum = 1
      this.getPageData()
    },
    resetSearch() {
      this.searchForm = {
        id: null,
        name: ''
      }
      this.page.pageNum = 1
      this.getPageData()
    },
    handlePageChange(page) {
      this.page.pageNum = page
      this.getPageData()
    },
    openAddDialog() {
      this.isEdit = false
      this.form = {
        id: null,
        name: '',
        single: 0,
        multiple: 0,
        judge: 0,
        short: 0
      }
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.isEdit = true
      this.form = {
        id: row.bankId || row.id || null,
        name: row.bankName || row.name || '',
        single: row.single || 0,
        multiple: row.multiple || 0,
        judge: row.judge || 0,
        short: row.short || 0
      }
      this.dialogVisible = true
    },
    async submitBank() {
      if (!this.form.name || !this.form.id) {
        this.$message.warning('请填写题库ID和题库名称')
        return
      }

      const payload = {
        id: this.form.id,
        bankId: this.form.id,
        name: this.form.name,
        bankName: this.form.name,
        single: this.form.single,
        multiple: this.form.multiple,
        judge: this.form.judge,
        short: this.form.short
      }

      try {
        const res = this.isEdit
          ? await updateBank(payload)
          : await addBank(payload)

        if (res.data?.code === 200 || res.status === 200) {
          this.$message.success(this.isEdit ? '题库修改成功' : '题库新增成功')
          this.dialogVisible = false
          this.getPageData()
        } else {
          this.$message.error(res.data?.msg || (this.isEdit ? '题库修改失败' : '题库新增失败'))
        }
      } catch (error) {
        console.error(this.isEdit ? '修改题库失败:' : '新增题库失败:', error)
        this.$message.error(error.message || (this.isEdit ? '题库修改失败' : '题库新增失败'))
      }
    },
    async handleDelete(row) {
      try {
        await deleteBank(row.bankId || row.id)
        this.$message.success('删除题库成功')
        this.getPageData()
      } catch (error) {
        console.error('删除题库失败:', error)
        this.$message.error(error.message || '删除题库失败')
      }
    }
  }
}
</script>

