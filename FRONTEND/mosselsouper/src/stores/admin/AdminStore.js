import { ref } from 'vue';
import { BASE_URL } from '@/config/apiConfig';

const API_BASE_URL = `${BASE_URL}/admin`;

export const useAdminStore = () => {
  const dishes = ref([]);
  const dates = ref([]);

  // Fetch all dishes
  const fetchDishes = async () => {
    try {
      const response = await fetch(`${API_BASE_URL}/dishes`);
      if (!response.ok) throw new Error('Failed to fetch dishes');
      dishes.value = await response.json();
    } catch (error) {
      console.error('Error fetching dishes:', error);
    }
  };

  // Fetch all dates
  const fetchDates = async () => {
    try {
      const response = await fetch(`${API_BASE_URL}/dates`);
      if (!response.ok) throw new Error('Failed to fetch dates');
      const data = await response.json();

      // Process the date array into a valid datetime-local format
      dates.value = data.map((item) => ({
        id: item.id,
        date: `${item.date[0]}-${String(item.date[1]).padStart(2, '0')}-${String(item.date[2]).padStart(2, '0')}T${String(item.date[3]).padStart(2, '0')}:${String(item.date[4]).padStart(2, '0')}`, // Format to 'YYYY-MM-DDTHH:mm'
        isModified: false, // Track if the date has been modified
      }));
    } catch (error) {
      console.error('Error fetching dates:', error);
    }
  };

  // Add a new dish
  const addDish = async (newDish) => {
    try {
      const response = await fetch(`${API_BASE_URL}/add-dish`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(newDish),
      });
      if (!response.ok) throw new Error('Failed to add dish');
      const addedDish = await response.json();
      dishes.value.push(addedDish);
    } catch (error) {
      console.error('Error adding dish:', error);
    }
  };

  // Add a new date
  const addDate = async (newDate) => {
    try {
      const dateObj = new Date(newDate);
      const payload = { id: null, date: dateObj.toISOString() }; // Correct payload format

      console.log('Payload sent to backend:', payload); // Debugging

      const response = await fetch(`${API_BASE_URL}/add-date`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      });

      if (!response.ok) throw new Error('Failed to add date');
      await fetchDates(); // Refresh dates after adding
    } catch (error) {
      console.error('Error adding date:', error);
    }
  };

  // Update a dish
  const updateDish = async (dish) => {
    try {
      const response = await fetch(`${API_BASE_URL}/dishes/${dish.id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(dish),
      });
      if (!response.ok) throw new Error('Failed to update dish');
    } catch (error) {
      console.error('Error updating dish:', error);
    }
  };

  // Update a date
  const updateDate = async (date) => {
    try {
      const response = await fetch(`${API_BASE_URL}/change-date/${date.id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ newDate: date.date }), // Use the formatted date from the frontend
      });
      if (!response.ok) throw new Error('Failed to update date');
    } catch (error) {
      console.error('Error updating date:', error);
    }
  };

  // Delete a dish
  const deleteDish = async (id) => {
    try {
      const response = await fetch(`${API_BASE_URL}/remove-dish/${id}`, {
        method: 'DELETE',
      });
      if (!response.ok) {
        const errorDetails = await response.text(); // Log the response body for debugging
        throw new Error(`Failed to delete dish: ${errorDetails}`);
      }
      // Remove the dish from the local state if the request is successful
      dishes.value = dishes.value.filter((dish) => dish.id !== id);
    } catch (error) {
      console.error('Error deleting dish:', error);
    }
  };

  // Delete a date
  const deleteDate = async (id) => {
    try {
      const response = await fetch(`${API_BASE_URL}/remove-date/${id}`, {
        method: 'DELETE',
      });
      if (!response.ok) throw new Error('Failed to delete date');
      dates.value = dates.value.filter((date) => date.id !== id);
    } catch (error) {
      console.error('Error deleting date:', error);
    }
  };

  return {
    dishes,
    dates,
    fetchDishes,
    fetchDates,
    addDish,
    addDate,
    updateDish,
    updateDate,
    deleteDish,
    deleteDate,
  };
};