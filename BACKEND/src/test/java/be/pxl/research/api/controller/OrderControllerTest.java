package be.pxl.research.api.controller;

import be.pxl.research.api.controller.OrderController;
import be.pxl.research.api.request.CreateOrderRequest;
import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false) // Disable security filters
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    private DishDTO dishDTO;
    private DateDTO dateDTO;
    private OrderDTO orderDTO;

    @BeforeEach
    public void setUp() {
        dishDTO = new DishDTO(UUID.randomUUID(), "Pizza", 12.5, false, false, "");
        dateDTO = new DateDTO(UUID.randomUUID(), LocalDateTime.of(2025, 3, 12, 10, 0));
        orderDTO = new OrderDTO(UUID.randomUUID(), "Smith Family", 50.0, 0.0);
    }

    @Test
    public void testGetDishes() throws Exception {
        List<DishDTO> dishes = List.of(dishDTO);
        when(orderService.getDishes()).thenReturn(dishes);

        mockMvc.perform(get("/orders/dishes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(dishDTO.getId().toString()))
                .andExpect(jsonPath("$[0].name").value(dishDTO.getName()))
                .andExpect(jsonPath("$[0].price").value(dishDTO.getPrice()))
                .andExpect(jsonPath("$[0].forChildren").value(dishDTO.isForChildren()))
                .andExpect(jsonPath("$[0].consumptionBon").value(dishDTO.isConsumptionBon()));
    }

    @Test
    public void testGetDates() throws Exception {
        List<DateDTO> dates = List.of(dateDTO);
        when(orderService.getDates()).thenReturn(dates);

        mockMvc.perform(get("/orders/dates")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(dateDTO.getId().toString()))
                .andExpect(jsonPath("$[0].date[0]").value(2025))
                .andExpect(jsonPath("$[0].date[1]").value(3))
                .andExpect(jsonPath("$[0].date[2]").value(12))
                .andExpect(jsonPath("$[0].date[3]").value(10))
                .andExpect(jsonPath("$[0].date[4]").value(0));
    }

    @Test
    public void testPlaceOrder() throws Exception {
        CreateOrderRequest request = new CreateOrderRequest();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(UUID.randomUUID());
        dishOrderRequest.setQuantity(2);
        dishOrderRequest.setRemark("Extra cheese");

        request.setFamilyName("Smith Family");
        request.setArrivalDateTime("2025-03-14T18:00");
        request.setDishes(List.of(dishOrderRequest));

        when(orderService.placeOrder(any(CreateOrderRequest.class))).thenReturn(orderDTO);

        String requestBody = """
                {
                    "familyName": "Smith Family",
                    "arrivalDateTime": "2025-03-14T18:00",
                    "dishes": [
                        {
                            "dishId": "%s",
                            "quantity": 2,
                            "remark": "Extra cheese"
                        }
                    ]
                }
                """.formatted(dishOrderRequest.getDishId());

        mockMvc.perform(post("/orders/place")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(orderDTO.getId().toString()))
                .andExpect(jsonPath("$.familyName").value(orderDTO.getFamilyName()))
                .andExpect(jsonPath("$.totalCost").value(orderDTO.getTotalCost()))
                .andExpect(jsonPath("$.amountPaid").value(orderDTO.getAmountPaid()));
    }

    
}