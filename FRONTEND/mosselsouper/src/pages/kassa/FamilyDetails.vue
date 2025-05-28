<template>
  <HeaderComponent :title="familyStore.familyData?.familyName || 'Familiegegevens'" />
  <main>
    <button class="back-arrow" @click="goBack">
      <i class="fas fa-arrow-left"></i>
    </button>
    <v-container class="family-container" fluid>
      <v-row>
        <v-col cols="12" md="8" class="lColumn">
          <v-row>
            <v-col cols="12">
              <div class="family-name">
                <h3>{{ familyStore.familyData.familyName }}</h3>
                <div>
                  <button v-if="familyStore.showEditButton" class="edit-icon" @click="familyStore.toggleEditOrSave">
                    <i class="fas fa-edit"></i>
                  </button>
                  <!-- Make the "Sla wijzigingen op" text clickable -->
                  <button v-if="familyStore.isEditing" class="save-text-btn" @click="familyStore.toggleEditOrSave">
                    Sla wijzigingen op
                  </button>
                </div>
              </div>
            </v-col>


          </v-row>
          <v-row>
            <v-col cols="12" md="8">
              <div class="order-details">
                <div class="order-list">
                  <!-- Existing order items -->
                  <div v-for="(item, index) in familyStore.familyData.orderItems" :key="index" class="order-item">
                    <span class="dish-name">{{ item.name }}</span>
                    <div class="quantity">
                      <input type="number" v-model="item.quantity" min="0" :disabled="!familyStore.isEditing" />
                    </div>
                    <span class="price">€ {{ item.price.toFixed(2) }}</span>
                    <button v-if="familyStore.isEditing" class="delete-btn" @click="familyStore.confirmDeleteOrder(index)">
                      <i class="fas fa-trash-alt"></i>
                    </button>
                  </div>

                  <!-- Consumptiebonnen items -->
                  <div v-for="(voucher, index) in familyStore.consumptiebonnen" :key="'voucher-' + index" class="order-item">
                    <span class="dish-name">{{ voucher.name }}</span>
                    <div class="quantity">
                      <input type="number" v-model="voucher.quantity" min="0" :disabled="!familyStore.isEditing" />
                    </div>
                    <span class="price">€ {{ voucher.price.toFixed(2) }}</span>
                    <button v-if="familyStore.isEditing" class="delete-btn" @click="familyStore.removeOrder(index)" style="opacity: 0;">
                      <i class="fas fa-trash-alt"></i>
                    </button>
                  </div>
                </div>

              </div>
              <div v-if="familyStore.isEditing" class="add-order">
                <select v-model="familyStore.selectedDishId">
                  <option disabled value="">Kies een gerecht</option>
                  <option
                    v-for="dish in familyStore.availableDishes.filter(dish => !dish.consumptionBon)"
                    :key="dish.id"
                    :value="dish.id"
                  >
                    {{ dish.name }} - €{{ dish.price.toFixed(2) }}
                  </option>
                </select>
                <span style="margin-right: 10px;"></span>
                <button class="add-btn" @click="familyStore.addOrder">
                   <i class="fas fa-plus"></i> Toevoegen
                </button>
              </div>
            </v-col>
            <v-col cols="12" md="4">
              <div class="table-number">
                <label>Tafelnummer</label>
                <input type="text" v-model="familyStore.familyData.tableNumber" :disabled="!familyStore.isEditing" />
              </div>
            </v-col>
          </v-row>
        </v-col>
        <v-col cols="12" md="4" class="right-column">
          <div class="total">
            <span><strong>Totaal:</strong> € {{ familyStore.totalPrice.toFixed(2) }}</span>
          </div>
          <div class="payment-buttons">
            <button class="payment-btn" :disabled="!familyStore.showEditButton">Card</button>
            <button class="payment-btn" :disabled="!familyStore.showEditButton">Cash</button>
          </div>
        </v-col>
      </v-row>
    </v-container>
    <div v-if="familyStore.showDeleteConfirmation" class="confirmation-popup">
      <p>Weet je zeker dat je "{{ familyStore.confirmedOrderName }}" wilt verwijderen?</p>
      <button class="confirm-btn" @click="familyStore.handleDeleteOrder(familyStore.confirmedOrderIndex)">Ja</button>
      <button class="cancel-btn" @click="familyStore.cancelDeleteOrder">Nee</button>
    </div>
  </main>
  <v-snackbar v-model="familyStore.saveSuccess" color="green" bottom right timeout="3000">
    Wijzigingen succesvol opgeslagen!
  </v-snackbar>
