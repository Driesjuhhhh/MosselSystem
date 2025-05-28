import { defineStore } from 'pinia';
import { ref, computed } from 'vue';
import axios from 'axios';
import { BASE_URL } from '@/config/apiConfig';

export const useFamilyRoomStore = defineStore('familyZaal', () => {
  const familyId = ref(null);
  const family = ref(null);
  const userRole = ref(localStorage.getItem("Role"));
  const showButton = computed(() => userRole.value === "ADMIN" || userRole.value === "ZAAL");

  const isEditingTable = ref(false);
  const newTableNumber = ref(0);

  const showSuccess = ref(false);
  const showError = ref(false);
  const errorMessage = ref('');

  const sendQuantity = ref(1);

  const setFamilyId = (id) => {
    familyId.value = id;
  };

  const fetchFamily = async (id) => {
    familyId.value = id;
    const response = await axios.get(`${BASE_URL}/zaal/${id}`);
    family.value = response.data;
  };

  const startEditTable = () => {
    newTableNumber.value = family.value.tableNumber;
    isEditingTable.value = true;
  };

  const saveTableNumber = async () => {
    try {
      const response = await axios.post(`${BASE_URL}/zaal/${family.value.id}/${newTableNumber.value}`);
      const match = response.data.match(/\d+$/);
      if (match) {
        family.value.tableNumber = Number(match[0]);
        isEditingTable.value = false;
      }
    } catch (error) {
      console.error('❌ Fout bij opslaan tafelnummer', error);
    }
  };

  const startEdit = (dish) => {
    dish.editMode = true;
    dish.newRemark = dish.remarks || "";
  };

  const cancelEdit = (dish) => {
    dish.editMode = false;
    dish.newRemark = "";
  };

  const saveRemark = async (dish) => {
    try {
      await axios.post(`${BASE_URL}/zaal/${family.value.id}/${dish.id}/${dish.newRemark}`);
      dish.remarks = dish.newRemark;
      cancelEdit(dish);
    } catch (error) {
      console.error('❌ Fout bij opslaan opmerkingen', error);
    }
  };

  const sendAllToKitchen = async () => {
    // Filter consumptionBon gerechten eruit
    const ordersCopy = JSON.parse(JSON.stringify(family.value.orders)).filter(order => !order.consumptionBon);
    const keukenOrderDTO = {
      id: null,
      familyId: familyId.value,
      timerStart: new Date().toISOString(),
      sentOrders: ordersCopy,
    };

    try {
      await axios.post(`${BASE_URL}/zaal/send`, keukenOrderDTO);
      family.value.orders.forEach(order => {
        if (!order.consumptionBon) order.status = 'Verstuurd naar keuken';
      });
      showSuccess.value = true;
      await fetchFamily(familyId.value);
    } catch (error) {
      errorMessage.value = 'Fout bij verzenden naar keuken!';
      showError.value = true;
    }
  };

  const sendDishForSeparation = async (dish) => {
    await axios.post(`${BASE_URL}/zaal/seperate/${sendQuantity.value}`, dish);
  };

  const sendDishToKitchen = async (dish) => {
    // Stuur niet als consumptionBon
    if (dish.consumptionBon) return;

    const toSend = JSON.parse(JSON.stringify(dish));
    toSend.quantity = sendQuantity.value;

    if (sendQuantity.value < dish.quantity) {
      await sendDishForSeparation(toSend);
      family.value.orders.push({
        id: dish.id,
        name: dish.name,
        quantity: dish.quantity - sendQuantity.value,
        price: dish.price,
        status: 'Wachtend',
        remarks: dish.remarks,
        consumptionBon: dish.consumptionBon, // behoud deze property
      });
    }

    const keukenOrderDTO = {
      id: null,
      familyId: familyId.value,
      timerStart: new Date().toISOString(),
      sentOrders: [toSend],
    };

    try {
      await axios.post(`${BASE_URL}/zaal/send`, keukenOrderDTO);

      const dishIndex = family.value.orders.findIndex((d) => d.id === dish.id);
      if (dishIndex !== -1) {
        family.value.orders[dishIndex].quantity = sendQuantity.value;
        family.value.orders[dishIndex].status = 'Verstuurd naar keuken';
      }

      sendQuantity.value = 1;
      showSuccess.value = true;
      await fetchFamily(familyId.value);
    } catch (error) {
      errorMessage.value = 'Fout bij verzenden naar keuken!';
      showError.value = true;
    }
  };

  const increaseSendQuantity = (dish) => {
    if (sendQuantity.value < dish.quantity) {
      sendQuantity.value++;
    }
  };

  const decreaseSendQuantity = () => {
    if (sendQuantity.value > 1) {
      sendQuantity.value--;
    }
  };

  return {
    family,
    familyId,
    setFamilyId,
    isEditingTable,
    newTableNumber,
    sendQuantity,
    showButton,
    showSuccess,
    showError,
    errorMessage,
    fetchFamily,
    startEditTable,
    saveTableNumber,
    startEdit,
    cancelEdit,
    saveRemark,
    sendAllToKitchen,
    sendDishToKitchen,
    increaseSendQuantity,
    decreaseSendQuantity,
  };
});
