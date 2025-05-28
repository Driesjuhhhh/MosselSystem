package be.pxl.research.service;

import be.pxl.research.api.request.KitchenOrderRequest;
import be.pxl.research.api.request.StartMusselTimerRequest;
import be.pxl.research.api.request.UpdateKitchenOrderRequest;
import be.pxl.research.api.response.ColorTimerDTO;
import be.pxl.research.api.response.KitchenDTO;
import be.pxl.research.domain.*;
import be.pxl.research.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KitchenServiceTest {

    @Mock
    private KitchenOrderRepository kitchenOrderRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ColorTimerRepository colorTimerRepository;

    @Mock
    private OrderDishesRepository orderDishesRepository;

    @Mock
    private FamilyOrderRepository familyOrderRepository;
    @Mock
    private FamilyRepository familyRepository;

    @InjectMocks
    private KitchenService kitchenService;

    private Family family;
    private Dish dish;
    private OrderDishes orderDishes;
    private Order order;
    private KitchenOrder kitchenOrder;
    private ColorTimer colorTimer;

    @BeforeEach
    void setUp() {
        UUID familyId = UUID.randomUUID();

        family = new Family();
        family.setId(familyId);
        family.setFamilyName("Jansen");
        family.setTableNumber(3);
        family.setArrivedDateTime(LocalDateTime.of(2025, 4, 18, 12, 30));

        dish = new Dish();
        dish.setId(UUID.randomUUID());
        dish.setName("Pizza");
        dish.setPrice(10.5);
        dish.setForChildren(false);
        dish.setConsumptionBon(false);

        orderDishes = new OrderDishes();
        orderDishes.setDish(dish);
        orderDishes.setQuantity(2);
        orderDishes.setRemark("Zonder ui");
        orderDishes.setStatus("Verstuurd naar keuken");

        order = new Order();
        order.setFamily(family);
        order.setDishes(List.of(orderDishes));

        kitchenOrder = new KitchenOrder();
        kitchenOrder.setId(UUID.randomUUID());
        kitchenOrder.setFamilyId(family.getId());
        kitchenOrder.setTimerStart(Timestamp.valueOf("2025-04-18 12:00:00"));

        colorTimer = new ColorTimer();
        colorTimer.setId(UUID.randomUUID());
        colorTimer.setColorCode("#0000FF");
        colorTimer.setHours(1);
        colorTimer.setMinutes(30);
    }

    @Test
    void getKeukenOrder_shouldReturnCorrectKitchenDTO() {
        // Arrange
        FamilyOrder familyOrder = new FamilyOrder.Builder()
            .name("Pizza")
            .price(10.5)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(2)
            .done(1)
            .dishId(dish.getId())
            .remarks("Zonder ui")
            .status("Verstuurd naar keuken")
            .build();
        familyOrder.setId(UUID.randomUUID());
        familyOrder.setKitchenOrder(kitchenOrder);
        kitchenOrder.setFamilyOrders(List.of(familyOrder));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(family.getId())).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKeukenOrder();

        assertEquals(1, result.size());

        KitchenDTO dto = result.get(0);
        assertEquals(kitchenOrder.getId(), dto.getId());
        assertEquals("Jansen", dto.getFamilyName());
        assertEquals("12:30", dto.getFormattedTime());
        assertEquals(3, dto.getTableNumber());

        assertEquals(1, dto.getSentOrders().size());
        var sentOrder = dto.getSentOrders().get(0);
        assertEquals("Pizza", sentOrder.getName());
        assertEquals(2, sentOrder.getQuantity());
        assertEquals("Zonder ui", sentOrder.getRemarks());
        assertEquals("Verstuurd naar keuken", sentOrder.getStatus());
    }
    @Test
    void getKeukenOrder_shouldReturnOnbekendWhenArrivedDateTimeIsNull() {
        // Arrange
        family.setArrivedDateTime(null);

        FamilyOrder familyOrder = new FamilyOrder.Builder()
            .name("Pizza")
            .price(10.5)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(2)
            .done(1)
            .dishId(UUID.randomUUID())
            .remarks("Zonder ui")
            .status("Verstuurd naar keuken")
            .build();
        familyOrder.setId(UUID.randomUUID());
        familyOrder.setKitchenOrder(kitchenOrder);

        kitchenOrder.setFamilyOrders(List.of(familyOrder));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(family.getId())).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKeukenOrder();

        // Assert
        assertEquals(1, result.size());
        KitchenDTO dto = result.get(0);
        assertEquals("Onbekend", dto.getFormattedTime());
    }

    @Test
    void getKeukenOrder_shouldIncludeOrderWhenMusselAmountIsPositiveAndTimerActive() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        Family family = new Family();
        family.setId(familyId);
        family.setFamilyName("De Smet");
        family.setTableNumber(7);
        family.setArrivedDateTime(LocalDateTime.of(2025, 5, 1, 14, 0));

        FamilyOrder doneOrder = new FamilyOrder.Builder()
            .name("Mosselen")
            .price(18.0)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(2)
            .done(2)
            .dishId(UUID.randomUUID())
            .remarks("")
            .status("Klaar")
            .build();
        doneOrder.setId(UUID.randomUUID());

        KitchenOrder kitchenOrder = new KitchenOrder();
        kitchenOrder.setId(UUID.randomUUID());
        kitchenOrder.setFamilyId(familyId);
        kitchenOrder.setTimerStart(Timestamp.valueOf("2025-05-01 13:30:00"));
        kitchenOrder.setMusselTimerStart(Timestamp.valueOf("2025-05-01 13:45:00")); // actief
        kitchenOrder.setMusselAmount(3); // belangrijk: > 0
        kitchenOrder.setFamilyOrders(List.of(doneOrder));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKeukenOrder();

        // Assert
        assertEquals(1, result.size());
        KitchenDTO dto = result.get(0);
        assertEquals("14:00", dto.getFormattedTime());
        assertEquals(3, dto.getMusselAmount());
        assertNotNull(dto.getMusselTimerStart());
    }

    @Test
    void getKeukenOrder_shouldIncludeOrderIfMusselTimerActiveEvenIfAllDishesDone() {
        // Arrange
        FamilyOrder familyOrder = new FamilyOrder.Builder()
            .name("Mosselen")
            .price(20.0)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(2)
            .done(2)
            .dishId(UUID.randomUUID())
            .remarks("Zonder look")
            .status("Klaar")
            .build();
        familyOrder.setId(UUID.randomUUID());
        familyOrder.setKitchenOrder(kitchenOrder);

        // Alle gerechten klaar
        kitchenOrder.setFamilyOrders(List.of(familyOrder));

        // Actieve mossel-timer
        kitchenOrder.setMusselAmount(3);
        kitchenOrder.setMusselTimerStart(Timestamp.valueOf("2025-05-01 12:00:00"));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(family.getId())).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKeukenOrder();

        // Assert
        assertEquals(1, result.size()); // niet gefilterd!
        KitchenDTO dto = result.get(0);
        assertEquals(3, dto.getMusselAmount());
        assertNotNull(dto.getMusselTimerStart());
    }

    @Test
    void getKitchenColor_shouldReturnCorrectColorTimerDTO() {
        when(colorTimerRepository.findAll()).thenReturn(List.of(colorTimer));

        List<ColorTimerDTO> result = kitchenService.getKitchenColor();

        assertEquals(1, result.size());

        ColorTimerDTO dto = result.get(0);
        assertEquals(colorTimer.getId(), dto.getId());
        assertEquals("#0000FF", dto.getColorCode());
        assertEquals(1, dto.getHours());
        assertEquals(30, dto.getMinutes());
    }

    @Test
    void startMusselTimer_shouldUpdateMusselTimerAndAmount() {
        // Arrange
        StartMusselTimerRequest request = new StartMusselTimerRequest();
        request.setKitchenOrderId(kitchenOrder.getId());
        // request.setMusselTimerStart(Timestamp.valueOf("2025-04-18 12:30:00"));
        request.setMusselAmount(10);

        when(kitchenOrderRepository.findById(kitchenOrder.getId())).thenReturn(Optional.of(kitchenOrder));

        // Act
        kitchenService.startMusselTimer(request);

        // Assert
        verify(kitchenOrderRepository).save(kitchenOrder);
        assertEquals(request.getMusselAmount(), kitchenOrder.getMusselAmount());
        // Timer kan nu automatisch gezet zijn, dus alleen controleren dat hij niet null is
        assertNotNull(kitchenOrder.getMusselTimerStart());
    }

    @Test
    void startMusselTimer_shouldThrowExceptionWhenKitchenOrderNotFound() {
        // Arrange
        StartMusselTimerRequest request = new StartMusselTimerRequest();
        request.setKitchenOrderId(UUID.randomUUID());

        when(kitchenOrderRepository.findById(request.getKitchenOrderId())).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> kitchenService.startMusselTimer(request));
        assertEquals("KitchenOrder not found", exception.getMessage());
    }

    @Test
    void updateReadyDishes_shouldUpdateFamilyOrderCorrectly() {
        // Arrange
        UUID familyOrderId = UUID.randomUUID();

        FamilyOrder familyOrder = new FamilyOrder();
        familyOrder.setId(familyOrderId);
        familyOrder.setDone(1);
        familyOrder.setQuantity(3);

        UpdateKitchenOrderRequest updateRequest = new UpdateKitchenOrderRequest();
        updateRequest.setFamilyOrderId(familyOrderId);
        updateRequest.setPrepared(2); // totaal = 3 → status = "Klaar"

        when(familyOrderRepository.findById(familyOrderId)).thenReturn(Optional.of(familyOrder));

        // Act
        kitchenService.updateReadyDishes(updateRequest);

        // Assert
        assertEquals(3, familyOrder.getDone());
        assertEquals("Klaar", familyOrder.getStatus());
        verify(familyOrderRepository).save(familyOrder);
    }

    @Test
    void updateReadyDishes_shouldNotUpdateIfPreparedTooMuch() {
        // Arrange
        UUID familyOrderId = UUID.randomUUID();

        FamilyOrder familyOrder = new FamilyOrder();
        familyOrder.setId(familyOrderId);
        familyOrder.setDone(2);
        familyOrder.setQuantity(3);

        UpdateKitchenOrderRequest updateRequest = new UpdateKitchenOrderRequest();
        updateRequest.setFamilyOrderId(familyOrderId);
        updateRequest.setPrepared(2); // 2 + 2 = 4 → te veel

        when(familyOrderRepository.findById(familyOrderId)).thenReturn(Optional.of(familyOrder));

        // Act
        kitchenService.updateReadyDishes(updateRequest);

        // Assert
        assertEquals(2, familyOrder.getDone()); // geen verandering
        verify(familyOrderRepository, never()).save(familyOrder);
    }
    @Test
    void updateReadyDishes_shouldSetStatusToSentToKitchenWhenNotFullyDone() {
        // Arrange
        UUID familyOrderId = UUID.randomUUID();

        FamilyOrder familyOrder = new FamilyOrder();
        familyOrder.setId(familyOrderId);
        familyOrder.setDone(1);
        familyOrder.setQuantity(3); // Er is nog meer werk te doen

        UpdateKitchenOrderRequest request = new UpdateKitchenOrderRequest();
        request.setFamilyOrderId(familyOrderId);
        request.setPrepared(1); // 1 + 1 = 2 < 3 → dus NIET klaar

        when(familyOrderRepository.findById(familyOrderId)).thenReturn(Optional.of(familyOrder));

        // Act
        kitchenService.updateReadyDishes(request);

        // Assert
        assertEquals(2, familyOrder.getDone()); // 1 + 1 = 2
        assertEquals("Verstuurd naar keuken", familyOrder.getStatus()); // STATUS_SENT_TO_KITCHEN
        verify(familyOrderRepository).save(familyOrder);
    }

    @Test
    void getKitchenHistory_shouldReturnCorrectKitchenDTOList() {
        // Arrange
        FamilyOrder familyOrder = new FamilyOrder.Builder()
            .name("Pizza")
            .price(10.5)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(2)
            .done(2)
            .dishId(UUID.randomUUID())
            .remarks("Zonder ui")
            .status("Klaar")
            .build();
        familyOrder.setId(UUID.randomUUID());
        familyOrder.setKitchenOrder(kitchenOrder);

        kitchenOrder.setFamilyOrders(List.of(familyOrder));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(family.getId())).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKitchenHistory();

        // Assert
        assertEquals(1, result.size());

        KitchenDTO dto = result.get(0);
        assertEquals(kitchenOrder.getId(), dto.getId());
        assertEquals(family.getFamilyName(), dto.getFamilyName());
        assertEquals(family.getTableNumber(), dto.getTableNumber());
        assertEquals("12:30", dto.getFormattedTime());
        assertEquals(kitchenOrder.getTimerStart(), dto.getTimerStart());
        assertEquals(kitchenOrder.getMusselTimerStart(), dto.getMusselTimerStart());
        assertEquals(kitchenOrder.getMusselAmount(), dto.getMusselAmount());

        assertEquals(1, dto.getSentOrders().size());
        var sentOrder = dto.getSentOrders().get(0);
        assertEquals(familyOrder.getId(), sentOrder.getId());
        assertEquals(familyOrder.getName(), sentOrder.getName());
        assertEquals(familyOrder.getRemarks(), sentOrder.getRemarks());
        assertEquals(familyOrder.getQuantity(), sentOrder.getQuantity());
        assertEquals(familyOrder.getDone(), sentOrder.getDone());
        assertEquals(familyOrder.getStatus(), sentOrder.getStatus());
    }

    @Test
    void getKitchenHistory_shouldReturnOnbekendWhenArrivedDateTimeIsNull() {
        // Arrange
        family.setArrivedDateTime(null);

        FamilyOrder familyOrder = new FamilyOrder.Builder()
            .name("Mosselen")
            .price(15.0)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(1)
            .done(1)
            .dishId(UUID.randomUUID())
            .remarks("Zonder look")
            .status("Klaar")
            .build();
        familyOrder.setId(UUID.randomUUID());
        familyOrder.setKitchenOrder(kitchenOrder);
        kitchenOrder.setFamilyOrders(List.of(familyOrder));

        when(kitchenOrderRepository.findAll()).thenReturn(List.of(kitchenOrder));
        when(familyRepository.findById(family.getId())).thenReturn(Optional.of(family));

        // Act
        List<KitchenDTO> result = kitchenService.getKitchenHistory();

        // Assert
        assertEquals(1, result.size());
        KitchenDTO dto = result.get(0);

        assertEquals("Onbekend", dto.getFormattedTime());
    }

    @Test
    void restoreKitchenOrder_shouldResetTimerAndOrderDishes() {
        // Arrange
        UUID kitchenOrderId = kitchenOrder.getId();

        FamilyOrder familyOrder1 = new FamilyOrder.Builder()
            .name("Pizza")
            .price(10.5)
            .isForChildren(false)
            .isConsumptionBon(false)
            .quantity(3)
            .done(2)
            .dishId(UUID.randomUUID())
            .remarks("Extra")
            .status("Klaar")
            .build();
        familyOrder1.setId(UUID.randomUUID());
        familyOrder1.setKitchenOrder(kitchenOrder);

        FamilyOrder familyOrder2 = new FamilyOrder.Builder()
            .name("Pasta")
            .price(9.5)
            .isForChildren(true)
            .isConsumptionBon(false)
            .quantity(1)
            .done(1)
            .dishId(UUID.randomUUID())
            .remarks("Zonder kaas")
            .status("Klaar")
            .build();
        familyOrder2.setId(UUID.randomUUID());
        familyOrder2.setKitchenOrder(kitchenOrder);

        kitchenOrder.setFamilyOrders(List.of(familyOrder1, familyOrder2));
        kitchenOrder.setMusselAmount(5);
        kitchenOrder.setMusselTimerStart(Timestamp.valueOf("2025-04-18 12:30:00"));

        when(kitchenOrderRepository.findById(kitchenOrderId)).thenReturn(Optional.of(kitchenOrder));

        // Act
        kitchenService.restoreKitchenOrder(kitchenOrderId);

        // Assert
        assertNull(kitchenOrder.getMusselTimerStart());
        assertEquals(0, kitchenOrder.getMusselAmount());

        for (FamilyOrder order : kitchenOrder.getFamilyOrders()) {
            assertEquals(0, order.getDone());
            assertEquals(Status.PREPARING.getBeschrijving(), order.getStatus());
            verify(familyOrderRepository).save(order);
        }

        verify(kitchenOrderRepository).save(kitchenOrder);
    }


}
