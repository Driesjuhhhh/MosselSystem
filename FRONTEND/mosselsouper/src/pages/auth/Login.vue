<template>
  <HeaderComponent title="Login" />
  <v-container class="login-container" fluid fill-height>
    <v-row align="center" justify="center">
      <v-col cols="12" sm="8" md="4">
        <v-card class="pa-5" color="#fafaf5">
          <v-card-title class="text-center">Login</v-card-title>
          <v-form @submit.prevent="handleLogin">
            <v-text-field
              v-model="email"
              label="Email"
              type="email"
              required
            ></v-text-field>
            <v-text-field
              v-model="password"
              :type="showPassword ? 'text' : 'password'"
              label="Password"
              required
            >
              <template v-slot:append-inner>
                <v-icon @click="togglePasswordVisibility" class="mr-2">
                  {{ showPassword ? 'mdi-eye-off' : 'mdi-eye' }}
                </v-icon>
              </template>
            </v-text-field>
            <v-alert v-if="errorMessage" type="error" dismissible>
              {{ errorMessage }}
            </v-alert>
            <v-row justify="center" class="mt-4">
              <v-col cols="12">
                <v-btn type="submit" color="red" block>Login</v-btn>
              </v-col>
            </v-row>
          </v-form>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script>
import { useLoginStore } from "@/stores/auth/LoginStore";
import HeaderComponent from "@/components/LoginHeader.vue";

export default {
  components: {
    HeaderComponent,
  },
  data() {
    return {
      showPassword: false,
    };
  },
  computed: {
    email: {
      get() {
        return this.loginStore.email;
      },
      set(value) {
        this.loginStore.email = value;
      },
    },
    password: {
      get() {
        return this.loginStore.password;
      },
      set(value) {
        this.loginStore.password = value;
      },
    },
    errorMessage() {
      return this.loginStore.errorMessage;
    },
  },
  methods: {
    togglePasswordVisibility() {
      this.showPassword = !this.showPassword;
    },
    async handleLogin() {
      const result = await this.loginStore.login();
      if (result.success) {
        this.$router.push({ path: "/functie", query: { success: true } });
      }
    },
  },
  setup() {
    const loginStore = useLoginStore();
    return { loginStore };
  },
};
</script>

<style scoped>
.login-container {
  background-color: white;
  display: flex;
  flex-direction: column;
  justify-content: center;
  height: 100vh;
  width: 100%;
  max-width: 100%;
}

body, html {
  overflow: hidden;
}
</style>
