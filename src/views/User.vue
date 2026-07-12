<template>
  <div style="padding:30px">
    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:15px">
      <h2>用户管理列表</h2>
      <div>
        <el-button type="primary" @click="openAddDialog">+ 添加用户</el-button>
        <el-button type="danger" @click="logout" style="margin-left:12px">退出登录</el-button>
      </div>
    </div>

    <el-form :model="searchForm" inline style="margin-bottom: 16px">
      <el-form-item label="用户名">
        <el-input v-model="searchForm.username" placeholder="请输入用户名" clearable />
      </el-form-item>
      <el-form-item label="真实姓名">
        <el-input v-model="searchForm.trueName" placeholder="请输入真实姓名" clearable />
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="searchForm.status" placeholder="请选择状态" clearable style="width:120px">
          <el-option label="启用" :value="1" />
          <el-option label="禁用" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
        <el-button @click="resetSearch" style="margin-left: 8px">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table :data="tableData" border stripe style="width:100%">
      <el-table-column type="selection" width="55" />
      <el-table-column label="用户ID" prop="id" />
      <el-table-column label="用户名" prop="username" />
      <el-table-column label="真实姓名" prop="trueName" />
      <el-table-column label="角色" prop="role" />
      <el-table-column label="状态" prop="status">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template slot-scope="scope">
          <el-button size="mini" @click="openEditDialog(scope.row)">修改</el-button>
          <el-button type="danger" size="mini" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      style="margin-top:20px"
      @size-change="handleSizeChange"
      @current-change="handlePageChange"
      :current-page="pageNum"
      :page-size="pageSize"
      :page-sizes="[5, 10, 20]"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
    />

    <el-dialog :title="isEdit ? '修改用户' : '新增用户'" :visible.sync="dialogVisible">
      <el-form :model="form" label-width="100px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="form.trueName" placeholder="请输入真实姓名" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item label="Salt">
          <el-input v-model="form.salt" placeholder="请输入 salt" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitUser">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getUserPage, addUser, updateUser, deleteUser } from '@/api'

export default {
  data() {
    return {
      searchForm: {
        username: '',
        trueName: '',
        status: null
      },
      pageNum: 1,
      pageSize: 5,
      total: 0,
      tableData: [],
      dialogVisible: false,
      isEdit: false,
      form: {
        username: '',
        trueName: '',
        status: null,
        salt: '',
        role: '学生'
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
      try {
        const res = await getUserPage(params)
        console.log('获取用户分页数据成功:', res.data)
        const records = res.data.records || []
        this.tableData = records.map(item => ({
          role: item.role || '学生',
          ...item
        }))
        this.total = res.data.total || 0
      } catch (error) {
        console.error('获取用户分页数据失败:', error)
        this.$message.error(error.message || '获取用户数据失败')
      }
    },
    handleSearch() {
      this.pageNum = 1
      this.getList()
    },
    resetSearch() {
      this.searchForm = {
        username: '',
        trueName: '',
        status: null
      }
      this.pageNum = 1
      this.getList()
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.getList()
    },
    handlePageChange(val) {
      this.pageNum = val
      this.getList()
    },
    openAddDialog() {
      this.isEdit = false
      this.form = {
        username: '',
        trueName: '',
        status: null,
        salt: '',
        role: '学生'
      }
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.isEdit = true
      this.form = {
        ...row,
        role: row.role || '学生'
      }
      this.dialogVisible = true
    },
    async submitUser() {
      if (!this.form.username || !this.form.trueName || this.form.status === null || !this.form.salt) {
        this.$message.warning('请填写用户名、真实姓名、状态和 salt')
        return
      }
      const payload = {
        ...this.form,
        role: this.form.role || '学生'
      }
      try {
        const res = this.isEdit
          ? await updateUser(payload)
          : await addUser(payload)

        if (res.data?.code === 200 || res.status === 200) {
          this.$message.success(this.isEdit ? '修改用户成功' : '新增用户成功')
          this.dialogVisible = false
          this.getList()
        } else {
          this.$message.error(res.data?.msg || (this.isEdit ? '修改用户失败' : '新增用户失败'))
        }
      } catch (error) {
        console.error(this.isEdit ? '修改用户失败:' : '新增用户失败:', error)
        this.$message.error(error.message || (this.isEdit ? '修改用户失败' : '新增用户失败'))
      }
    },
    async handleDelete(row) {
      try {
        await deleteUser(row.id)
        this.$message.success('删除用户成功')
        this.getList()
      } catch (error) {
        console.error('删除用户失败:', error)
        this.$message.error(error.message || '删除用户失败')
      }
    },
    logout() {
      this.$confirm('确定退出？', '提示', { type: 'warning' }).then(() => {
        localStorage.removeItem('token')
        this.$router.push('/login')
        this.$message.success('已退出')
      })
    }
  }
}
</script>