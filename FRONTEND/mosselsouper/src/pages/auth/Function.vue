<template>
  <HeaderComponent title="Functie kiezer" />
  <v-container class="function-container" fluid fill-height v-if="isAuthenticated">
    <v-row align="center" justify="center">
      <v-col cols="12" sm="10" md="8">
        <v-card class="pa-4 pa-md-10 mt-4 mt-md-10" color="#fafaf5">
          <v-row>
            <v-col cols="12">
              <v-card-title class="text-left">Kies uw functie</v-card-title>
            </v-col>
          </v-row>
          <v-row>
            <v-col cols="12" sm="6">
              <v-btn color="#04305f" block class="large-btn" @click="navigateTo('zaal')">Zaalverantwoordelijke</v-btn>
            </v-col>
            <v-col cols="12" sm="6">
              <v-btn color="#04305f" block class="large-btn" @click="navigateTo('kassa')">Kassa</v-btn>
            </v-col>
          </v-row>
          <v-row>
            <v-col cols="12" sm="6">
              <v-btn color="#04305f" block class="large-btn" @click="navigateTo('keuken')">Keuken</v-btn>
            </v-col>
            <v-col cols="12" sm="6">
              <v-btn color="#04305f" block class="large-btn" @click="navigateTo('keukenverantwoordelijke')">Keukenverantwoordelijke</v-btn>
            </v-col>
          </v-row>
        </v-card>
      </v-col>
    </v-row>
    <v-snackbar v-model="showSuccess" color="green" bottom right timeout="5000">
      Inloggen succesvol!
    </v-snackbar>
  </v-container>
</template>

<script>
import HeaderComponent from "@/components/LogoutHeader.vue"; // Import the header component

export default {
  components: {
    HeaderComponent, // Register the header component
  },
  data() {
    return {
      isAuthenticated: true,
      showSuccess: false,
    };
  },
  beforeMount() {
    if (!localStorage.getItem('token')) {
      this.isAuthenticated = false;
      this.$router.push('/');
    } else if (this.$route.query.success) {
      this.showSuccess = true;
    }
  },
  methods: {
    navigateTo(page) {
      this.$router.push({ name: page });
    }
  }
};
</script>

<style scoped>
.function-container {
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

.large-btn {
  padding: 40px 60px; /* Adjusted padding for better responsiveness */
  font-size: 16px; /* Adjusted font size for better responsiveness */
}

@media (min-width: 600px) {
  .large-btn {
    padding: 80px 120px; /* Larger padding for larger screens */
    font-size: 18px; /* Larger font size for larger screens */
  }
}

@media (max-width: 600px) {
  .v-card {
    margin-top: 100px !important; /* Even more margin top for mobile */
  }
}
</style>
