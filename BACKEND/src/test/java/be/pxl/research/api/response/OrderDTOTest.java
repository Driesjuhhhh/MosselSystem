package be.pxl.research.api.response;

import be.pxl.research.api.response.OrderDTO;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrderDTOTest {

    @Test
    public void testOrderDTO() {
        UUID id = UUID.randomUUID();
        String familyName = "Smith";
        double totalCost = 100.50;
        double amountPaid = 50.25;

        OrderDTO orderDTO = new OrderDTO(id, familyName, totalCost, amountPaid);

        assertEquals(id, orderDTO.getId());
        assertEquals(familyName, orderDTO.getFamilyName());
        assertEquals(totalCost, orderDTO.getTotalCost());
        assertEquals(amountPaid, orderDTO.getAmountPaid());
    }
}