</template>

<script setup>
import { onMounted } from "vue";
import { useRouter } from "vue-router";
import HeaderComponent from "@/components/DefaultHeader.vue";
import { useFamilyDetailsStore } from "@/stores/kassa/FamilyDetailsStore";

const familyStore = useFamilyDetailsStore();
const router = useRouter();

const goBack = () => {
  router.push({ name: 'kassa' });
};

onMounted(() => {
  familyStore.fetchFamilyData();
  familyStore.fetchDishes();
  familyStore.fetchConsumptiebonnen();
});
</script>


<style scoped>

main {
  background-color: white;
  display: flex;
  height: 100vh;
  width: 100%;
  max-width: 100%;
  padding-top: 100px;
}
.edit-icon {
  width: 24px;
  height: 24px;
  cursor: pointer;
}

.lColumn {
  background: #eae7e3;
  border-radius: 8px;
  min-height: 400px;

  flex: 1;
}

.family-container {
  max-width: 1200px;
  margin: auto;
  padding: 20px;
  background: #f7f5f2;
  border-radius: 8px;
  border: 1px solid #2C2C2C;
}

.family-name {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  font-weight: bold;
  font-size: 1.2em;
  border-bottom: 1px solid #bbb;
  color: black;
}

.order-details {
  padding: 0;
  color: black;
}

.order-list {
  display: flex;
  flex-direction: column;
}

.order-item {
  display: flex;
  align-items: center;
  padding: 5px 0;
}

.dish-name {
  flex: 2;
  font-weight: bold;
}

.quantity {
  display: flex;
  align-items: center;
}

input[type="number"] {
  width: 50px;
  text-align: center;
  border-radius: 5px;
  border: 1px solid #ccc;
  background: white;
  color: black;
  margin: 0 5px;
}

.price {
  flex: 1;
  text-align: right;
}

.table-number {
  color: black;
  padding: 0;
  display: flex;
  align-items: center;
  justify-content: flex-start;
}

.table-number input {
  width: 80px;
  padding: 3px;
  background: white;
  color: black;
  border-radius: 5px;
  border: 1px solid #ccc;
  margin-left: 5px;
}

.right-column {
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  text-align: center;
  width: 25%;
  min-width: 250px;
}

.total {
  font-size: 1.5em;
  font-weight: bold;
  color: black;
  margin-bottom: 20px;
}

.payment-buttons {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-top: auto;
}

.payment-btn {
  background: #69528e;
  color: white;
  padding: 12px;
  border: none;
  border-radius: 20px;
  cursor: pointer;
  font-size: 1.2em;
  width: 100%;
  margin-bottom: 5px;
}

.payment-btn:hover {
  background: #4f3b72;
}
.delete-btn {
  background: red;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  padding: 5px 8px;
  margin-left: 10px;
  font-size: 14px;
}
.add-order{
  color: black;
}
.add-order select {
  background-color: white;
  color: black;
  border: 1px solid #ccc;
  padding: 5px;
  border-radius: 5px;
  font-size: 16px;
}
.add-order select option {
  background-color: white;
  color: black;
}
.delete-btn:hover {
  background: darkred;
}

.payment-btn:disabled {
  background: #ccc; /* Change the background color for disabled state */
  cursor: not-allowed; /* Change the cursor to indicate the button is not clickable */
}

.payment-btn:disabled:hover {
  background: #ccc; /* Ensure hover effect does not apply when disabled */
}
.back-arrow {
  position: absolute;
  left: 2%;
  background-color: transparent;
  border: none;
  cursor: pointer;
  color: #04305F;
  font-size: 24px;
  margin: 10px;
}

.confirmation-popup {
  position: fixed;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background: white;
  border: 1px solid #ccc;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
  z-index: 1000;
  text-align: center;
  color: black;
}

.confirmation-popup p {
  margin-bottom: 20px;
  font-size: 16px;
  font-weight: bold;
}

.confirm-btn,
.cancel-btn {
  background: #69528e;
  color: white;
  border: none;
  border-radius: 5px;
  padding: 8px 12px;
  cursor: pointer;
  margin: 0 10px;
}

.confirm-btn:hover {
  background: #4f3b72;
}

.cancel-btn {
  background: red;
}

.cancel-btn:hover {
  background: darkred;
}
</style>
