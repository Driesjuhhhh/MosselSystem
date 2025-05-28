<template>
  <HeaderComponent title="Keukenverantwoordelijke" />
  <v-container class="function-container" fluid>
    <v-row>
      <v-col cols="12">
        <h1 class="mb-6">Keukenverantwoordelijke Overzicht</h1>
      </v-col>
    </v-row>

    <v-row dense  v-for="(family, index) in kitchenStore.families" :key="index">
      <v-col cols="12">
        <v-card class="pa-4" color="#FAFAF5" outlined>
          <v-row>
            <!-- Familie info & Knoppen -->
            <v-col cols="12" sm="4" md="3" lg="2">

            <v-row>
                <!-- LINKSE KANT: Naam, Tijd, Play -->
                <v-col cols="6" class="d-flex flex-column align-start align-sm-center text-sm-center">
                  <!-- Familie naam -->
                  <div class="familyName font-weight-bold mb-2">
                    {{ family.familyName }}
                  </div>
                    <div class="mb-4">
                    Tafel: {{ family.tableNumber }}
                    </div>

                    <!-- Tijd -->
                    <div
                      :style="{
                        backgroundColor: family.timerColor,
                        color: '#4a2905',
                        fontSize: '28px',
                        fontWeight: 'bold',
                        padding: '8px 16px',
                        borderRadius: '4px',
                        marginBottom: '5px',
                      }"
                    >
                    {{ family.elapsedTime }}
                    </div>
                  <div>
                    Timer:
                  </div>
                  <!-- Mossel timer tijdweergave -->
                  <div
                    v-if="canEdit"
                    :style="{
                      color: '#000',
                      fontSize: '28px',
                      fontWeight: 'bold',
                      padding: '8px 16px',
                      borderRadius: '4px',
                      marginBottom: '6px',
                    }"
                  >
                    {{ family.musselElapsedTime }}
                  </div>

                  <!-- Play knop: alleen voor ADMIN of KEUKENVERANTW -->
                  <v-btn
                    v-if="canEdit && family.musselAmount == 0"
                    color="#007aff"
                    class="white--text"
                    rounded
                    large
                    block
                    @click="startMusselTimerDialog(family.id)"
                  >
                    start
                  </v-btn>

                  <!-- Stop knop: alleen voor ADMIN of KEUKENVERANTW -->
                  <v-btn
                    v-if="canEdit && family.musselAmount > 0"
                    color="#d5211e"
                    class="white--text"
                    rounded
                    large
                    block
                    @click="stopMusselTimer(family.id)"
                  >
                    stop
                  </v-btn>
                </v-col>

                <!-- RECHTER KANT: + / - knoppen -->
                <v-col cols="6" class="d-flex flex-column align-center justify-center">
                  <v-btn
                    v-if="canEdit"
                    icon class="mb-2"
                    @click="incrementPrepared(family.id)"
                    style="background-color: #002b5c; color: white; border-radius: 12px; width: 48px; height: 48px;"
                  >
                    <v-icon>mdi-plus</v-icon>
                  </v-btn>
                  <v-btn
                    v-if="canEdit"
                    icon
                    @click="decrementPrepared(family.id)"
                    style="background-color: #d5211e; color: white; border-radius: 12px; width: 48px; height: 48px;"
                  >
                    <v-icon>mdi-minus</v-icon>
                  </v-btn>
                </v-col>

            </v-row>
            </v-col>

            <!-- Gerechten, notities, verzendstatus -->
            <v-col cols="12" sm="8" md="9" lg="10">
              <v-row>
                <v-col cols="4" class="font-weight-bold">Gerecht(en)</v-col>
                <v-col cols="4" class="font-weight-bold">Notities</v-col>
                <v-col cols="4" class="font-weight-bold">Status</v-col>
              </v-row>



              <v-row
                v-for="(order, oIndex) in family.orderItems.filter(o => !o.consumptionbon)"
                :key="oIndex"
                class="py-1"
              >
                <v-col cols="4">
                  <span
                    v-if="canEdit"
                    :class="{ 'selected-order': isOrderSelected(family.id, oIndex) }"
                    @click="selectDish(order, family.id, oIndex)"
                    style="cursor: pointer;"
                  >
                    {{ order.quantity }} X {{ order.name }}
                  </span>
                  <span
                    v-else
                  >
                    {{ order.quantity }} X {{ order.name }}
                  </span>
                  <span>
                    : {{ preparedQuantities[`${family.id}-${oIndex}`] || 0 }} extra klaar
                  </span>
                </v-col>

                <v-col cols="4">{{ order.remarks || 'Geen opmerkingen' }}</v-col>
                <v-col cols="4">
                  {{ order.done }} gereed
                </v-col>
              </v-row>

              <v-btn
                v-if="canEdit"
                color="#D5211E"
                class="mt-4 float-right"
                @click="sendPreparedToBackend()"
              >
                Klaar
              </v-btn>
            </v-col>
          </v-row>
        </v-card>
      </v-col>
    </v-row>

    <!-- Dialoog voor mosselamount -->
    <v-dialog v-model="dialogVisible" max-width="400">
      <v-card style="background-color: #FAFAF5; color: #4a2905;">
        <v-card-title class="text-h5" style="color: #002b5c;">Stel het aantal mosselen in</v-card-title>
        <v-card-text>
          <div class="d-flex align-center justify-center">
            <v-btn icon @click="decreaseMusselAmount" style="background-color: #d5211e; color: white;">
              <v-icon>mdi-minus</v-icon>
            </v-btn>
            <span class="mx-4 text-h6" style="color: #4a2905;">{{ musselAmount }}</span>
            <v-btn icon @click="increaseMusselAmount" style="background-color: #007aff; color: white;">
              <v-icon>mdi-plus</v-icon>
            </v-btn>
          </div>
        </v-card-text>
        <v-card-actions>
          <v-spacer></v-spacer>
          <v-btn text @click="dialogVisible = false" style="color: #d5211e;">Annuleren</v-btn>
          <v-btn text @click="confirmMusselAmount" style="color: #007aff;">Bevestigen</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>

  </v-container>
