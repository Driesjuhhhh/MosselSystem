package be.pxl.research.service;

import be.pxl.research.api.request.UpdateKitchenOrderRequest;
import be.pxl.research.api.response.ColorTimerDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.KitchenDTO;
import be.pxl.research.api.request.StartMusselTimerRequest;
import be.pxl.research.domain.*;
import be.pxl.research.repository.*;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class KitchenService {

    private final KitchenOrderRepository kitchenOrderRepository;
    private final ColorTimerRepository colorTimerRepository;
    private final FamilyOrderRepository familyOrderRepository;
    private final FamilyRepository familyRepository;


    private static final String STATUS_SENT_TO_KITCHEN = "Verstuurd naar keuken"; // New constant
    private static final String STATUS_DONE = "Klaar"; // New constant


    public KitchenService(KitchenOrderRepository kitchenOrderRepository, ColorTimerRepository colorTimerRepository, FamilyOrderRepository familyOrderRepository, FamilyRepository familyRepository) {
        this.kitchenOrderRepository = kitchenOrderRepository;
        this.colorTimerRepository = colorTimerRepository;
        this.familyOrderRepository = familyOrderRepository;
        this.familyRepository = familyRepository;
    }

    public List<KitchenDTO> getKeukenOrder() {
        List<KitchenOrder> kitchenOrders = kitchenOrderRepository.findAll();

        return kitchenOrders.stream()
                .filter(order -> {
                    boolean allDishesDone = order.getSentOrders().stream()
                            .allMatch(d -> d.getDone() >= d.getQuantity());

                    boolean musselTimerActive = order.getMusselTimerStart() != null
                            && order.getMusselAmount() > 0;

                    return !(allDishesDone && !musselTimerActive);
                })
                .map(order -> {
            List<FamilyOrderDTO> familyOrderDTOs = order.getSentOrders().stream()

                    .map(dish -> new FamilyOrderDTO.Builder()
                            .id(dish.getId())
                            .name(dish.getName())
                            .price(dish.getPrice())
                            .isForChildren(dish.isForChildren())
                            .isConsumptionBon(dish.isConsumptionBon())
                            .quantity(dish.getQuantity())
                            .done(dish.getDone())
                            .dishId(dish.getDishId())
                            .remarks(dish.getRemarks())
                            .status(dish.getStatus())
                            .build()
                    ).toList();

            Family family = familyRepository.findById(order.getFamilyId())
                    .orElseThrow(() -> new IllegalArgumentException("Family not found"));
            return new KitchenDTO.Builder()
                    .id(order.getId())
                    .tableNumber(family.getTableNumber())
                    .familyName(family.getFamilyName())
                    .timerStart(order.getTimerStart())
                    .formattedTime(family.getArrivedDateTime() != null
                            ? family.getArrivedDateTime().format(DateTimeFormatter.ofPattern("HH:mm"))
                            : "Onbekend")
                    .sentOrders(familyOrderDTOs)
                    .musselTimerStart(order.getMusselTimerStart())
                    .musselAmount(order.getMusselAmount())
                    .build();
        }).toList();
    }

    public List<ColorTimerDTO> getKitchenColor(){
        return colorTimerRepository.findAll().stream()
                .map(color -> new ColorTimerDTO(color.getId(),
                        color.getColorCode(), color.getHours(), color.getMinutes()))
                .toList();
    }

    public void startMusselTimer(StartMusselTimerRequest request) {
        KitchenOrder kitchenOrder = kitchenOrderRepository.findById(request.getKitchenOrderId())
                .orElseThrow(() -> new IllegalArgumentException("KitchenOrder not found"));

        kitchenOrder.setMusselTimerStart(request.getMusselTimerStart());
        kitchenOrder.setMusselAmount(request.getMusselAmount());
        kitchenOrderRepository.save(kitchenOrder);
    }

    public void updateReadyDishes(UpdateKitchenOrderRequest request) {
            FamilyOrder familyOrder = familyOrderRepository.findById(request.getFamilyOrderId())
                    .orElseThrow(() -> new IllegalArgumentException("FamilyOrder not found"));
            if (familyOrder.getDone() + request.getPrepared() <= familyOrder.getQuantity()) {
                familyOrder.setDone(familyOrder.getDone() + request.getPrepared());
                if(familyOrder.getDone() == familyOrder.getQuantity()) {
                    familyOrder.setStatus(STATUS_DONE);
                }
                else {
                    familyOrder.setStatus(STATUS_SENT_TO_KITCHEN);
                }
                familyOrderRepository.save(familyOrder);
            }
    }

    public List<KitchenDTO> getKitchenHistory() {
        List<KitchenOrder> kitchenOrders = kitchenOrderRepository.findAll();

        return kitchenOrders.stream().map(order -> {
            List<FamilyOrderDTO> familyOrderDTOs = order.getSentOrders().stream()
                    .map(dish -> new FamilyOrderDTO.Builder()
                            .id(dish.getId())
                            .name(dish.getName())
                            .price(dish.getPrice())
                            .isForChildren(dish.isForChildren())
                            .isConsumptionBon(dish.isConsumptionBon())
                            .quantity(dish.getQuantity())
                            .done(dish.getDone())
                            .dishId(dish.getDishId())
                            .remarks(dish.getRemarks())
                            .status(dish.getStatus())
                            .build()
                    ).toList();

            Family family = familyRepository.findById(order.getFamilyId())
                    .orElseThrow(() -> new IllegalArgumentException("Family not found"));
            return new KitchenDTO.Builder()
                    .id(order.getId())
                    .tableNumber(family.getTableNumber())
                    .familyName(family.getFamilyName())
                    .timerStart(order.getTimerStart())
                    .formattedTime(family.getArrivedDateTime() != null
                            ? family.getArrivedDateTime().format(DateTimeFormatter.ofPattern("HH:mm"))
                            : "Onbekend")
                    .sentOrders(familyOrderDTOs)
                    .musselTimerStart(order.getMusselTimerStart())
                    .musselAmount(order.getMusselAmount())
                    .build();
        }).toList();
    }

    public void restoreKitchenOrder(UUID id) {
        KitchenOrder kitchenOrder = kitchenOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("KitchenOrder not found"));

        kitchenOrder.setMusselTimerStart(null);
        kitchenOrder.setMusselAmount(0);
        kitchenOrderRepository.save(kitchenOrder);

        List<FamilyOrder> familyOrders = kitchenOrder.getSentOrders();

        for (FamilyOrder dish : familyOrders) {
            dish.setDone(0);
            dish.setStatus(Status.PREPARING.getBeschrijving());
            familyOrderRepository.save(dish);
        }
    }
}
