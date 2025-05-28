package be.pxl.research.api.controller;

import be.pxl.research.api.request.*;
import be.pxl.research.api.response.ColorTimerDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.KitchenDTO;
import be.pxl.research.domain.Status;
import be.pxl.research.service.KitchenService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(KitchenController.class)
@AutoConfigureMockMvc(addFilters = false)
public class KitchenControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KitchenService kitchenService;

    @Test
    public void testGetKitchenColor_ReturnsColorTimerDTOList() throws Exception {
        UUID id = UUID.randomUUID();
        var color = "#FFFF00";
        var hour = 0;
        var minute = 30;
        List<ColorTimerDTO> colorTimers = List.of(new ColorTimerDTO(id, color, hour, minute));

        when(kitchenService.getKitchenColor()).thenReturn(colorTimers);

        mockMvc.perform(get("/keuken/color"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].colorCode").value(color))
                .andExpect(jsonPath("$[0].hours").value(hour))
                .andExpect(jsonPath("$[0].minutes").value(minute));
    }

    @Test
    void testGetKeukenOrder_ReturnsKitchenDTOList() throws Exception {
        // Arrange
        UUID id = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        UUID dishId1 = UUID.randomUUID();
        UUID dishId2 = UUID.randomUUID();

        List<FamilyOrderDTO> orders = List.of(
                FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 10.5, false, false, 2, 0, dishId1, "Zonder ui", "SENT"),
                FamilyOrderDTO.create(UUID.randomUUID(), "Spaghetti", 8.0, true, false, 1, 0, dishId2, "", "SENT")
        );

        KitchenDTO kitchenDTO = new KitchenDTO.Builder()
                .id(id)
                .tableNumber(1)
                .familyName("Jansen")
                .timerStart(timerStart)
                .formattedTime("12:30")
                .sentOrders(orders)
                .musselTimerStart(musselTimerStart)
                .musselAmount(3)
                .build();

        when(kitchenService.getKeukenOrder()).thenReturn(List.of(kitchenDTO));

        // Act & Assert
        mockMvc.perform(get("/keuken"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].sentOrders[0].done").value(0))
                .andExpect(jsonPath("$[0].familyName").value("Jansen"))
                .andExpect(jsonPath("$[0].tableNumber").value(1))
                .andExpect(jsonPath("$[0].formattedTime").value("12:30"))
                .andExpect(jsonPath("$[0].sentOrders.length()").value(2))
                .andExpect(jsonPath("$[0].sentOrders[0].name").value("Pizza"))
                .andExpect(jsonPath("$[0].musselAmount").value(3));
    }

    @Test
    void testStartMusselTimer_ReturnsNoContent() throws Exception {
        // Arrange
        UUID kitchenOrderId = UUID.randomUUID();
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        int musselAmount = 4;

        // Maak het request-object aan
        StartMusselTimerRequest request = new StartMusselTimerRequest();
        request.setKitchenOrderId(kitchenOrderId);
        request.setMusselAmount(musselAmount);

        // Zet het om naar JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act + Assert
        mockMvc.perform(post("/keuken/start-mussel-timer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isNoContent());

        // Verify dat de service aangeroepen werd
        Mockito.verify(kitchenService).startMusselTimer(Mockito.any(StartMusselTimerRequest.class));

    }


    @Test
    void testUpdateOrderReadyAmount_ReturnsNoContent() throws Exception {
        // Arrange
        UUID familyOrderId = UUID.randomUUID();
        UpdateKitchenOrderRequest request = new UpdateKitchenOrderRequest();
        request.setFamilyOrderId(familyOrderId);
        request.setPrepared(2);

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act + Assert
        mockMvc.perform(post("/keuken/updateOrderReady")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isNoContent());

        // Verify
        Mockito.verify(kitchenService).updateReadyDishes(Mockito.any(UpdateKitchenOrderRequest.class));
    }
    @Test
    void testGetKitchenHistory_ReturnsList() throws Exception {
        UUID id = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        UUID dishId = UUID.randomUUID();

        List<FamilyOrderDTO> orders = List.of(
                FamilyOrderDTO.create(UUID.randomUUID(), "Lasagne", 11.0, false, false, 1, 0, dishId, "", "SENT")
        );

        KitchenDTO kitchenDTO = new KitchenDTO.Builder()
                .id(id)
                .tableNumber(5)
                .familyName("Peeters")
                .timerStart(timerStart)
                .formattedTime("13:00")
                .sentOrders(orders)
                .musselTimerStart(musselTimerStart)
                .musselAmount(2)
                .build();

        when(kitchenService.getKitchenHistory()).thenReturn(List.of(kitchenDTO));

        mockMvc.perform(get("/keuken/history"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].familyName").value("Peeters"))
                .andExpect(jsonPath("$[0].tableNumber").value(5));
    }
    @Test
    void testRestoreKitchenOrder_ReturnsNoContent() throws Exception {
        UUID kitchenOrderId = UUID.randomUUID();

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .put("/keuken/restoreKitchenOrder/" + kitchenOrderId))
                .andExpect(status().isNoContent());

        Mockito.verify(kitchenService).restoreKitchenOrder(kitchenOrderId);
    }


}
