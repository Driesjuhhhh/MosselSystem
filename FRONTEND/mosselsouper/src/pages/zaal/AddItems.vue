<script setup>
import { ref, onMounted, computed } from 'vue';
import HeaderComponent from "@/components/DefaultHeader.vue";
import roomAddItemsStore from "@/stores/zaal/RoomAddItemsStore.js";
import { useRoute } from "vue-router";
import router from "@/router/index.js";
import { BASE_URL } from "@/config/apiConfig";

const addItemStore = roomAddItemsStore;
const dishes = computed(() => addItemStore.getDishes().value);
const searchDish = ref('');
const route = useRoute();
const quantities = ref({});
const familyId = route.params.id;

const filteredDishes = computed(() => {
  return dishes.value.filter(dish =>
    dish.name.toLowerCase().includes(searchDish.value.toLowerCase())
  );
});

function increaseQuantity(dish) {
  if (!quantities.value[dish.id]) {
    quantities.value[dish.id] = 1;
  } else {
    quantities.value[dish.id]++;
  }
}

function decreaseQuantity(dish) {
  if (quantities.value[dish.id] > 0) {
    quantities.value[dish.id]--;
  }
}

async function saveDishes() {
  const payload = {
    dishes: dishes.value
      .filter(dish => dish.status !== "Verstuurd naar keuken") // Exclude items with this status
      .map(dish => ({
        dishId: dish.id,
        quantity: quantities.value[dish.id] ?? 0,
        remark: "" // Remark to avoid extra requests and use DishOrderRequest
      }))
  };

  console.log(payload);

  try {
    const response = await fetch(`${BASE_URL}/zaal/update/${familyId}`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(payload)
    });

    if (!response.ok) {
      throw new Error('Error saving dishes');
    }

    const data = await response.json();

    console.log("✅ Dishes successfully saved:", data);
    cancelAction();
  } catch (error) {
    console.error("❌ Error saving dishes:", error);
  }
}

function cancelAction() {
  router.back();
}

onMounted(async () => {
  await addItemStore.fetchDishes();
  await addItemStore.fetchOrder(familyId);

  const orderData = addItemStore.getOrder().value;

  if (orderData?.orders) {
    const nameToQuantity = Object.fromEntries(
      orderData.orders
        .filter(orderItem => orderItem.status !== "Verstuurd naar keuken") // Exclude items with this status
        .map(orderItem => [orderItem.name, orderItem.quantity])
    );

    dishes.value.forEach(dish => {
      if (nameToQuantity[dish.name]) {
        quantities.value[dish.id] = nameToQuantity[dish.name];
      }
    });
  }
});
</script>

<template>
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">

  <HeaderComponent title="Open Orders" />
  <v-container class="function-container" fluid fill-height>
    <v-row justify="center">
      <v-col cols="12" sm="10" md="6">
        <v-row class="mb-4" justify="space-between" align="center">
          <v-text-field
            class="searchBarStyle"
            v-model="searchDish"
            label="Search Dish"
            outlined
            dense
            hide-details
            clearable
            prepend-inner-icon="mdi-magnify"
          />
        </v-row>
      </v-col>
    </v-row>

    <v-row>
      <v-col
        v-for="dish in filteredDishes"
        :key="dish.id"
        cols="12"
        md="6"
      >
        <v-card class="dishCard" rounded="lg" elevation="2">
          <v-row no-gutters align="center">
            <v-col>
              <h1 style="padding-left: 10px">{{ dish.name }}</h1>
            </v-col>

            <v-col cols="auto" class="text-center">
              <v-btn style="margin: 5px" icon @click="increaseQuantity(dish)">
                +
              </v-btn>
              <div>{{ quantities[dish.id] ?? 0 }}</div>
              <v-btn style="margin: 5px" icon @click="decreaseQuantity(dish)">
                -
              </v-btn>
            </v-col>
          </v-row>
        </v-card>
      </v-col>
    </v-row>
  </v-container>

  <v-row justify="center" class="saveButtons" no-gutters>
    <v-col class="text-center">
      <v-btn color="primary" class="mx-2" @click="saveDishes">
        Save
      </v-btn>
      <v-btn color="grey" class="mx-2" @click="cancelAction">
        Cancel
      </v-btn>
    </v-col>
  </v-row>
</template>

<style scoped>
main {
  background: #EEEEEE;
  height: 100%;
  width: 100%;
}

.function-container {
  background-color: #EEEEEE;
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding-top: 150px;
  padding-bottom: 100px;
  min-height: 100vh;
}

.searchBarStyle {
  background-color: white;
  border-radius: 8px;
  color: black;
}

.dishCard {
  color: black;
  background: #EEEEEE;
}

.saveButtons {
  position: fixed;
  bottom: 0;
  width: 100%;
  background: white;
  padding-bottom: 16px;
  padding-top: 16px;
  box-shadow: 0 -2px 10px rgba(0, 0, 0, 0.1);
}

h1 {
  font-size: 24px;
  color: #333;
}
</style>
