import { ref } from 'vue';
import { BASE_URL } from '@/config/apiConfig';

const dishes = ref([]);
const order = ref([]);

const fetchDishes = async () => {
  try {
    const response = await fetch(`${BASE_URL}/orders/dishes`);
    dishes.value = await response.json();
  } catch (error) {
    console.error('Error fetching dishes:', error);
  }
};

const fetchOrder = async (id) => {
  try {
    const response = await fetch(`${BASE_URL}/zaal/${id}`);
    order.value = await response.json();
  } catch (error) {
    console.error('Error fetching order:', error);
  }
};

const getDishes = () => dishes;
const getOrder = () => order;

export default {
  fetchDishes,
  fetchOrder,
  getDishes,
  getOrder,
};