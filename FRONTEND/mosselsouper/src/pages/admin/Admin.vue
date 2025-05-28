<template>
  <HeaderComponent title="Beheer" />
  <main>
    <button class="back-arrow" @click="goBack">
      <i class="fas fa-arrow-left"></i>
    </button>
    <v-container class="admin-container" fluid>
      <!-- Dishes Section -->
      <div class="management-section">
        <div class="dish-management">
          <h3>Gerechten Beheren</h3>
          <div>
            <button v-if="!isEditing" class="edit-icon" @click="toggleEditMode">
              <i class="fas fa-edit"></i> Bewerken
            </button>
            <button v-if="isEditing" class="save-text-btn" @click="saveDishChanges">
              <i class="fas fa-save"></i> Opslaan
            </button>
          </div>
        </div>
        <div class="dish-details">
          <div class="dish-list">
            <!-- Existing dishes -->
            <div v-for="dish in dishes" :key="dish.id" class="dish-item">
              <span class="dish-name">{{ dish.name }}</span>
              <div class="price">
                <input
                  type="number"
                  v-model="dish.price"
                  min="0"
                  :disabled="!isEditing"
                  class="price-input"
                  placeholder="Prijs (€)"
                />
              </div>
              <div class="price">
                <select v-model="dish.forChildren" :disabled="!isEditing">
                  <option :value="true">Voor kinderen: Ja</option>
                  <option :value="false">Voor kinderen: Nee</option>
                </select>
              </div>
              <div class="price">
                <select v-model="dish.consumptionBon" :disabled="!isEditing">
                  <option :value="true">Consumptie bon: Ja</option>
                  <option :value="false">Consumptie bon: Nee</option>
                </select>
              </div>
              <button v-if="isEditing" class="delete-btn" @click="confirmDelete(dish.id)">
                <i class="fas fa-trash-alt"></i>
              </button>
            </div>

            <!-- Add new dish -->
            <div class="dish-item add-dish">
              <input
                v-model="newDish.name"
                placeholder="Naam van gerecht"
                class="dish-name"
              />
              <div class="price">
                <input
                  v-model.number="newDish.price"
                  type="number"
                  class="price-input"
                  placeholder="Prijs (€)"
                />
              </div>
              <div class="price">
                <select v-model="newDish.forChildren">
                  <option :value="true">Voor kinderen: Ja</option>
                  <option :value="false">Voor kinderen: Nee</option>
                </select>
              </div>
              <div class="price">
                <select v-model="newDish.consumptionBon">
                  <option :value="true">Consumptie bon: Ja</option>
                  <option :value="false">Consumptie bon: Nee</option>
                </select>
              </div>
              <button class="add-btn" @click="addDish(newDish)">
                <i class="fas fa-plus"></i>
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- Dates Section -->
      <div class="management-section">
        <div class="date-management">
          <h3>Datums Beheren</h3>
          <div>
            <button v-if="!isEditingDates" class="edit-icon" @click="toggleEditDates">
              <i class="fas fa-edit"></i> Bewerken
            </button>
            <button v-if="isEditingDates" class="save-text-btn" @click="saveDateChanges">
              <i class="fas fa-save"></i> Opslaan
            </button>
          </div>
        </div>
        <div class="date-list">
          <!-- Existing dates -->
          <div v-for="date in dates" :key="date.id" class="date-item">
            <span class="date-value" v-if="!isEditingDates">{{ formatDate(date.date) }}</span>
            <div class="date-actions" v-if="isEditingDates">
              <input
                type="datetime-local"
                v-model="date.date"
                class="date-input"
                @change="date.isModified = true"
              />
              <button class="delete-btn" @click="confirmDeleteDate(date.id)">
                <i class="fas fa-trash-alt"></i>
              </button>
            </div>
          </div>

          <!-- Add new date -->
          <div class="date-item add-date">
            <input
              v-model="newDate"
              type="datetime-local"
              class="date-input"
              placeholder="Nieuwe datum"
            />
            <button class="add-btn" @click="addDate(newDate)">
              <i class="fas fa-plus"></i>
            </button>
          </div>
        </div>
      </div>
    </v-container>
  </main>
  <v-snackbar v-model="saveSuccess" color="green" bottom right timeout="3000">
    Wijzigingen succesvol opgeslagen!
  </v-snackbar>

  <!-- Confirmation Popup -->
  <div v-if="showConfirmation" class="confirmation-popup">
    <p>Ben je zeker dat je "{{ confirmedDishName }}" wil verwijderen?</p>
    <button class="confirm-btn" @click="handleDeleteDish(confirmedDishId)">Ja</button>
    <button class="cancel-btn" @click="cancelDelete">Nee</button>
  </div>
  <!-- Date Confirmation Popup -->
  <div v-if="showDateConfirmation" class="confirmation-popup">
    <p>Ben je zeker dat je deze datum wil verwijderen?</p>
    <button class="confirm-btn" @click="handleDeleteDate(confirmedDateId)">Ja</button>
    <button class="cancel-btn" @click="cancelDeleteDate">Nee</button>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useAdminStore } from '@/stores/admin/AdminStore';
