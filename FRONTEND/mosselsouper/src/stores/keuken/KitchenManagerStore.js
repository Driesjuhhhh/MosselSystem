import { defineStore } from "pinia";
import axios from "axios";
import { BASE_URL } from "@/config/apiConfig";

export const useKitchenStore = defineStore("kitchen", {
  state: () => ({
    families: [],
    availableDishes: [],
    selectedFamilyIndex: null,
    fetchIntervalId: null,
    timerIntervalId: null,
    colorRules: []
  }),

  actions: {
    async fetchFamilies() {
      try {
        const response = await axios.get(`${BASE_URL}/keuken`);

        const previousState = new Map(this.families.map(f => [f.id, f]));

        this.families = response.data
          .map(this.mapFromBackendFormat)
          .map(family => {
            const previous = previousState.get(family.id);
            family.elapsedTime = previous?.elapsedTime || "";
            family.timerColor = previous?.timerColor || "#008000";
            family.musselElapsedTime = previous?.musselElapsedTime || ""; // <-- voeg deze regel toe!
            return family;
          });
          console.log("Families opgehaald:", this.families);

      } catch (error) {
        console.error("Fout bij ophalen families:", error);
      }
    },

    mapFromBackendFormat(data) {
      return {
        id: data.id,
        tableNumber: data.tableNumber,
        familyName: data.familyName,
        formattedTime: data.formattedTime,
        timerStart: new Date(data.timerStart),
        elapsedTime: "",
        timerColor: "#008000",
        musselTimerStart: new Date(data.musselTimerStart),
        musselAmount: data.musselAmount,
        orderItems: (() => {
          const merged = new Map();
          for (const order of data.sentOrders) {
            const existing = merged.get(order.id);
            if (existing) {
              // ...merge logic...
            } else {
              merged.set(order.id, { ...order });
            }
          }
          return Array.from(merged.values());
        })(),
      };
    },

    async fetchColorRules() {
      try {
        const response = await axios.get(`${BASE_URL}/keuken/color`);
        this.colorRules = response.data.sort((a, b) => {
          const aMinutes = a.hours * 60 + a.minutes;
          const bMinutes = b.hours * 60 + b.minutes;
          return aMinutes - bMinutes;
        });
      } catch (error) {
        console.error("Fout bij ophalen kleurregels:", error);
      }
    },

    async startAutoRefresh() {
      if (this.fetchIntervalId) clearInterval(this.fetchIntervalId);
      if (this.timerIntervalId) clearInterval(this.timerIntervalId);

      await this.fetchColorRules();
      await this.fetchFamilies();
      this.startTimerUpdate();

      this.fetchIntervalId = setInterval(() => {
        this.fetchFamilies();
      }, 1000); // elke 10 seconden
    },

    startTimerUpdate() {
      this.timerIntervalId = setInterval(() => {
        const now = new Date();

        this.families.forEach(family => {
          // Algemene timer
          const diffInSeconds = Math.floor((now - family.timerStart) / 1000);
          const hours = Math.floor(diffInSeconds / 3600);
          const minutes = Math.floor((diffInSeconds % 3600) / 60);
          const seconds = diffInSeconds % 60;
          const formattedHours = hours > 0 ? `${hours}:` : "";
          const formattedMinutes = minutes.toString().padStart(2, "0");
          const formattedSeconds = seconds.toString().padStart(2, "0");
          family.elapsedTime = `${formattedHours}${formattedMinutes}:${formattedSeconds}`;

          // Kleur op basis van elapsed time
          const totalMinutes = Math.floor(diffInSeconds / 60);
          let matchedColor = "#008000";
          for (const rule of this.colorRules) {
            const ruleMinutes = rule.hours * 60 + rule.minutes;
            if (totalMinutes >= ruleMinutes) {
              matchedColor = rule.colorCode;
            }
          }
          family.timerColor = matchedColor;

          // Mossel timer
          if (family.musselAmount > 0) {
            const mDiffInSeconds = Math.floor((now - family.musselTimerStart) / 1000);
            const mHours = Math.floor(mDiffInSeconds / 3600);
            const mMinutes = Math.floor((mDiffInSeconds % 3600) / 60);
            const mSeconds = mDiffInSeconds % 60;
            const mFormattedHours = mHours > 0 ? `${mHours}:` : "";
            const mFormattedMinutes = mMinutes.toString().padStart(2, "0");
            const mFormattedSeconds = mSeconds.toString().padStart(2, "0");
            family.musselElapsedTime = `${mFormattedHours}${mFormattedMinutes}:${mFormattedSeconds}`;}
          else {
            family.musselElapsedTime = "";
          }
        });
      }, 1000);
    },

    async startMusselTimer(familyId, musselAmount) {
      try {
        await axios.post(`${BASE_URL}/keuken/start-mussel-timer`, {
          kitchenOrderId: familyId,
          musselTimerStart: new Date().toISOString(),
          musselAmount: musselAmount,
        });
        // Forceer direct refresh zodat de timer zichtbaar blijft
        await this.fetchFamilies();
      } catch (error) {
        console.error("Fout bij starten mosseltimer:", error);
      }
    },

    async stopMusselTimer(familyId) {
      try {
        await axios.post(`${BASE_URL}/keuken/start-mussel-timer`, {
          kitchenOrderId: familyId,
          musselTimerStart: "",
          musselAmount: 0,
        });
        // Forceer direct refresh zodat de timer verdwijnt
        await this.fetchFamilies();
      } catch (error) {
        console.error("Fout bij stoppen mosseltimer:", error);
      }
    },
    async updateOrderReady(familyOrderId, prepared) {
      try {
        await axios.post(`${BASE_URL}/keuken/updateOrderReady`, {
          familyOrderId,     // **field names match DTO**
          prepared
        });
      } catch (err) {
        console.error('Fout bij update van orders:', err);
      }
    }
  },



});
