import { defineStore } from "pinia";
import axios from "axios";
import { BASE_URL } from "@/config/apiConfig";

export const useOrderPageStore = defineStore("bestelPagina", {
  state: () => ({
    form: {
      lastName: "",
      time: "",
      dishes: [],
    },
    times: [],
    dishes: [],
    showSuccess: false,
    showError: false,
    errorMessage: "",
  }),
  getters: {
    adultDishes(state) {
      return state.dishes.filter((dish) => !dish.forChildren);
    },
    childDishes(state) {
      return state.dishes.filter((dish) => dish.forChildren);
    },
    totalAmount(state) {
      return state.dishes.reduce((total, dish) => {
        return total + dish.quantity * dish.price;
      }, 0).toFixed(2);
    },
  },
  actions: {
    async fetchData() {
      try {
        const [dishesResponse, timesResponse] = await Promise.all([
          axios.get(`${BASE_URL}/orders/dishes`),
          axios.get(`${BASE_URL}/orders/dates`),
        ]);

        this.dishes = dishesResponse.data
          .filter((d) => !d.consumptionBon)
          .map((d) => ({ ...d, quantity: 0 }));

        this.times = timesResponse.data.map((t) => {
          const date = new Date(t.date[0], t.date[1] - 1, t.date[2], t.date[3], t.date[4]);
          const minutes = date.getMinutes() === 0 ? "00" : date.getMinutes();
          return `${date.getDate()}/${date.getMonth() + 1}/${date.getFullYear()} ${date.getHours()}:${minutes}`;
        });
      } catch (error) {
        console.error("Error fetching data:", error);
      }
    },
    async submitForm() {
      const order = {
        familyName: this.form.lastName,
        arrivalDateTime: this.form.time,
        dishes: this.dishes
          .filter((d) => d.quantity > 0)
          .map((d) => ({
            dishId: d.id,
            quantity: d.quantity,
          })),
      };

      try {
        const response = await axios.post(`${BASE_URL}/orders/place`, order);
        console.log("Gegevens succesvol verstuurd:", response.data);

        this.form.lastName = "";
        this.form.time = "";
        this.dishes.forEach((dish) => (dish.quantity = 0));

        this.showSuccess = true;
      } catch (error) {
        console.error("Fout bij het versturen van de gegevens:", error);
        this.errorMessage =
          error.response?.data?.message || "Fout bij het versturen van de gegevens.";
        this.showError = true;
      }
    },
  },
});
