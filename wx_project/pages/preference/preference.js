const userApi = require('../../api/user');

Page({
  data: {
    loading: false,
    categoryOptions: [
      { label: '历史文化', value: '历史文化' },
      { label: '观光娱乐', value: '观光娱乐' },
      { label: '休闲购物', value: '休闲购物' },
      { label: '休闲度假', value: '休闲度假' },
      { label: '教育娱乐', value: '教育娱乐' },
      { label: '文化艺术', value: '文化艺术' },
      { label: '宗教文化', value: '宗教文化' },
      { label: '公园', value: '公园' }
    ],
    tagOptions: [
      { label: '博物馆', value: '博物馆' },
      { label: '美食', value: '美食' },
      { label: '购物', value: '购物' },
      { label: '亲子', value: '亲子' },
      { label: '夜景', value: '夜景' },
      { label: '拍照', value: '拍照' },
      { label: '艺术', value: '艺术' },
      { label: '自然', value: '自然' },
      { label: '历史', value: '历史' },
      { label: '刺激', value: '刺激' }
    ],
    budgetOptions: [
      { label: '自动', value: 'auto' },
      { label: '经济', value: 'low' },
      { label: '适中', value: 'medium' },
      { label: '高端', value: 'high' }
    ],
    selectedCategories: [],
    selectedTags: [],
    selectedBudget: 'auto'
  },

  onLoad() {
    this.loadPreferences();
  },

  async loadPreferences() {
    try {
      this.setData({ loading: true });
      const userInfo = await userApi.getCurrentUser();
      const categories = userInfo.interestCategories || [];
      const tags = userInfo.interestTags || [];
      const budgetPreference = userInfo.budgetPreference || 'auto';

      this.setData({
        selectedCategories: categories,
        selectedTags: tags,
        selectedBudget: budgetPreference
      });
      this.refreshCheckedOptions();
    } catch (error) {
      console.error('加载偏好失败:', error);
    } finally {
      this.setData({ loading: false });
    }
  },

  refreshCheckedOptions() {
    const categories = this.data.selectedCategories;
    const tags = this.data.selectedTags;
    this.setData({
      categoryOptions: this.data.categoryOptions.map(item => ({
        ...item,
        checked: categories.includes(item.value)
      })),
      tagOptions: this.data.tagOptions.map(item => ({
        ...item,
        checked: tags.includes(item.value)
      }))
    });
  },

  onCategoryChange(e) {
    this.setData({ selectedCategories: e.detail.value });
    this.refreshCheckedOptions();
  },

  onTagChange(e) {
    this.setData({ selectedTags: e.detail.value });
    this.refreshCheckedOptions();
  },

  onBudgetChange(e) {
    this.setData({ selectedBudget: e.detail.value });
  },

  async savePreferences() {
    const userId = wx.getStorageSync('userId');
    if (!userId) {
      wx.showToast({ title: '请先登录', icon: 'none' });
      return;
    }

    try {
      this.setData({ loading: true });
      await userApi.updatePreferences({
        categories: this.data.selectedCategories,
        tags: this.data.selectedTags,
        budgetPreference: this.data.selectedBudget
      });

      const userInfo = wx.getStorageSync('userInfo') || {};
      userInfo.interestCategories = this.data.selectedCategories;
      userInfo.interestTags = this.data.selectedTags;
      userInfo.budgetPreference = this.data.selectedBudget;
      wx.setStorageSync('userInfo', userInfo);

      wx.showToast({ title: '已保存', icon: 'success' });
      wx.navigateBack();
    } catch (error) {
      console.error('保存偏好失败:', error);
      wx.showToast({ title: '保存失败', icon: 'none' });
    } finally {
      this.setData({ loading: false });
    }
  }
});
