<script setup>
import { useOrderPageStore } from "@/stores/bestelformulier/OrderPageStore.js";
import HeaderComponent from "@/components/OrderHeader.vue";
import { onMounted } from "vue";

const orderPageStore = useOrderPageStore();

onMounted(() => {
  orderPageStore.fetchData();
});
</script>

<template>
  <HeaderComponent title="Bestelformulier" />
  <v-container class="order-container">
    <v-row align="center" justify="center">
      <v-col cols="12" sm="10" md="8">
        <v-card class="pa-4 pa-md-10 mt-4 mt-md-10" color="white">
          <v-row>
            <v-col cols="12">
              <v-card-title class="text-left">Mosselsouper</v-card-title>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="custom-card" cols="12" md="8">
              <v-card-title class="text-h5 font-weight-bold">Bestellingsoverzicht</v-card-title>
              <v-form @submit.prevent="orderPageStore.submitForm">
                <v-row>
                  <v-col cols="6">
                    <v-text-field
                      v-model="orderPageStore.form.lastName"
                      label="Familienaam"
                      outlined
                      dense
                    ></v-text-field>
                  </v-col>
                  <v-col cols="6">
                    <v-autocomplete
                      v-model="orderPageStore.form.time"
                      :items="orderPageStore.times"
                      label="Wij komen:"
                      outlined
                      dense
                    ></v-autocomplete>
                  </v-col>
                </v-row>

                <v-divider class="mb-4"></v-divider>

                <v-row>
                  <v-col cols="6">
                    <v-card flat class="pa-3 custom-card">
                      <v-card-title class="text-h6">Volwassenen:</v-card-title>
                      <v-text-field
                        v-for="(dish, index) in orderPageStore.adultDishes"
                        :key="'adult-' + index"
                        v-model.number="dish.quantity"
                        type="number"
                        min="0"
                        :label="`${dish.name} (€${dish.price.toFixed(2)})`"
                        outlined
                        dense
                        class="mb-2"
                      ></v-text-field>
                    </v-card>
                  </v-col>

                  <v-col cols="6">
                    <v-card flat class="pa-3 custom-card">
                      <v-card-title class="text-h6">Kinderen:</v-card-title>
                      <v-text-field
                        v-for="(dish, index) in orderPageStore.childDishes"
                        :key="'child-' + index"
                        v-model.number="dish.quantity"
                        type="number"
                        min="0"
                        :label="`${dish.name} (€${dish.price.toFixed(2)})`"
                        outlined
                        dense
                        class="mb-2"
                      ></v-text-field>
                    </v-card>
                  </v-col>
                </v-row>
              </v-form>
            </v-col>
            <v-col cols="12" md="4">
              <v-card class="pa-4 custom-summary">
                <v-card-title class="text-h6 font-weight-bold">Bestellingsoverzicht</v-card-title>
                <v-list class="custom-card">
                  <v-list-item
                    v-for="dish in orderPageStore.dishes.filter((d) => d.quantity > 0)"
                    :key="dish.id"
                  >
                    <v-list-item-content>
                      <v-list-item-title>{{ dish.name }}</v-list-item-title>
                      <v-list-item-subtitle>Aantal: {{ dish.quantity }}</v-list-item-subtitle>
                      <v-list-item-subtitle>
                        Prijs: €{{ dish.price * dish.quantity }}
                      </v-list-item-subtitle>
                    </v-list-item-content>
                  </v-list-item>
                </v-list>
                <v-divider class="my-3"></v-divider>
                <v-card-subtitle class="text-h6 font-weight-bold">
                  Totaal: €{{ orderPageStore.totalAmount }}
                </v-card-subtitle>
                <v-btn color="#04305f" block class="mt-4" @click="orderPageStore.submitForm">
                  Bestel →
                </v-btn>
              </v-card>
            </v-col>
          </v-row>
        </v-card>
      </v-col>
    </v-row>
    <v-snackbar v-model="orderPageStore.showSuccess" color="green" bottom right timeout="5000">
      Bestelling geslaagd!
    </v-snackbar>
    <v-snackbar v-model="orderPageStore.showError" color="red" bottom right timeout="5000">
      {{ orderPageStore.errorMessage }}
    </v-snackbar>
  </v-container>
</template>

<style scoped>
body,
html {
  overflow: auto;
}

.order-container {
  background-color: white;
  display: flex;
  padding-top: 80px;
  flex-direction: column;
  justify-content: flex-start;
  min-height: 100vh;
  width: 100%;
  max-width: 100%;
}

.custom-card {
  background-color: #fafaf5;
  border-radius: 12px;
  color: black;
}

.custom-summary {
  background-color: #fafaf5;
  border-radius: 12px;
  color: black;
}
</style>
