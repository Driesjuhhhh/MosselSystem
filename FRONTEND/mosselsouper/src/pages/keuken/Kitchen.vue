<template>
  <HeaderComponent title="Keuken" />
  <v-container class="function-container no-padding" fluid fill-height>
    <v-row dense>
      <div v-if="!kitchenStore.families.length" class="text-center">
        Geen families gevonden.
      </div>
      <v-col
        v-for="(family, index) in familiesWithElapsedTime"
        :key="index"
        cols="12"
        sm="6"
        md="3"
        class="d-flex justify-center"
      >
        <v-card class="pa-4 card-fixed-size" color="#fafaf5" outlined>
          <div class="family-name font-weight-bold">
            {{ family.familyName }}
          </div>
          <div class="mussel-info mt-2">
            Aantal mosselen: {{ family.musselAmount|| 0 }}
          </div>
          <div
            v-if="family.musselTimerStart"
            class="mussel-timer mt-4"
            :style="{ fontSize: '28px', fontWeight: 'bold' }"
          >
            {{ family.musselElapsedTime }}
          </div>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script>
import { computed, onMounted, onUnmounted, ref } from "vue";
import { useKitchenStore } from "@/stores/keuken/KitchenManagerStore.js";
import HeaderComponent from "@/components/DefaultHeader.vue";

export default {
  components: {
    HeaderComponent,
  },
  setup() {
    const kitchenStore = useKitchenStore();
    const fetchInterval = ref(null);

    // Fetch families on component mount
    onMounted(() => {
      kitchenStore.fetchFamilies();

      kitchenStore.startAutoRefresh();
    });

    // Clear interval on component unmount
    onUnmounted(() => {
      clearInterval(fetchInterval.value);
    });

    // Gebruik alleen filter, geen map!
    const familiesWithElapsedTime = computed(() =>
      kitchenStore.families.filter(
        (family) => family.musselTimerStart !== null && family.musselAmount > 0
      )
    );

    return {
      kitchenStore,
      familiesWithElapsedTime,
    };
  },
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
  margin-top: 100px;
}

.card-fixed-size {
  width: 250px; /* Vaste breedte */
  height: 200px; /* Vaste hoogte */
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  border: 1px solid #ccc; /* Grijze border van 1px */
  border-radius: 4px; /* Optioneel: afgeronde hoeken */
}

.family-name {
  font-size: 20px;
}

.mussel-info {
  font-size: 16px;
  color: #555;
}

.mussel-timer {
  font-size: 18px;
  color: #000;
}
</style>
