<template>
  <div class="order-selected" v-if="roomStore.family">
    <!-- Header -->
    <div class="header">
      <button @click="$router.back()">←</button>
      <h2 v-if="roomStore.family?.id">Order #{{ roomStore.family.id.slice(0, 4).toUpperCase() }}</h2>

      <button @click="editOrder(familyId)" :disabled="!roomStore.showButton">✎</button>
    </div>

    <!-- Family Info -->
    <div class="family-info">
      <div>
        <div class="info-line">
          <span>Familie {{ roomStore.family.familyName }}</span>
          <span>{{ formatTime(roomStore.family.arrivalDateTime) }}</span>
        </div>
        <div class="info-line" >
          <template v-if="roomStore.isEditingTable && roomStore.showButton">
            <span>Nieuw tafelnummer: </span>
            <input v-model="roomStore.newTableNumber" type="number" min="1" style="width: 60px; color: black; text-decoration: underline dotted" />
            <button @click="roomStore.saveTableNumber" class="action-btn">Opslaan</button>
          </template>
          <template v-else>

            <span @click="roomStore.startEditTable" class="editable-table">
              ✎ Tafel {{ roomStore.family.tableNumber }}
            </span>
          </template>
        </div>

        <div class="status">in voorbereiding</div>
      </div>
    </div>

    <!-- Dishes -->
    <div v-for="dish in roomStore.family.orders" :key="dish.id" class="dish-card">
      <div class="dish-header">
        <div class="dish-name">{{ dish.name }}</div>
        <div class="dish-qty">x{{ dish.quantity }}</div>
      </div>
      <div class="dish-meta">
        <span class="dish-status">
          <template v-if="!dish.consumptionBon && dish.status && dish.status.trim().length > 0">
            {{ dish.status }}
          </template>
          <template v-else-if="!dish.consumptionBon">
            Wachtend
          </template>
          <!-- Leeg als consumptionBon, zodat prijs altijd rechts staat -->
        </span>
        <span class="dish-price">€{{ dish.price.toFixed(2) }}</span>
      </div>
      <div class="dish-remark">
        <!-- Display mode: show remark text or "geen notities" -->
        <div v-if="!dish.editMode">
          <p v-if="dish.remarks && dish.remarks.trim().length > 0">
            {{ dish.remarks }}
          </p>
          <p v-else>
            geen notities
          </p>
          <!-- Keep your existing button style if needed -->
          <div class="dish-actions">
            <!-- Only show the Send button if dish.consumptionBon is false -->
            <div v-if="!dish.consumptionBon">
              <v-dialog max-width="500">
                <template v-slot:activator="{ props: activatorProps }">

                  <v-btn
                    class="action-btn"
                    v-bind="activatorProps"
                    text="Versturen"
                    variant="flat"
                    :disabled="!roomStore.showButton"
                  ></v-btn>
                </template>

                <template v-slot:default="{ isActive }">
                  <v-card title="Hoeveel wil je doorsturen?" style="background-color: #f5f5f5; color: black;">
                    <v-card-text>
                      <div class="dish-card">
                        <div class="dish-header">
                          <div class="dish-name" style="margin: 10px;">
                            <v-row>{{ dish.name }}</v-row>
                            <v-row style="font-weight: normal">
                              <p v-if="dish.remarks && dish.remarks.trim().length > 0">
                                {{ dish.remarks }}
                              </p>
                              <p v-else>
                                geen notities
                              </p>
                            </v-row>
                          </div>
                          <div class="dish-qty" style="margin: 10px;">
                            <v-row>
                              <button @click="roomStore.increaseSendQuantity(dish)">➕</button>
                            </v-row>
                            <v-row>x{{ roomStore.sendQuantity }}</v-row>
                            <v-row>
                              <button @click="roomStore.decreaseSendQuantity">➖</button>
                            </v-row>
                          </div>
                        </div>
                      </div>
                    </v-card-text>

                    <v-card-actions>
                      <v-spacer></v-spacer>
                      <v-btn
                        text="Annuleren"
                        @click="isActive.value = false; roomStore.resetSendQuantity()"
                        style="position: relative; right: 48%;"
                      ></v-btn>
                      <v-btn
                        text="Verzenden"
                        @click="isActive.value = false; roomStore.sendDishToKitchen(dish);"
                      ></v-btn>
                    </v-card-actions>
                  </v-card>
                </template>
              </v-dialog>
            </div>
            <button @click="roomStore.startEdit(dish)" class="action-btn" :disabled="!roomStore.showButton">Bewerken</button>
            <button class="action-btn cancel">Annuleren</button>
          </div>

        </div>

        <!-- Edit mode: show text field and action buttons -->
        <div v-else>
          <textarea
            style="color: black; width: 100%; border-radius: 4px; padding: 8px; border: 1px solid #ccc;"
            v-model="dish.newRemark"
            placeholder="Voer opmerking in..."
            rows="2">
          </textarea>

          <div class="dish-actions">
            <button @click="roomStore.saveRemark(dish)" class="action-btn">Opslaan</button>
            <button @click="roomStore.cancelEdit(dish)" class="action-btn">Annuleren</button>
          </div>
        </div>
      </div>

    </div>

    <!-- Footer Button -->
    <div class="send-all">
      <button @click="roomStore.sendAllToKitchen" class="send-all-btn" :disabled="!roomStore.showButton">Alles verzenden</button>
    </div>

    <v-snackbar v-model="roomStore.showSuccess" color="green" bottom right timeout="1000">
      Verzonden naar keuken!
    </v-snackbar>
    <v-snackbar v-model="roomStore.showError" color="red" bottom right timeout="1000">
      {{ roomStore.errorMessage }}
    </v-snackbar>
  </div>
