const userApi = require('../../api/user')
const weatherApi = require('../../api/weather')
const attractionApi = require('../../api/attraction')
const imageUtils = require('../../utils/image')

Page({
  data: {
    attractions: [],
    loading: false,
    hasMore: true,
    page: 1,
    pageSize: 10,
    keyword: '',
    category: '',
    district: '',
    sort: 'popularity_desc',
    categories: ['全部', '历史古迹', '娱乐休闲', '自然风光', '文化体验', '购物美食'],
    districts: ['全部', '澳门半岛', '氹仔', '路环'],
    sorts: [
      { value: 'popularity_desc', label: '热门度降序' },
      { value: 'popularity_asc', label: '热门度升序' },
      { value: 'create_time_desc', label: '最新添加' }
    ]
  },

  onLoad() {
    this.loadAttractions()
  },

  onReachBottom() {
    if (this.data.hasMore && !this.data.loading) {
      this.loadAttractions()
    }
  },

  onPullDownRefresh() {
    this.setData({
      attractions: [],
      page: 1,
      hasMore: true
    })
    this.loadAttractions().then(() => {
      wx.stopPullDownRefresh()
    })
  },

  loadAttractions() {
    if (this.data.loading) return

    this.setData({ loading: true })

    const params = {
      page: this.data.page,
      page_size: this.data.pageSize,
      sort: this.data.sort
    }

    if (this.data.keyword) {
      params.keyword = this.data.keyword
    }

    if (this.data.category && this.data.category !== '全部') {
      params.category = this.data.category
    }

    if (this.data.district && this.data.district !== '全部') {
      params.district = this.data.district
    }

    return attractionApi.getAttractionsPage(params)
      .then(res => {
        const newAttractions = imageUtils.processAttractionsImages(res.list || [])
        
        this.setData({
          attractions: this.data.page === 1 ? newAttractions : [...this.data.attractions, ...newAttractions],
          hasMore: newAttractions.length >= this.data.pageSize,
          loading: false,
          page: this.data.page + 1
        })
      })
      .catch(err => {
        console.error('加载景点失败:', err)
        wx.showToast({
          title: '加载失败',
          icon: 'none'
        })
        this.setData({ loading: false })
      })
  },

  onSearchInput(e) {
    this.setData({ keyword: e.detail.value })
  },

  onSearch() {
    this.setData({
      attractions: [],
      page: 1,
      hasMore: true
    })
    this.loadAttractions()
  },

  onCategoryChange(e) {
    this.setData({
      category: this.data.categories[e.detail.value],
      attractions: [],
      page: 1,
      hasMore: true
    })
    this.loadAttractions()
  },

  onDistrictChange(e) {
    this.setData({
      district: this.data.districts[e.detail.value],
      attractions: [],
      page: 1,
      hasMore: true
    })
    this.loadAttractions()
  },

  onSortChange(e) {
    const sort = this.data.sorts[e.detail.value]
    this.setData({
      sort: sort.value,
      attractions: [],
      page: 1,
      hasMore: true
    })
    this.loadAttractions()
  },

  goToDetail(e) {
    const id = e.currentTarget.dataset.id
    if (id) {
      wx.navigateTo({
        url: `/pages/attraction-detail/attraction-detail?id=${id}`
      })
    }
  }
})