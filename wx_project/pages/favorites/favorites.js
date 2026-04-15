const favoriteApi = require('../../api/favorite');
const imageUtils = require('../../utils/image');

Page({
  data: {
    isLoggedIn: false,
    favorites: [],
    loading: false,
    stats: {
      total: 0,
      visited: 0,
      planning: 0
    },
    visitStatusOptions: [
      { value: '', label: '全部状态' },
      { value: '已游览', label: '已游览' },
      { value: '计划中', label: '计划中' },
      { value: '未游览', label: '未游览' }
    ],
    sortOptions: [
      { value: 'createTime_desc', label: '最新收藏' },
      { value: 'createTime_asc', label: '最早收藏' }
    ],
    currentVisitStatus: 0,
    currentSort: 0,
    currentPage: 1,
    pageSize: 10,
    totalPages: 1,
    pageNumbers: [],
    showEditModal: false,
    editingId: '',
    editNote: '',
    visitStatusList: ['未游览', '计划中', '已游览'],
    currentEditStatus: 0
  },

  onLoad() {
    this.checkLoginStatus();
  },

  onShow() {
    this.checkLoginStatus();
  },

  // 检查登录状态
  checkLoginStatus() {
    const userId = wx.getStorageSync('userId');
    if (userId) {
      this.setData({ isLoggedIn: true });
      this.loadFavorites();
      this.loadStats();
    } else {
      this.setData({ isLoggedIn: false });
    }
  },

  // 加载收藏列表
  async loadFavorites() {
    const userId = wx.getStorageSync('userId');
    if (!userId) return;

    this.setData({ loading: true });

    try {
      const { currentPage, pageSize, currentVisitStatus, currentSort } = this.data;
      const visitStatus = this.data.visitStatusOptions[currentVisitStatus].value;
      const sort = this.data.sortOptions[currentSort].value;

      const result = await favoriteApi.getFavorites({
        userId,
        page: currentPage,
        pageSize,
        visitStatus,
        sort
      });

      console.log('收藏列表:', result);

      let favorites = result.list || result.data || [];
      const total = result.total || favorites.length;
      const totalPages = Math.ceil(total / pageSize);

      // 使用图片处理工具处理图片
      favorites = imageUtils.processFavoritesImages(favorites);

      // 生成页码数组
      const pageNumbers = [];
      for (let i = 1; i <= Math.min(totalPages, 5); i++) {
        pageNumbers.push(i);
      }

      this.setData({
        favorites,
        totalPages,
        pageNumbers,
        loading: false
      });

    } catch (error) {
      console.error('加载收藏失败:', error);
      this.setData({ loading: false });
      wx.showToast({
        title: error.message || '加载失败',
        icon: 'none'
      });
    }
  },

  // 加载统计数据
  async loadStats() {
    const userId = wx.getStorageSync('userId');
    if (!userId) return;

    try {
      const result = await favoriteApi.getFavorites({
        userId,
        page: 1,
        pageSize: 100
      });

      const list = result.list || result.data || [];
      const stats = {
        total: list.length,
        visited: list.filter(item => item.visitStatus === '已游览').length,
        planning: list.filter(item => item.visitStatus === '计划中').length
      };

      this.setData({ stats });

    } catch (error) {
      console.error('加载统计失败:', error);
    }
  },

  // 按状态筛选
  filterByStatus(e) {
    const status = e.currentTarget.dataset.status;
    let index = 0;
    
    if (status === '已游览') {
      index = 1;
    } else if (status === '计划中') {
      index = 2;
    } else if (status === '未游览') {
      index = 3;
    }

    this.setData({
      currentVisitStatus: index,
      currentPage: 1
    });
    this.loadFavorites();
  },

  // 游览状态改变
  onVisitStatusChange(e) {
    this.setData({
      currentVisitStatus: parseInt(e.detail.value),
      currentPage: 1
    });
    this.loadFavorites();
  },

  // 排序改变
  onSortChange(e) {
    this.setData({
      currentSort: parseInt(e.detail.value),
      currentPage: 1
    });
    this.loadFavorites();
  },

  // 翻页
  changePage(e) {
    const page = parseInt(e.currentTarget.dataset.page);
    const { currentPage, totalPages } = this.data;

    if (page < 1 || page > totalPages || page === currentPage) {
      return;
    }

    this.setData({ currentPage: page });
    this.loadFavorites();
  },

  // 跳转到景点详情
  goToDetail(e) {
    const id = e.currentTarget.dataset.id;
    if (id) {
      wx.navigateTo({
        url: `/pages/attraction-detail/attraction-detail?id=${id}`
      });
    }
  },

  // 编辑收藏
  editFavorite(e) {
    const id = e.currentTarget.dataset.id;
    const favorite = this.data.favorites.find(item => item.id === id);
    
    if (favorite) {
      const statusIndex = this.data.visitStatusList.indexOf(favorite.visitStatus || '未游览');
      
      this.setData({
        showEditModal: true,
        editingId: id,
        editNote: favorite.notes || '',
        currentEditStatus: statusIndex >= 0 ? statusIndex : 0
      });
    }
  },

  // 确认删除
  confirmRemove(e) {
    const { id, name } = e.currentTarget.dataset;
    
    wx.showModal({
      title: '确认删除',
      content: `确定要取消收藏"${name}"吗？`,
      confirmText: '确定',
      confirmColor: '#EF4444',
      success: (res) => {
        if (res.confirm) {
          this.removeFavorite(id);
        }
      }
    });
  },

  // 删除收藏
  async removeFavorite(id) {
    const userId = wx.getStorageSync('userId');

    try {
      wx.showLoading({ title: '删除中...' });
      
      await favoriteApi.removeFavorite({
        userId,
        favoriteId: id
      });

      wx.hideLoading();
      wx.showToast({
        title: '已取消收藏',
        icon: 'success'
      });

      // 重新加载
      this.loadFavorites();
      this.loadStats();

    } catch (error) {
      wx.hideLoading();
      console.error('删除收藏失败:', error);
      wx.showToast({
        title: error.message || '删除失败',
        icon: 'none'
      });
    }
  },

  // 编辑状态改变
  onEditStatusChange(e) {
    this.setData({
      currentEditStatus: parseInt(e.detail.value)
    });
  },

  // 笔记输入
  onNoteInput(e) {
    this.setData({
      editNote: e.detail.value
    });
  },

  // 保存笔记
  async saveNote() {
    const { editingId, editNote, currentEditStatus, visitStatusList } = this.data;
    const userId = wx.getStorageSync('userId');

    try {
      wx.showLoading({ title: '保存中...' });

      await favoriteApi.updateFavorite({
        userId,
        favoriteId: editingId,
        visitStatus: visitStatusList[currentEditStatus],
        notes: editNote
      });

      wx.hideLoading();
      wx.showToast({
        title: '保存成功',
        icon: 'success'
      });

      this.closeModal();
      this.loadFavorites();
      this.loadStats();

    } catch (error) {
      wx.hideLoading();
      console.error('保存失败:', error);
      wx.showToast({
        title: error.message || '保存失败',
        icon: 'none'
      });
    }
  },

  // 关闭弹窗
  closeModal() {
    this.setData({
      showEditModal: false,
      editingId: '',
      editNote: '',
      currentEditStatus: 0
    });
  },

  // 跳转到登录页
  goToLogin() {
    wx.navigateTo({
      url: '/pages/login/login'
    });
  },

  // 跳转到景点列表
  goToAttractions() {
    wx.switchTab({
      url: '/pages/attractions/attractions'
    });
  },

  // 阻止事件冒泡（空方法）
  handleActionTap() {
    // 阻止点击操作按钮时触发卡片点击
  },

  handleModalTap() {
    // 阻止点击弹窗内容时关闭弹窗
  }
});