import HeaderComponent from "@/components/DefaultHeader.vue";

export default {
  name: 'Admin',
  components: { HeaderComponent },
  setup() {
    const router = useRouter();
    const {
      dishes,
      dates,
      fetchDishes,
      fetchDates,
      addDish,
      addDate,
      updateDish,
      updateDate,
      deleteDish, // Correctly imported from the store
      deleteDate,
    } = useAdminStore();

    const newDish = ref({ name: '', price: '', forChildren: false, consumptionBon: false });
    const newDate = ref('');
    const isEditing = ref(false);
    const isEditingDates = ref(false);
    const saveSuccess = ref(false);
    const showConfirmation = ref(false);
    const confirmedDishId = ref(null);
    const confirmedDishName = ref('');
    const showDateConfirmation = ref(false);
    const confirmedDateId = ref(null);

    const goBack = () => {
      router.push({ name: 'kassa' });
    };

    const toggleEditMode = () => {
      isEditing.value = !isEditing.value;
    };

    const toggleEditDates = () => {
      isEditingDates.value = !isEditingDates.value;
    };

    const saveDishChanges = async () => {
      for (const dish of dishes.value) {
        await updateDish(dish);
      }
      isEditing.value = false;
    };

    const saveDateChanges = async () => {
      const modifiedDates = dates.value.filter((date) => date.isModified);
      for (const date of modifiedDates) {
        await updateDate(date);
        date.isModified = false;
      }
      isEditingDates.value = false;
      saveSuccess.value = true;
    };

    const confirmDelete = (id) => {
      const dish = dishes.value.find((d) => d.id === id);
      console.log(dish);
      confirmedDishId.value = id;
      confirmedDishName.value = dish ? dish.name : '';
      showConfirmation.value = true;
    };

    const cancelDelete = () => {
      confirmedDishId.value = null;
      confirmedDishName.value = '';
      showConfirmation.value = false;
    };

    const confirmDeleteDate = (id) => {
      confirmedDateId.value = id;
      showDateConfirmation.value = true;
    };

    const cancelDeleteDate = () => {
      confirmedDateId.value = null;
      showDateConfirmation.value = false;
    };

    const handleDeleteDish = async (id) => {
      try {
        await deleteDish(id); // Call the store's deleteDish method
        await fetchDishes(); // Refresh the list of dishes after deletion
        showConfirmation.value = false; // Close the confirmation dialog
        confirmedDishId.value = null; // Reset the confirmed dish ID
        confirmedDishName.value = ''; // Reset the confirmed dish name
      } catch (error) {
        console.error('Error deleting dish:', error);
      }
    };

    const handleDeleteDate = async (id) => {
      try {
        await deleteDate(id); // Call the store's deleteDate method
        showDateConfirmation.value = false; // Close the confirmation dialog
        confirmedDateId.value = null; // Reset the confirmed date ID
      } catch (error) {
        console.error('Error deleting date:', error);
      }
    };

    const formatDate = (dateString) => {
      const date = new Date(dateString);
      return date.toLocaleString('nl-NL', {
        weekday: 'long', // Full weekday name (e.g., maandag)
        day: 'numeric',  // Day of the month (e.g., 12)
        month: 'long',   // Full month name (e.g., maart)
        year: 'numeric',
        hour: '2-digit',
        minute: '2-digit',
      });
    };

    onMounted(() => {
      fetchDishes();
      fetchDates();
    });

    return {
      dishes,
      dates,
      newDish,
      newDate,
      isEditing,
      isEditingDates,
      saveSuccess,
      showConfirmation,
      confirmedDishId,
      confirmedDishName,
      showDateConfirmation,
      confirmedDateId,
      goBack,
      toggleEditMode,
      toggleEditDates,
      saveDishChanges,
      saveDateChanges,
      addDish,
      addDate,
      handleDeleteDish, // Use this in the template
      handleDeleteDate, // Use this in the template
      confirmDelete,
      cancelDelete,
      confirmDeleteDate,
      cancelDeleteDate,
      formatDate, // Add this to the returned properties
    };
  },
};
</script>

<style scoped>
/* Updated styles to match FamilyDetails.vue */
main {
  background-color: white;
  display: flex;
  height: 100vh;
  width: 100%;
  max-width: 100%;
  padding-top: 100px;
}



