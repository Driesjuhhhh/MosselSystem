import { defineStore } from "pinia";
import axios from "axios";
import { BASE_URL } from "@/config/apiConfig";

export const useKitchenHistoryStore = defineStore("KitchenHistory", {
  state: () => ({
    families: [],
    searchTerm: "",
  }),
  getters: {
    filteredFamilies(state) {
      if (!state.searchTerm.trim()) {
        return state.families;
      }
      return state.families.filter((family) =>
        family.familyName.toLowerCase().includes(state.searchTerm.toLowerCase())
      );
    },
  },
  actions: {
    async fetchFamilies() {
      try {
        const response = await axios.get(`${BASE_URL}/keuken/history`);
        this.families = response.data;
        console.log(this.families);
                } catch (error) {
        console.error("Error fetching families:", error);
      }
    },
    async restoreFamily(id) {
      try {
        await axios.put(`${BASE_URL}/keuken/restoreKitchenOrder/${id}`);
        this.families = this.families.filter(family => family.id !== id);
      } catch (error) {
        console.error("Error restoring family:", error);
      }
    }
  },
});
