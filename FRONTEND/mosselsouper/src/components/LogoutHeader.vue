<template>
  <div class="header">
    <!-- Left: Logo -->
    <img src="../assets/chiro_logo.png" alt="Logo" class="logo" @click="$router.push('/functie')" />

    <!-- Center: Fully Centered Title -->
    <div class="title">
      Chiro Wilduraantjes {{ title }}
    </div>

    <!-- Right: Admin Button (conditionally rendered) -->
    <v-btn v-if="Role === 'ADMIN'" color="blue" @click="$router.push('/admin')" class="admin-button">
      Admin
    </v-btn>

    <!-- Right: Clear Local Storage Button -->
    <v-btn color="red" @click="clearLocalStorage" class="clear-button">afmelden</v-btn>
  </div>
</template>

<script>
export default {
  data() {
    return {
      title: '- ' + this.$attrs.title || '',
      Role: localStorage.getItem('Role') // Retrieve the user's role from localStorage
    };
  },
  methods: {
    clearLocalStorage() {
      localStorage.clear();
      this.$router.push('/');
    }
  }
};
</script>

<style scoped>
.header {
  display: flex;
  align-items: center;
  background-color: white;
  padding: 16px;
  position: fixed;
  top: 0;
  width: 100%;
  z-index: 1000;
}

.logo {
  height: 80px;
  width: 80px;
}

.title {
  flex-grow: 1;
  text-align: center;
  color: red;
  font-size: 24px;
}

.admin-button {
  margin-left: auto;
  margin-right: 16px;
  padding: 8px 16px;
  background-color: blue;
  color: white;
  border: none;
  cursor: pointer;
}

.admin-button:hover {
  background-color: darkblue;
}

.clear-button {
  padding: 8px 16px;
  background-color: red;
  color: white;
  border: none;
  cursor: pointer;
}

.clear-button:hover {
  background-color: darkred;
}

@media (max-width: 600px) {
  .title {
    display: none;
  }
  .logo {
    height: 48px;
    width: 48px;
  }
}
</style>

