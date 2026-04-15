// 兴趣调查页面
const recommendationApi = require('../../api/recommendation');
const userApi = require('../../api/user');

Page({
  data: {
    loading: true,
    submitting: false,
    isLoggedIn: false,
    hasSurveyHistory: false,
    surveyHistory: null,
    survey: null,
    currentStep: 0,
    answers: {},
    progress: 0,
    showHistory: false
  },

  // 页面加载时清理数据
  onUnload() {
    this.setData({
      survey: null,
      surveyHistory: null
    });
  },

  onLoad() {
    this.checkLoginStatus();
  },

  onShow() {
    // 每次显示页面时检查登录状态
    this.checkLoginStatus();
  },

  // 检查登录状态
  async checkLoginStatus() {
    const userId = wx.getStorageSync('userId');
    if (!userId) {
      this.setData({ 
        isLoggedIn: false, 
        loading: false 
      });
      return;
    }

    this.setData({ isLoggedIn: true });
    
    // 检查是否有调查历史
    await this.checkSurveyHistory();
  },

  // 检查调查历史
  async checkSurveyHistory() {
    try {
      const result = await recommendationApi.checkSurveyStatus();
      if (result === true) {
        // 有历史记录，加载详情
        const history = await recommendationApi.getMySurvey();
        if (history) {
          console.log('加载到历史记录:', history);
          this.setData({
            hasSurveyHistory: true,
            surveyHistory: history,
            showHistory: false,  // 显示历史结果概览
            loading: false
          }, () => {
            console.log('当前状态:', this.data);
          });
          return;
        } else {
          console.log('没有历史记录数据');
        }
      }
      // 没有历史记录，加载新问卷
      this.loadSurvey();
    } catch (error) {
      console.error('检查调查历史失败:', error);
      // 出错时加载新问卷
      this.loadSurvey();
    }
  },

  // 加载问卷
  async loadSurvey() {
    this.setData({ 
      loading: true,
      showHistory: true,  // 显示问卷内容
      hasSurveyHistory: false,  // 确保不是历史记录状态
      currentStep: 0,
      answers: {},
      progress: 0
    });
    
    try {
      const survey = await recommendationApi.getInterestSurvey();
      // 为多选问题添加选项状态
      if (survey && survey.questions) {
        survey.questions = survey.questions.map(q => {
          if (q.type === 'multi' && q.options) {
            q.optionsWithStatus = q.options.map(opt => ({
              value: opt,
              checked: false
            }));
          }
          return q;
        });
      }
      this.setData({ 
        survey,
        loading: false 
      });
      this.updateProgress();
    } catch (error) {
      console.error('加载问卷失败:', error);
      wx.showToast({
        title: '加载失败',
        icon: 'none'
      });
      this.setData({ loading: false });
    }
  },

  // 跳转到登录页
  goToLogin() {
    wx.navigateTo({
      url: '/pages/login/login'
    });
  },

  // 开始新调查（重新填写）
  startNewSurvey() {
    this.setData({
      hasSurveyHistory: false,
      showHistory: false
    });
    this.loadSurvey();
  },

  // 查看历史结果
  viewHistory() {
    this.setData({ showHistory: true });
  },

  // 返回历史记录概览
  backToHistory() {
    this.setData({ showHistory: false });
  },

  // 单选答案
  onSingleSelect(e) {
    const { questionId } = e.currentTarget.dataset;
    const { value } = e.currentTarget.dataset;
    
    this.setData({
      [`answers.${questionId}`]: value
    }, () => {
      this.updateProgress();
      // 自动进入下一题
      setTimeout(() => {
        this.nextStep();
      }, 300);
    });
  },

  // 多选答案
  onMultiSelect(e) {
    const { questionId, value } = e.currentTarget.dataset;
    const { survey, answers } = this.data;
    const currentValues = answers[questionId] || [];
    
    // 更新答案
    const index = currentValues.indexOf(value);
    let newValues;
    if (index > -1) {
      newValues = currentValues.filter(v => v !== value);
    } else {
      newValues = [...currentValues, value];
    }
    
    // 更新选项状态
    const questionIndex = survey.questions.findIndex(q => q.id === questionId);
    if (questionIndex > -1 && survey.questions[questionIndex].optionsWithStatus) {
      survey.questions[questionIndex].optionsWithStatus = survey.questions[questionIndex].optionsWithStatus.map(opt => ({
        ...opt,
        checked: newValues.includes(opt.value)
      }));
    }
    
    this.setData({
      [`answers.${questionId}`]: newValues,
      survey: { ...survey }
    }, () => {
      this.updateProgress();
    });
  },

  // 更新进度
  updateProgress() {
    const { survey, answers } = this.data;
    if (!survey || !survey.questions) return;
    
    const total = survey.questions.length;
    const answered = Object.keys(answers).filter(key => {
      const val = answers[key];
      return val && (Array.isArray(val) ? val.length > 0 : true);
    }).length;
    
    const progress = Math.round((answered / total) * 100);
    this.setData({ progress });
  },

  // 下一步
  nextStep() {
    const { survey, currentStep } = this.data;
    if (currentStep < survey.questions.length - 1) {
      this.setData({
        currentStep: currentStep + 1
      });
    }
  },

  // 上一步
  prevStep() {
    const { currentStep } = this.data;
    if (currentStep > 0) {
      this.setData({
        currentStep: currentStep - 1
      });
    }
  },

  // 提交问卷
  async submitSurvey() {
    const { answers, submitting } = this.data;
    
    if (submitting) return;

    // 检查是否回答了所有问题
    const { survey } = this.data;
    const unanswered = survey.questions.filter(q => {
      const ans = answers[q.id];
      return !ans || (Array.isArray(ans) && ans.length === 0);
    });

    if (unanswered.length > 0) {
      wx.showModal({
        title: '提示',
        content: `还有 ${unanswered.length} 道题未回答，确定要提交吗？`,
        success: (res) => {
          if (res.confirm) {
            this.doSubmit();
          }
        }
      });
    } else {
      this.doSubmit();
    }
  },

  async doSubmit() {
    this.setData({ submitting: true });
    
    try {
      const result = await recommendationApi.submitInterestSurvey(this.data.answers);

      let history = result;
      if (!history || history === true) {
        try {
          history = await recommendationApi.getMySurvey();
        } catch (err) {
          console.error('提交后拉取历史记录失败:', err);
        }
      }
      
      // 提交成功后，隐藏问卷，显示历史结果概览
      this.setData({ 
        submitting: false,
        surveyHistory: history || null,
        hasSurveyHistory: true,
        showHistory: false  // 显示历史结果概览，隐藏问卷
      });

      wx.showToast({
        title: '提交成功',
        icon: 'success'
      });

      // 更新本地用户信息
      const userInfo = wx.getStorageSync('userInfo') || {};
      const latest = history || result;
      if (latest && typeof latest === 'object') {
        userInfo.interestCategories = latest.interestCategories || [];
        userInfo.interestTags = latest.interestTags || [];
        userInfo.budgetPreference = latest.budgetPreference || 'auto';
        wx.setStorageSync('userInfo', userInfo);
      }

    } catch (error) {
      console.error('提交问卷失败:', error);
      // 如果是401错误，提示登录
      if (error && (error.code === 401 || (error.data && error.data.code === 401))) {
        wx.showToast({
          title: '请先登录',
          icon: 'none'
        });
        this.setData({ isLoggedIn: false });
      } else {
        wx.showToast({
          title: '提交失败',
          icon: 'none'
        });
      }
      this.setData({ submitting: false });
    }
  },

  // 返回上一页
  goBack() {
    wx.navigateBack();
  },

  // 跳转到推荐页面
  goToRecommend() {
    wx.navigateTo({
      url: '/pages/recommend/recommend'
    });
  }
});