.admin-container {
  max-width: 1200px;
  margin: auto;
  margin-top: 50px;
  padding: 20px;
  background: #f7f5f2;
  border-radius: 8px;
  border: 1px solid #2C2C2C;
  padding-bottom: 20px !important; /* Add spacing at the bottom */
}

.lColumn {
  background: #eae7e3;
  border-radius: 8px;
  min-height: 400px;
  flex: 1;
}

.dish-management {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  font-weight: bold;
  font-size: 1.2em;
  border-bottom: 1px solid #bbb;
  color: black;
}

.dish-details {
  padding: 0;
  color: black;
}

.dish-list {
  display: flex;
  flex-direction: column;
}

.dish-item {
  display: flex;
  align-items: center;
  padding: 5px 0;
}

.dish-name {
  flex: 2;
  font-weight: bold;
  color: black;
}

.price {
  flex: 1;
  display: flex;
  align-items: center;
}

.price-input {
  width: auto; /* Allow the width to adjust based on content */
  min-width: 150px; /* Set a minimum width for consistency */
  text-align: center; /* Center-align the text */
  border-radius: 5px; /* Rounded corners */
  border: 1px solid #ccc; /* Light border for consistency */
  background-color: white; /* Ensure the background is white */
  color: black; /* Ensure the text is always black */
  margin: 0 5px 0 0; /* Add spacing between inputs */
  padding: 8px; /* Increase padding for better usability */
  font-size: 14px; /* Adjust font size for readability */
}

.add-dish input,
.add-dish select {
  font-weight: normal; /* Match the style of editable fields */
}

.add-dish .add-btn {
  flex: 0;
  margin-left: 10px;
  padding: 5px 10px;
}

.dish-description {
  flex: 3;
  font-style: italic;
}

input[type="number"] {
  width: 80px;
  text-align: center;
  border-radius: 5px;
  border: 1px solid #ccc;
  background: white;
  color: black;
  margin: 0 5px;
}

.add-dish {
  margin-top: 20px;
}

.add-dish input {
  margin-right: 10px; /* Add spacing between inputs */
  padding: 8px; /* Increase padding for better usability */
  border-radius: 5px; /* Rounded corners */
  border: 1px solid #ccc; /* Light border for consistency */
  background-color: white; /* Ensure the background is white */
  color: black; /* Ensure the text is always black */
  font-size: 14px; /* Adjust font size for readability */
  width: auto; /* Allow the width to adjust based on content */
  min-width: 150px; /* Set a minimum width for consistency */
}

.add-dish input:focus {
  outline: none; /* Remove default focus outline */
  border-color: #69528e; /* Highlight border on focus */
  box-shadow: 0 0 5px rgba(105, 82, 142, 0.5); /* Add a subtle shadow */
}

.add-dish input::placeholder {
  color: #aaa; /* Set placeholder text color */
  font-style: italic; /* Make placeholder text italic */
}

