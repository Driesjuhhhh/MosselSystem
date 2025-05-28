package be.pxl.research.domain;

import be.pxl.research.domain.Family;
import be.pxl.research.domain.Order;
import org.junit.jupiter.api.Test;

import java.util.UUID;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class FamilyTest {

    @Test
    public void testFamilyConstructorAndGetters() {
        // Arrange
        UUID id = UUID.randomUUID();
        String familyName = "Smith";
        String arrivalDateTime = "2025-03-14T10:00:00";
        int tableNumber = 5;

        // Act
        Family family = new Family(id, familyName, arrivalDateTime);
        family.setTableNumber(tableNumber);

        // Assert
        assertEquals(id, family.getId());
        assertEquals(familyName, family.getFamilyName());
        assertEquals(arrivalDateTime, family.getArrivalDateTime());
        assertEquals(tableNumber, family.getTableNumber());
    }

    @Test
    public void testFamilySetters() {
        // Arrange
        Family family = new Family();

        UUID id = UUID.randomUUID();
        String familyName = "Johnson";
        String arrivalDateTime = "2025-03-15T12:00:00";
        int tableNumber = 10;
        Order order = new Order();

        // Act
        family.setId(id);
        family.setFamilyName(familyName);
        family.setArrivalDateTime(arrivalDateTime);
        family.setTableNumber(tableNumber);
        family.setOrder(order);

        // Assert
        assertEquals(id, family.getId());
        assertEquals(familyName, family.getFamilyName());
        assertEquals(arrivalDateTime, family.getArrivalDateTime());
        assertEquals(tableNumber, family.getTableNumber());
        assertEquals(order, family.getOrder());
    }

    @Test
    public void testFamilySettersAndGetters() {
        // Arrange
        Family family = new Family();
        UUID id = UUID.randomUUID();
        String familyName = "Johnson";
        String arrivalDateTime = "2025-03-15T12:00:00";
        int tableNumber = 10;
        Order order = new Order();

        // Act
        family.setId(id);
        family.setFamilyName(familyName);
        family.setArrivalDateTime(arrivalDateTime);
        family.setTableNumber(tableNumber);
        family.setOrder(order);

        // Assert
        assertEquals(id, family.getId());
        assertEquals(familyName, family.getFamilyName());
        assertEquals(arrivalDateTime, family.getArrivalDateTime());
        assertEquals(tableNumber, family.getTableNumber());
        assertEquals(order, family.getOrder());
    }

    @Test
    public void testSetTableNumberSetsArrivedDateTime() {
        // Arrange
        Family family = new Family();

        // Act
        family.setTableNumber(5);

        // Assert
        assertEquals(5, family.getTableNumber());
        assertNotNull(family.getArrivedDateTime());
    }

    @Test
    public void testFamilyDefaultConstructor() {
        // Act
        Family family = new Family();

        // Assert
        assertNotNull(family);
        assertNull(family.getId());
        assertNull(family.getFamilyName());
        assertNull(family.getArrivalDateTime());
        assertEquals(0, family.getTableNumber());
        assertNull(family.getOrder());
        assertNull(family.getArrivedDateTime());
    }

    @Test
    public void testSetArrivedDateTimeExplicitly() {
        // Arrange
        Family family = new Family();
        LocalDateTime arrivedDateTime = LocalDateTime.now();

        // Act
        family.setArrivedDateTime(arrivedDateTime);

        // Assert
        assertEquals(arrivedDateTime, family.getArrivedDateTime());
    }
}