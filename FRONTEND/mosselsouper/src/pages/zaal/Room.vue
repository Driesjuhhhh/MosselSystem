<template>
  <main>
    <HeaderComponent title="Open Bonnen" />
    <v-container class="function-container" fluid fill-height>
      <v-row justify="center">
        <v-col cols="12" sm="10" md="6">
          <v-row class="mb-4" justify="space-between" align="center">
            <v-col cols="7" xs="7" sm="8" md="8">
              <v-text-field
                class="searchBarStijl"
                v-model="searchTerm"
                label="Naam ingeven"
                outlined
                dense
                hide-details
                clearable
                prepend-inner-icon="mdi-magnify"
              />
            </v-col>
            <v-col cols="5" xs="5" sm="4" md="4" class="text-right">
              <v-select
                v-model="sortOption"
                :items="sortOptions"
                label="Sorteren op"
                dense
                outlined
                hide-details
                block
              />
            </v-col>
          </v-row>

          <v-row dense>
            <v-col
              v-for="family in filteredFamilies"
              :key="family.familyName"
              cols="12"
            >
              <v-card
                class="pa-4"
                elevation="2"
                color="white"
                @click="goToDetails(family.id)"
                style="cursor: pointer; border-radius: 12px;"
              >
                <v-row>
                  <v-col cols="8">
                    <div class="text-h6 font-weight-bold">{{ family.familyName }}</div>
                    <div class="text-body-2">Tafel {{ family.tableNumber }}</div>
                  </v-col>
                  <v-col cols="4" class="text-right" align-self="center">
                    <v-chip
                      :color="getStatus(family)"
                      text-color="white"
                      small
                      class="ma-0"
                    >
                      {{ getStatus(family) }}
                    </v-chip>
                  </v-col>
                </v-row>
                <div class="text-right text-caption mt-2">
                  {{ family.arrivedDateTime[3] }}:{{ family.arrivedDateTime[4] }}
                </div>
              </v-card>
            </v-col>
          </v-row>
        </v-col>
      </v-row>
    </v-container>
  </main>
</template>

<script>
import { ref, onMounted, computed } from 'vue';
import HeaderComponent from '@/components/DefaultHeader.vue';
import { useRouter } from 'vue-router';
import ZaalStore from '@/stores/zaal/RoomStore.js';

export default {
  name: 'KassaPage',
  components: { HeaderComponent },
  setup() {
    const router = useRouter();
    const searchTerm = ref('');
    const sortOption = ref('');
    const sortOptions = ['Naam', 'Aankomsttijd'];

    // Fetch families from the store
    const families = ZaalStore.getFamilies();

    onMounted(() => {
      ZaalStore.fetchFamilies();
    });

    const filteredFamilies = computed(() => {
      let result = families.value;

      if (searchTerm.value.trim()) {
        result = result.filter((x) =>
          x.familyName.toLowerCase().includes(searchTerm.value.toLowerCase())
        );
      }

      if (sortOption.value === 'Naam') {
        result = [...result].sort((a, b) => a.familyName.localeCompare(b.familyName));
      } else if (sortOption.value === 'Aankomsttijd') {
        result = [...result].sort((a, b) => new Date(a.arrivedDateTime) - new Date(b.arrivedDateTime));
      }

      return result;
    });

    const getStatus = (family) => {
      if (!family.orders || family.orders.length === 0) {
        return 'klaar';
      }
      return 'Wachtend';
    };

    const goToDetails = (id) => {
      router.push({ name: 'OrderSelected', params: { id } });
    };

    return {
      families,
      goToDetails,
      getStatus,
      searchTerm,
      filteredFamilies,
      sortOption,
      sortOptions,
    };
  },
};
</script>

<style scoped>
main{
  background: #EEEEEE;
  height: 100%;
  width: 100%;
}

.function-container {
  background-color: #EEEEEE;
  display: flex;
  flex-direction: column;
  justify-content: center;
  margin-top: 150px;
  height: 100vh;
  width: 100%;
  max-width: 100%;
}
.searchBarStijl {
  background-color: white;
  border-radius: 8px;
  color: black;
}
.text-right{
  border-radius: 8px;
  color: black;
}

body, html {
  overflow: hidden;
}

h1 {
  font-size: 24px;
  color: #333;
}
</style>
