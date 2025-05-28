import { ref } from 'vue';
import { BASE_URL } from '@/config/apiConfig';

const families = ref([]);

const fetchFamilies = async () => {
  try {
    const response = await fetch(`${BASE_URL}/families/all/table`);
    families.value = await response.json();
  } catch (error) {
    console.error('Error fetching families:', error);
  }
};

const getFamilies = () => families;

export default {
  fetchFamilies,
  getFamilies,
};