<template>
  <div class="header">
    <!-- Left: Logo -->
    <img src="../assets/chiro_logo.png" alt="Logo" class="logo" @click="$router.push('/login')" />

    <!-- Center: Fully Centered Title -->
    <div class="title">
      Chiro Wilduraantjes {{ title }}
    </div>

    <!-- Right: Clear Local Storage Button -->
    <v-btn color="red" class="clear-button" @click="redirectToExternal">Home</v-btn>
  </div>
</template>

<script>
export default {
  data() {
    return {
      title: '- ' + this.$attrs.title || ''
    };
  },
  methods: {
    redirectToExternal() {
      window.location.href = 'https://chirowilduraantjes.be/';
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

.clear-button {
  margin-left: auto;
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

