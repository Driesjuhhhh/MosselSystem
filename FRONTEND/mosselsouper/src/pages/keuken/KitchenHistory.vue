<template>
  <HeaderComponent title="Keuken historie" />
  <v-container class="function-container" fluid fill-height>
    <v-row align="center" justify="center">
      <v-col cols="12" sm="10" md="8">

        <v-row class="searchBar">
          <v-col cols="12">
            <v-row>
              <span class="naamStijl">Naam:</span>
              <v-text-field
                class="searchBarStijl"
                v-model="kitchenHistoryStore.searchTerm"
                label="naam ingeven"
                outlined
                dense
              />
              <v-btn class="buttonStijl" @click="kitchenHistoryStore.searchTerm = ''" height="50px">
                Zoek
              </v-btn>
            </v-row>
          </v-col>
        </v-row>

        <v-card class="pa-4 pa-md-10 mt-4 mt-md-10" color="#fafaf5" style="width: 100%">
          <v-col cols="12" v-for="family in kitchenHistoryStore.filteredFamilies" :key="family.familyName">
            <v-row
              class="family-row"
              align="center"
              no-gutters
            >
              <!-- Blue label -->
              <div class="family-label">Naam:</div>

              <!-- Family name -->
              <div class="family-name">{{ family.familyName }}</div>

              <!-- Button -->
              <v-btn
                v-if="canEdit"
                class="family-button"
                @click="restoreOrder(family.id)"
              >
                Herstellen
              </v-btn>
            </v-row>
          </v-col>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script setup>
import { useKitchenHistoryStore } from "@/stores/keuken/KitchenHistoryStore.js";
import HeaderComponent from "@/components/HistoryHeader.vue";
import { onMounted } from "vue";
import { useRouter } from "vue-router";

const kitchenHistoryStore = useKitchenHistoryStore();
const router = useRouter();

onMounted(() => {
  kitchenHistoryStore.fetchFamilies();
});

const restoreOrder = (id) => {
    kitchenHistoryStore.restoreFamily(id);
};

const userRole = localStorage.getItem("Role");
const canEdit = userRole === "ADMIN" || userRole === "KEUKENVERANTW";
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

.v-col > .v-row {
  /* Draw a light border & rounding around the row */
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-bottom: 1rem;
  overflow: hidden;
  /* Align items on a single horizontal row */
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.naamStijl {
  background-color: #04305F;
  color: #fff;
  height: 50px;
  font-weight: bold;
  padding: 0.75rem 1rem;
  /* Keep the text on one line and give it a little width */
  white-space: nowrap;
}
.buttonStijl {
  background-color: #2C2C2C;
  color: #fff;
  font-weight: bold;
  padding: 0.75rem 1rem;
  /* Keep the text on one line and give it a little width */
  white-space: nowrap;
}
.searchBarStijl{
  height: 50px;
  background-color: #fafaf5;
}
.family-row {
  display: flex;
  align-items: center;
  /* Light border & rounding to mimic a “row” look */
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-bottom: 0.75rem;
  overflow: hidden;
}

/* Dark-blue label */
.family-label {
  background-color: #04305F;
  color: #fff;
  height: 50px;
  font-weight: bold;
  padding: 0.75rem 1rem;
  white-space: nowrap; /* Keep “Naam:” on one line */
}

/* The family name is left-aligned and “grows” to fill space */
.family-name {
  flex: 1;
  padding: 0.75rem 1rem;  /* spacing to match the label’s padding */
  text-align: left;       /* left-align the text */
}

/* Black button on the far right */
.family-button {
  background-color: #2C2C2C !important;
  color: #fff !important;
  text-transform: none !important; /* keep text as typed */
  border-radius: 4px !important;
  box-shadow: none !important;
  padding: 0.75rem 1rem;
  margin-right: 5px;

}
.searchBar{
  justify-self: center;
  width: 100%;
  background-color: #fafaf5;
  height: 50px;
  color: #2C2C2C;

}

h1 {
  font-size: 24px;
  color: #333;
}
</style>
