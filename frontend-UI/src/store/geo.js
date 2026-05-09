import { defineStore } from 'pinia';

export const useGeoStore = defineStore('geo', {
  state: () => ({
    companyData: '',
    selectedQuestions: [],
    selectedArticles: [],
    canteenLibrary: [], // 食堂素材库
    user: null, // 当前登录用户信息
    token: localStorage.getItem('token') || null, // 认证token
  }),
  actions: {
    setCompanyData(data) {
      this.companyData = data;
    },
    setSelectedQuestions(questions) {
      this.selectedQuestions = questions;
    },
    setSelectedArticles(articles) {
      this.selectedArticles = articles;
    },
    addToCanteen(articles) {
      articles.forEach(art => {
        // 避免重复添加
        if (!this.canteenLibrary.find(item => item.id === art.id)) {
          this.canteenLibrary.push({
            ...art,
            checked: false,
            addedAt: new Date().toLocaleString()
          });
        }
      });
    },
    removeFromCanteen(ids) {
      this.canteenLibrary = this.canteenLibrary.filter(item => !ids.includes(item.id));
    },
    updateCanteenArticle(id, updatedArt) {
      const index = this.canteenLibrary.findIndex(item => item.id === id);
      if (index > -1) {
        this.canteenLibrary[index] = { ...this.canteenLibrary[index], ...updatedArt };
      }
    },
    // 登录相关方法
    login(userData, token) {
      this.user = userData;
      this.token = token;
      localStorage.setItem('token', token);
      localStorage.setItem('user', JSON.stringify(userData));
    },
    logout() {
      this.user = null;
      this.token = null;
      localStorage.removeItem('token');
      localStorage.removeItem('user');
    },
    // 初始化时从localStorage恢复用户信息
    initAuth() {
      const token = localStorage.getItem('token');
      const userStr = localStorage.getItem('user');
      if (token && userStr) {
        this.token = token;
        this.user = JSON.parse(userStr);
      }
    },
    // 检查是否已登录
    isAuthenticated() {
      return !!this.token;
    }
  },
});