</template>



<script setup>
import { onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useFamilyRoomStore } from '@/stores/zaal/OrderSelectedStore.js';

const router = useRouter();
const route = useRoute();
const roomStore = useFamilyRoomStore();
const familyId = route.params.id;

const editOrder = (id) => {
  router.push({ name: 'zaaladditem', params: { id } });
};

const formatTime = (datetime) => {
  if (!datetime) return '';
  return new Date(datetime).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
};

onMounted(async () => {
  await roomStore.fetchFamily(route.params.id);
});
</script>

<style scoped>
.body{
  color: black;
}
.order-selected {
  font-family: sans-serif;
  padding: 16px;
  background: #f5f5f5;
  min-height: 100vh;
}

/* Header */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  color: black;
}

.header button {
  font-size: 20px;
  background: none;
  border: none;
  cursor: pointer;
}

/* Family Info */
.family-info {
  background: #ffffff;
  color: black;
  border-radius: 10px;
  padding: 12px;
  margin-bottom: 16px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
}

.info-line {
  display: flex;
  justify-content: space-between;
  margin-bottom: 4px;
  font-weight: 500;
}

.status {
  font-size: 14px;
  color: gray;
}

/* Dish Cards */
.dish-card {
  background: #fff;
  border-radius: 8px;
  padding: 12px;
  margin-bottom: 16px;
  box-shadow: 0 1px 2px rgba(0,0,0,0.05);
  color: black;
}

.dish-header {
  display: flex;
  justify-content: space-between;
  font-weight: bold;
  margin-bottom: 4px;
}

.dish-meta {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  margin-bottom: 6px;
}

.dish-status {
  background: #eee;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 12px;
}

.dish-remarks {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.dish-actions {
  display: flex;
  justify-content: space-between;
  color: black;
}

.action-btn {
  background: #002d5e;
  color: white;
  padding: 6px 12px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.action-btn.cancel {
  background: #888;
}

/* Send All */
.send-all {
  margin-top: 30px;
  display: flex;
  justify-content: center;
}

.send-all-btn {
  width: 100%;
  max-width: 350px;
  background: #002d5e;
  color: white;
  padding: 12px;
  font-size: 16px;
  border: none;
  border-radius: 6px;
}
.editable-table {
  cursor: pointer;
  font-weight: bold;
  color: black;
}
.editable-table:hover {
  color: #2c3e50;
}

</style>