</template>


<script setup>
import { ref, onMounted } from 'vue';
import { useKitchenStore } from '@/stores/keuken/KitchenManagerStore.js';
import HeaderComponent from '@/components/KitchenHeader.vue';

const kitchenStore = useKitchenStore();
const dialogVisible = ref(false);
const musselAmount = ref(0);
const selectedFamilyId = ref(null);
const selectedDishId       = ref(null);   // UUID of the highlighted line
const selectedDishPrepared = ref(0);      // # plates you mark as ready

onMounted(async () => {
  await kitchenStore.startAutoRefresh();
  console.log("families:", kitchenStore.families)
});

function startMusselTimerDialog(familyId) {
  selectedFamilyId.value = familyId;
  musselAmount.value = 0; // Reset het aantal mosselen
  dialogVisible.value = true;
}

function confirmMusselAmount() {
  if (selectedFamilyId.value !== null) {
    // Controleer of de juiste waarde wordt doorgegeven
    kitchenStore.startMusselTimer(selectedFamilyId.value, musselAmount.value);
  }
  dialogVisible.value = false; // Sluit de dialoog
}

function increaseMusselAmount() {
  musselAmount.value++; // Verhoog het aantal mosselen
}

function decreaseMusselAmount() {
  if (musselAmount.value > 0) {
    musselAmount.value--; // Verlaag het aantal mosselen, maar niet onder 0
  }
}

function stopMusselTimer(familyId) {
  kitchenStore.stopMusselTimer(familyId, 0); // Zet mosselAmount op 0 bij stoppen
}

const selectedOrder = ref({ familyId: null, orderIndex: null });
const preparedQuantities = ref({}); // { 'familyId-orderIndex': number }



function isOrderSelected(familyId, orderIndex) {
  return (
    selectedOrder.value.familyId === familyId &&
    selectedOrder.value.orderIndex === orderIndex
  );
}

function incrementPrepared(familyId) {
  const { familyId: selectedId, orderIndex } = selectedOrder.value;
  if (selectedId !== familyId) return;

  const order = kitchenStore.families.find(f => f.id === familyId)?.orderItems?.[orderIndex];
  if (!order) return;

  const key = `${familyId}-${orderIndex}`;
  if (!preparedQuantities.value[key]) {
    preparedQuantities.value[key] = 0;
  }

  if (preparedQuantities.value[key] < (order.quantity - order.done)) {
    preparedQuantities.value[key]++;
  }
  if (selectedDishPrepared.value < order.quantity) {
    selectedDishPrepared.value += 1;
  }
}

function decrementPrepared(familyId) {
  const { familyId: selectedId, orderIndex } = selectedOrder.value;
  if (selectedId !== familyId) return;

  const order = kitchenStore.families.find(f => f.id === familyId)?.orderItems?.[orderIndex];
  if (!order) return;

  const key = `${familyId}-${orderIndex}`;
  if ((preparedQuantities.value[key] + order.done) > 0) {
    preparedQuantities.value[key]--;
  }

  if (selectedDishPrepared.value > 0) {
    selectedDishPrepared.value -= 1;
  }
}







function selectDish(dish, familyId, orderIndex) {
  selectedDishPrepared.value = 0;
  const isSame =
    selectedOrder.value.familyId === familyId &&
    selectedOrder.value.orderIndex === orderIndex;

  selectedOrder.value = isSame ? { familyId: null, orderIndex: null } : { familyId, orderIndex };

  // Init value if not set
  const key = `${familyId}-${orderIndex}`;
  if (!preparedQuantities.value[key]) {
    preparedQuantities.value[key] = 0;
  }

  selectedDishId.value       = dish.id;           // ← capture familyOrderId
  selectedDishPrepared.value = dish.quantity;     //  or any value you want
}

function sendPreparedToBackend() {
  const { familyId, orderIndex } = selectedOrder.value;
  const amount = preparedQuantities.value[`${familyId}-${orderIndex}`] || 0;
  if (!amount) return;                 // nothing to report

  kitchenStore.updateOrderReady(selectedDishId.value, amount);

  preparedQuantities.value[`${familyId}-${orderIndex}`] = 0;

}

const userRole = localStorage.getItem("Role");
const canEdit = userRole === "ADMIN" || userRole === "KEUKENVERANTW";



</script>



<style scoped>



.function-container {
  background-color: white;
  display: flex;
  flex-direction: column;
  justify-content: center;
  min-height: 100vh;
  width: 100%;
  max-width: 100%;
}

body,
html {
  overflow: hidden;
}
.familyName{
  font-size: 30px;
}

.selected-order {
  background-color: #007aff;
  color: white;
  padding: 5px;
  border-radius: 4px;
}


</style>
