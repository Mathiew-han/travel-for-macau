const attractionApi = require('../../api/attraction')
const favoriteApi = require('../../api/favorite')
const userApi = require('../../api/user')
const imageUtils = require('../../utils/image')

Page({
  data: {
    attractionId: '',
    attraction: null,
    isFavorite: false,
    loading: true,
    showShare: false
  },

  onLoad(options) {
    const attractionId = options.id
    if (!attractionId) {
      wx.showToast({ title: '景点ID不存在', icon: 'none' })
      setTimeout(() => {
        wx.navigateBack()
      }, 1500)
      return
    }
    this.setData({ attractionId })
    this.loadAttractionDetail()
  },

  onShow() {
    if (this.data.attractionId) {
      this.checkFavoriteStatus()
    }
  },

  async loadAttractionDetail() {
    wx.showLoading({
      title: '加载中...',
      mask: true
    })

    try {
      this.setData({ loading: true })
      let attraction = await attractionApi.getAttractionDetail(this.data.attractionId)

      // 防御性编程：检查返回的数据
      if (!attraction) {
        wx.hideLoading()
        this.setData({ loading: false })
        wx.showToast({ title: '景点数据不存在', icon: 'none' })
        return
      }

      // 使用图片处理工具处理图片
      attraction = imageUtils.processAttractionImages(attraction)

      // 确保其他字段有默认值
      attraction.name = attraction.name || '未命名景点'
      attraction.description = attraction.description || '暂无描述'
      attraction.district = attraction.district || '未知区域'
      attraction.address = attraction.address || '暂无地址'
      attraction.tags = attraction.tags || []
      attraction.popularity = attraction.popularity || 0
      attraction.category = attraction.category || '其他'

      this.setData({ attraction, loading: false })
      wx.setNavigationBarTitle({ title: attraction.name })
      wx.hideLoading()
    } catch (error) {
      console.error('加载景点详情失败:', error)
      wx.hideLoading()
      this.setData({ loading: false })
      wx.showToast({ 
        title: error.message || '加载失败，请重试', 
        icon: 'none',
        duration: 2000
      })
    }
  },

  async checkFavoriteStatus() {
    try {
      const userInfo = userApi.getUserInfo()
      if (!userInfo || !userInfo.id) return

      const favorites = await favoriteApi.getFavorites({
        userId: userInfo.id,
        page: 1,
        pageSize: 100
      })

      const isFavorite = favorites.list.some(f => f.attractionId === this.data.attractionId)
      this.setData({ isFavorite })
    } catch (error) {
      console.error('检查收藏状态失败:', error)
    }
  },

  async toggleFavorite() {
    try {
      const userInfo = userApi.getUserInfo()
      if (!userInfo || !userInfo.id) {
        wx.showToast({ title: '请先登录', icon: 'none' })
        wx.navigateTo({ url: '/pages/login/login' })
        return
      }

      if (this.data.isFavorite) {
        await favoriteApi.removeFavorite(userInfo.id, this.data.attractionId)
        this.setData({ isFavorite: false })
        wx.showToast({ title: '已取消收藏', icon: 'success' })
      } else {
        await favoriteApi.addFavorite({
          userId: userInfo.id,
          attractionId: this.data.attractionId
        })
        this.setData({ isFavorite: true })
        wx.showToast({ title: '已收藏', icon: 'success' })
      }
    } catch (error) {
      console.error('操作收藏失败:', error)
      wx.showToast({ title: '操作失败', icon: 'none' })
    }
  },

  openLocation() {
    if (!this.data.attraction || !this.data.attraction.latitude) {
      wx.showToast({ title: '暂无位置信息', icon: 'none' })
      return
    }
    wx.openLocation({
      latitude: this.data.attraction.latitude,
      longitude: this.data.attraction.longitude,
      name: this.data.attraction.name,
      address: this.data.attraction.address
    })
  },

  makePhoneCall() {
    if (!this.data.attraction || !this.data.attraction.contactPhone) {
      wx.showToast({ title: '暂无电话信息', icon: 'none' })
      return
    }
    wx.makePhoneCall({
      phoneNumber: this.data.attraction.contactPhone
    })
  },

  openWebsite() {
    if (!this.data.attraction || !this.data.attraction.website) {
      wx.showToast({ title: '暂无网站信息', icon: 'none' })
      return
    }
    wx.navigateTo({
      url: `/pages/webview/webview?url=${encodeURIComponent(this.data.attraction.website)}`
    })
  },

  // 打开地图导航
  openMap() {
    if (!this.data.attraction) return;
    const { longitude, latitude, name, address } = this.data.attraction;
    if (!longitude || !latitude) {
      wx.showToast({
        title: '暂无位置信息',
        icon: 'none'
      });
      return;
    }
    wx.openLocation({
      longitude,
      latitude,
      name,
      address,
      scale: 18
    });
  },

  previewImages(e) {
    if (!this.data.attraction) {
      wx.showToast({ title: '景点数据不存在', icon: 'none' })
      return
    }

    const current = e.currentTarget.dataset.url
    
    // 构建图片数组，优先使用 images，其次使用 image
    let images = []
    if (this.data.attraction.images && Array.isArray(this.data.attraction.images)) {
      images = this.data.attraction.images.filter(img => img)
    }
    if (images.length === 0 && this.data.attraction.image) {
      images = [this.data.attraction.image]
    }

    if (images.length === 0) {
      wx.showToast({ title: '暂无图片', icon: 'none' })
      return
    }

    // 所有图片都已经是完整的URL，直接使用
    wx.previewImage({
      current: current || images[0],
      urls: images
    })
  },

  onShareAppMessage() {
    if (!this.data.attraction) return {}
    
    // 获取分享图片
    let shareImage = ''
    if (this.data.attraction.images && Array.isArray(this.data.attraction.images) && this.data.attraction.images.length > 0) {
      shareImage = this.data.attraction.images[0]
    } else if (this.data.attraction.image) {
      shareImage = this.data.attraction.image
    }

    return {
      title: this.data.attraction.name || '澳门景点推荐',
      path: `/pages/attraction-detail/attraction-detail?id=${this.data.attractionId}`,
      imageUrl: shareImage || ''
    }
  },

  onShareTimeline() {
    if (!this.data.attraction) return {}
    
    // 获取分享图片
    let shareImage = ''
    if (this.data.attraction.images && Array.isArray(this.data.attraction.images) && this.data.attraction.images.length > 0) {
      shareImage = this.data.attraction.images[0]
    } else if (this.data.attraction.image) {
      shareImage = this.data.attraction.image
    }

    return {
      title: this.data.attraction.name || '澳门景点推荐',
      imageUrl: shareImage || ''
    }
  },

  // 跳转到路线规划
  goToRoutePlan() {
    if (!this.data.attraction) return;
    const attraction = this.data.attraction;
    
    // 保存当前景点到本地存储，供路线规划页面使用
    wx.setStorageSync('selectedAttractionForRoute', {
      id: attraction.id,
      name: attraction.name,
      longitude: attraction.longitude,
      latitude: attraction.latitude,
      address: attraction.address
    });
    
    wx.navigateTo({
      url: '/pages/route-plan/route-plan'
    });
  }
})