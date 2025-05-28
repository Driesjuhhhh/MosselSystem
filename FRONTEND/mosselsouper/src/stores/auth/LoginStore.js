import { defineStore } from "pinia";
import axios from "axios";
import { BASE_URL } from "@/config/apiConfig";

export const useLoginStore = defineStore("login", {
  state: () => ({
    email: "",
    password: "",
    errorMessage: "",
    isAuthenticated: false,
  }),
  actions: {
    async login() {
      try {
        const response = await axios.post(`${BASE_URL}/users/login`, {
          email: this.email,
          password: this.password,
        });
        const { id, email, username, token, role } = response.data;

        // Save user data to localStorage
        localStorage.setItem("userId", id);
        localStorage.setItem("userEmail", email);
        localStorage.setItem("username", username);
        localStorage.setItem("Role", role);
        localStorage.setItem("token", token);

        this.isAuthenticated = true;
        return { success: true };
      } catch (error) {
        console.error("Login failed:", error);
        if (error.response && error.response.data && error.response.data.message) {
          this.errorMessage = error.response.data.message;
        } else {
          this.errorMessage = "Login failed. Please check your credentials and try again.";
        }
        this.isAuthenticated = false;
        return { success: false };
      }
    },
    logout() {
      // Clear user data from localStorage
      localStorage.clear();
      this.isAuthenticated = false;
    },
  },
});