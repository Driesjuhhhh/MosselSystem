<template>
  <div class="header">
    <!-- Left: Logo -->
    <img src="../assets/chiro_logo.png" alt="Logo" class="logo" @click="$router.push('/functie')" />

    <!-- Center: Fully Centered Title -->
    <div class="title">
      Chiro Wilduraantjes {{ title }}
    </div>

    <!-- Right: User Info and History Button -->
    <div class="userinfo">
      <div class="profile-details">
        <span class="username">{{ username }}</span>
        <span class="role">{{ role }}</span>
      </div>
      <v-btn color="red" @click="$router.push('/keukenverantwoordelijke')" class="clear-button">Keuken verantwoordelijke</v-btn>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      title: '- ' + this.$attrs.title || '',
      username: '',
      role: ''
    };
  },
  mounted() {
    // Retrieve username and role from localStorage
    this.username = localStorage.getItem('username') || '';
    this.role = localStorage.getItem('Role') || '';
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
  cursor: pointer;
}

.title {
  flex-grow: 1;
  text-align: center;
  color: red;
  font-size: 24px;
}

.userinfo {
  display: flex;
  align-items: center;
  margin-left: auto;
  font-size: 16px;
  color: black;
}

.avatar {
  height: 40px;
  width: 40px;
  border-radius: 50%;
  margin-right: 8px;
}

.profile-details {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  margin-right: 16px;
}

.username {
  font-weight: bold;
}

.role {
  font-size: 14px;
  color: gray;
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

