package be.pxl.research.service;

import java.util.UUID;
import java.time.LocalDateTime;

import be.pxl.research.api.request.AddDateRequest;
import be.pxl.research.api.request.ChangeDishRequest;
import be.pxl.research.api.request.CreateDishRequests;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.domain.Date;
import be.pxl.research.domain.Dish;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.DateRepository;
import be.pxl.research.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private DishRepository dishRepository;

    @Autowired
    private DateRepository dateRepository;

    public DishDTO updateDish(UUID id, ChangeDishRequest updatedDish) {
        if (!dishRepository.existsById(id)) {
            throw new DishException("Dish not found");
        }
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new DishException("Gerecht niet gevonden"));

        dish.setName(updatedDish.getName());
        dish.setPrice(updatedDish.getPrice());
        dish.setForChildren(updatedDish.isForChildren());
        dish.setConsumptionBon(updatedDish.isConsumptionBon());

        Dish savedDish = dishRepository.save(dish);
        return new DishDTO(savedDish.getId(), savedDish.getName(), savedDish.getPrice(), savedDish.isForChildren(), savedDish.isConsumptionBon(), dish.getRemarks());
    }

    public DishDTO addDish(CreateDishRequests newDish) {
        Dish dish = new Dish();
        dish.setName(newDish.getName());
        dish.setPrice(newDish.getPrice());
        dish.setForChildren(newDish.isForChildren());
        dish.setConsumptionBon(newDish.isConsumptionBon());

        Dish savedDish = dishRepository.save(dish);
        return new DishDTO(savedDish.getId(), savedDish.getName(), savedDish.getPrice(), savedDish.isForChildren(), savedDish.isConsumptionBon(), dish.getRemarks());
    }

    public void deleteDish(UUID id) {
        if (!dishRepository.existsById(id)) {
            throw new DishException("Dish not found");
        }
        dishRepository.deleteById(id);
    }

    public void removeDate(UUID id) {
        if (!dateRepository.existsById(id)) {
            throw new IllegalArgumentException("Date with ID " + id + " does not exist.");
        }
        dateRepository.deleteById(id);
    }

    public DateDTO changeDate(UUID id, LocalDateTime newDate) {
        Date date = dateRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Date with ID " + id + " does not exist."));
        date.setDate(newDate); // Update the date field
        Date savedDate = dateRepository.save(date); // Save the updated date
        return new DateDTO(savedDate.getId(), savedDate.getDate()); // Return the updated date as a DateDTO
    }

    public DateDTO addDate(AddDateRequest addDateRequest) {
        Date date = new Date();
        date.setId(addDateRequest.getId());
        date.setDate(addDateRequest.getDate());

        Date savedDate = dateRepository.save(date);
        return new DateDTO(savedDate.getId(), savedDate.getDate());
    }
}
