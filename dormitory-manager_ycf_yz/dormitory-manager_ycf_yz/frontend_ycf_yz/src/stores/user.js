import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    userId: null,
    username: null,
    role: null,
    token: null
  }),

  getters: {
    isLoggedIn: (state) => !!state.token,
    isStudent: (state) => state.role === 'student',
    isAdmin: (state) => state.role === 'admin'
  },

  actions: {
    setUser(userData) {
      this.userId = userData.student_id_ycf_yz || null;
      this.username = userData.name_ycf_yz || userData.username_ycf_yz || null;
      this.role = userData.role_ycf_yz || userData.role || null;
      this.token = userData.token || null;
    },

    clearUser() {
      this.userId = null
      this.username = null
      this.role = null
      this.token = null
    }
  },

  persist: {
    enabled: true,
    strategies: [
      {
        key: 'user',
        storage: localStorage
      }
    ]
  }
}) 