.add-btn:hover {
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

.delete-btn:hover {
  background: darkred;
}

/* Ensure the text in the select dropdowns is always black */
select {
  color: black; /* Set text color to black */
  background-color: white; /* Ensure the background is white */
  border: 1px solid #ccc;
  border-radius: 5px;
  padding: 5px;
  width: 100%;
  text-align: center;
  font-size: 14px;
  appearance: none; /* Remove default browser styling */
}

select:disabled {
  color: black; /* Keep text black even when disabled */
  background-color: #f0f0f0; /* Slightly gray background for disabled state */
}

.add-dish select {
  margin-right: 10px; /* Add spacing between selects */
  padding: 8px; /* Increase padding for better usability */
  border-radius: 5px; /* Rounded corners */
  border: 1px solid #ccc; /* Light border for consistency */
  background-color: white; /* Ensure the background is white */
  color: black; /* Ensure the text is always black */
  font-size: 14px; /* Adjust font size for readability */
  width: auto; /* Allow the width to adjust based on content */
  min-width: 150px; /* Set a minimum width for consistency */
  appearance: none; /* Remove default browser styling */
  text-align: center; /* Center-align the text */
}

.add-dish select:focus {
  outline: none; /* Remove default focus outline */
  border-color: #69528e; /* Highlight border on focus */
  box-shadow: 0 0 5px rgba(105, 82, 142, 0.5); /* Add a subtle shadow */
}

.add-dish select:disabled {
  background-color: #f0f0f0; /* Slightly gray background for disabled state */
  color: black; /* Keep text black even when disabled */
  cursor: not-allowed; /* Show not-allowed cursor for disabled state */
}

.price select {
  margin-right: 10px; /* Add spacing between selects */
  padding: 8px; /* Increase padding for better usability */
  border-radius: 5px; /* Rounded corners */
  border: 1px solid #ccc; /* Light border for consistency */
  background-color: white; /* Ensure the background is white */
  color: black; /* Ensure the text is always black */
  font-size: 14px; /* Adjust font size for readability */
  width: auto; /* Allow the width to adjust based on content */
  min-width: 150px; /* Set a minimum width for consistency */
  appearance: none; /* Remove default browser styling */
  text-align: center; /* Center-align the text */
}

.price select:focus {
  outline: none; /* Remove default focus outline */
  border-color: #69528e; /* Highlight border on focus */
  box-shadow: 0 0 5px rgba(105, 82, 142, 0.5); /* Add a subtle shadow */
}

.price select:disabled {
  background-color: #f0f0f0; /* Slightly gray background for disabled state */
  color: black; /* Keep text black even when disabled */
  cursor: not-allowed; /* Show not-allowed cursor for disabled state */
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



.price-input:focus {
  outline: none; /* Remove default focus outline */
  border-color: #69528e; /* Highlight border on focus */
  box-shadow: 0 0 5px rgba(105, 82, 142, 0.5); /* Add a subtle shadow */
}

.price-input::placeholder {
  color: #aaa; /* Set placeholder text color */
  font-style: italic; /* Make placeholder text italic */
}

.date-management {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  font-weight: bold;
  font-size: 1.2em;
  border-bottom: 1px solid #bbb;
  color: black;
}

.date-list {
  display: flex;
  flex-direction: column;
}

.date-item {
  display: flex;
  align-items: center;
  padding: 5px 0;
}

.date-value {
  flex: 2;
  font-weight: bold;
  color: black; /* Ensure the text is always black */
}

.date-actions {
  display: flex;
  align-items: center;
}

.date-input {
  width: 200px;
  padding: 5px;
  border-radius: 5px;
  border: 1px solid #ccc;
  background: white; /* Ensure the background is white */
  color: black; /* Ensure the text is always black */
  margin: 0 5px;
}

input[type="datetime-local"] {
  color: black; /* Ensure text is black */
  background-color: white; /* Ensure background is white */
  border: 1px solid #ccc; /* Add a border */
  border-radius: 5px; /* Rounded corners */
}

input[type="datetime-local"]::-webkit-calendar-picker-indicator {
  filter: invert(0); /* Ensure the icon is black */
  cursor: pointer; /* Add a pointer cursor */
}

.add-date {
  margin-top: 20px;
}

.add-date input {
  margin-right: 10px;
  padding: 8px;
  border-radius: 5px;
  border: 1px solid #ccc;
  background-color: white;
  color: black;
  font-size: 14px;
  width: auto;
  min-width: 200px;
}

.add-btn {
  background: #69528e;
  color: white;
  padding: 8px 12px;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}


/* Add media queries for responsiveness */
@media (max-width: 768px) {
  .admin-container {
    padding: 10px;
    margin-top: 20px;
  }

  .lColumn {
    min-height: auto;
    padding: 10px;
  }

  .dish-management,
  .date-management {
    flex-direction: column;
    align-items: flex-start;
    font-size: 1em;
  }

  .dish-management h3,
  .date-management h3 {
    margin-bottom: 10px;
  }

  .dish-item,
  .date-item {
    flex-direction: column;
    align-items: flex-start;
  }

  .dish-name,
  .date-value {
    margin-bottom: 5px;
  }

  .price,
  .date-actions {
    flex-direction: column;
    align-items: flex-start;
    width: 100%;
  }

  .price input,
  .price select,
  .date-input {
    width: 100%;
    margin-bottom: 10px;
  }

  .add-dish input,
  .add-dish select,
  .add-date input {
    width: 100%;
    margin-bottom: 10px;
  }

  .add-btn,
  .delete-btn {
    width: 100%;
    text-align: center;
    margin-bottom: 10px;
  }

  .confirmation-popup {
    width: 90%;
    padding: 15px;
  }

  .confirm-btn,
  .cancel-btn {
    width: 100%;
    margin: 5px 0;
  }
}

/* For very small screens */
@media (max-width: 480px) {
  .admin-container {
    padding: 5px;
  }

  .dish-management,
  .date-management {
    font-size: 0.9em;
  }

  .add-dish input,
  .add-dish select,
  .add-date input {
    font-size: 12px;
  }

  .add-btn,
  .delete-btn {
    font-size: 12px;
    padding: 6px 10px;
  }

  .confirmation-popup p {
    font-size: 14px;
  }
}

.management-section {
  width: 100%; /* Ensure both sections take the same width */
  max-width: 800px; /* Set a consistent maximum width */
  margin: 0 auto; /* Center the sections */
  padding: 10px; /* Add padding for spacing */
  box-sizing: border-box; /* Include padding in the width calculation */
}
</style>