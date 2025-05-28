// src/stores/family/FamilyDetailsStore.js
import { defineStore } from "pinia";
import { ref, computed } from "vue";
import { useRoute } from "vue-router";
import { BASE_URL } from "@/config/apiConfig";

export const useFamilyDetailsStore = defineStore("familyDetails", () => {
  const route = useRoute();

  const familyData = ref({
    familyName: "",
    tableNumber: "",
    arrivalDateTime: "",
    orderItems: [],
  });
  const availableDishes = ref([]);
  const consumptiebonnen = ref([]);
  const selectedDishId = ref("");
  const selectedVoucherId = ref("");
  const saveSuccess = ref(false);
  const isEditing = ref(false);
  const showDeleteConfirmation = ref(false);
  const confirmedOrderIndex = ref(null);
  const confirmedOrderName = ref("");

  const userRole = ref(localStorage.getItem("Role"));
  const showEditButton = computed(() => userRole.value === "ADMIN" || userRole.value === "KASSA");

  const totalPrice = computed(() => {
    const orderItemsTotal = familyData.value.orderItems.reduce((sum, item) => sum + item.price * item.quantity, 0);
    const consumptiebonnenTotal = consumptiebonnen.value.reduce((sum, voucher) => sum + voucher.price * voucher.quantity, 0);
    return orderItemsTotal + consumptiebonnenTotal;
  });

  const fetchFamilyData = async () => {
    try {
      const { id } = route.params;
      const response = await fetch(`${BASE_URL}/families/${id}`);
      if (!response.ok) throw new Error("Familiegegevens niet gevonden");
      const data = await response.json();
      familyData.value = mapFromBackendFormat(data);
    } catch (error) {
      console.error("Fout bij ophalen familiegegevens:", error);
    }
  };

  const fetchDishes = async () => {
    try {
      const response = await fetch(`${BASE_URL}/orders/dishes`);
      if (!response.ok) throw new Error("Gerechten niet gevonden");
      availableDishes.value = await response.json();
    } catch (error) {
      console.error("Fout bij ophalen gerechten:", error);
    }
  };

  const fetchConsumptiebonnen = async () => {
    try {
      const response = await fetch(`${BASE_URL}/orders/dishes`);
      if (!response.ok) throw new Error("Gerechten niet gevonden");
      const data = await response.json();
      const allConsumptiebonnen = data.filter((dish) => dish.consumptionBon);
      consumptiebonnen.value = allConsumptiebonnen.filter((voucher) => {
        return !familyData.value.orderItems.some((item) => item.name === voucher.name);
      }).map((voucher) => ({ ...voucher, quantity: 0 }));
    } catch (error) {
      console.error("Fout bij ophalen consumptiebonnen:", error);
    }
  };

  const saveOrder = async () => {
    const { id } = route.params;

    // Correct dish IDs
    familyData.value.orderItems.forEach((orderItem) => {
      const match = availableDishes.value.find((dish) => dish.name === orderItem.name);
      if (match) orderItem.id = match.id;
    });

    const requestBody = mapToBackendFormat();

    try {
      const response = await fetch(`${BASE_URL}/families/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(requestBody),
      });

      if (!response.ok) throw new Error(await response.text());

      const updated = await response.json();
      familyData.value = mapFromBackendFormat(updated);
      saveSuccess.value = true;
    } catch (error) {
      console.error("Fout bij opslaan:", error);
    }
  };

  const addOrder = () => {
    const dish = availableDishes.value.find((d) => d.id === selectedDishId.value);
    if (dish) {
      familyData.value.orderItems.push({
        id: dish.id,
        name: dish.name,
        price: dish.price,
        quantity: 1,
        remark: "",
      });
      selectedDishId.value = "";
    }
  };

  const addVoucher = () => {
    const voucher = consumptiebonnen.value.find((v) => v.id === selectedVoucherId.value);
    if (voucher) {
      familyData.value.orderItems.push({
        id: voucher.id,
        name: voucher.name,
        price: voucher.price,
        quantity: 1,
        remark: "",
      });
      selectedVoucherId.value = "";
    }
  };

  const removeOrder = (index) => {
    familyData.value.orderItems[index].quantity = 0;
  };

  const removeVoucher = (index) => {
    consumptiebonnen.value[index].quantity = 0;
  };

  const confirmDeleteOrder = (index) => {
    confirmedOrderIndex.value = index;
    confirmedOrderName.value = familyData.value.orderItems[index].name;
    showDeleteConfirmation.value = true;
  };

  const cancelDeleteOrder = () => {
    confirmedOrderIndex.value = null;
    confirmedOrderName.value = "";
    showDeleteConfirmation.value = false;
  };

  const handleDeleteOrder = (index) => {
    familyData.value.orderItems[index].quantity = 0;
    showDeleteConfirmation.value = false;
    confirmedOrderIndex.value = null;
    confirmedOrderName.value = "";
  };

  const mapFromBackendFormat = (data) => ({
    familyName: data.familyName,
    tableNumber: data.tableNumber,
    arrivalDateTime: data.arrivalDateTime,
    orderItems: data.orders.map((o) => ({
      id: o.id,
      name: o.name,
      price: o.price,
      quantity: o.quantity,
    })),
  });

  const mapToBackendFormat = () => {
    const dishes = familyData.value.orderItems.map((o) => ({
      dishId: o.id,
      quantity: o.quantity,
      remark: o.remark || "",
    }));
    const vouchers = consumptiebonnen.value.map((v) => ({
      dishId: v.id,
      quantity: v.quantity,
      remark: v.remark || "",
    }));
    return {
      tableNumber: familyData.value.tableNumber,
      dishes: [...dishes, ...vouchers],
    };
  };

  const toggleEditOrSave = async () => {
    if (isEditing.value) {
      await saveOrder();
      await fetchFamilyData();
      await fetchConsumptiebonnen();
    }
    isEditing.value = !isEditing.value;
  };

  return {
    familyData,
    availableDishes,
    consumptiebonnen,
    selectedDishId,
    selectedVoucherId,
    saveSuccess,
    isEditing,
    showEditButton,
    showDeleteConfirmation,
    confirmedOrderIndex,
    confirmedOrderName,
    totalPrice,
    fetchFamilyData,
    fetchDishes,
    fetchConsumptiebonnen,
    saveOrder,
    addOrder,
    addVoucher,
    removeOrder,
    removeVoucher,
    confirmDeleteOrder,
    cancelDeleteOrder,
    handleDeleteOrder,
    toggleEditOrSave,
  };
});
