import { defineStore } from "pinia";
import axios from "axios";
import { BASE_URL } from "@/config/apiConfig";

export const useCheckoutStore = defineStore("kassa", {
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
        const response = await axios.get(`${BASE_URL}/families/all`);
        this.families = response.data;
      } catch (error) {
        console.error("Error fetching families:", error);
      }
    },
  },
});
