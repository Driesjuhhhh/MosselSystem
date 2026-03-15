package be.pxl.research.config;

import be.pxl.research.domain.ColorTimer;
import be.pxl.research.domain.Date;
import be.pxl.research.domain.Dish;
import be.pxl.research.domain.User;
import be.pxl.research.domain.UserRole;
import be.pxl.research.repository.ColorTimerRepository;
import be.pxl.research.repository.DateRepository;
import be.pxl.research.repository.DishRepository;
import be.pxl.research.repository.FamilyOrderRepository;
import be.pxl.research.repository.FamilyRepository;
import be.pxl.research.repository.KitchenOrderRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.OrderRepository;
import be.pxl.research.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class DemoDataService {

    private static final Logger logger = LoggerFactory.getLogger(DemoDataService.class);
    private static final String DEMO_PASSWORD = "securepassword";

    private final BCryptPasswordEncoder passwordEncoder;
    private final DishRepository dishRepository;
    private final UserRepository userRepository;
    private final DateRepository dateRepository;
    private final ColorTimerRepository colorTimerRepository;
    private final FamilyRepository familyRepository;
    private final OrderRepository orderRepository;
    private final OrderDishesRepository orderDishesRepository;
    private final KitchenOrderRepository kitchenOrderRepository;
    private final FamilyOrderRepository familyOrderRepository;

    public DemoDataService(
            BCryptPasswordEncoder passwordEncoder,
            DishRepository dishRepository,
            UserRepository userRepository,
            DateRepository dateRepository,
            ColorTimerRepository colorTimerRepository,
            FamilyRepository familyRepository,
            OrderRepository orderRepository,
            OrderDishesRepository orderDishesRepository,
            KitchenOrderRepository kitchenOrderRepository,
            FamilyOrderRepository familyOrderRepository) {
        this.passwordEncoder = passwordEncoder;
        this.dishRepository = dishRepository;
        this.userRepository = userRepository;
        this.dateRepository = dateRepository;
        this.colorTimerRepository = colorTimerRepository;
        this.familyRepository = familyRepository;
        this.orderRepository = orderRepository;
        this.orderDishesRepository = orderDishesRepository;
        this.kitchenOrderRepository = kitchenOrderRepository;
        this.familyOrderRepository = familyOrderRepository;
    }

    @Transactional
    public void initializeDemoData() {
        if (userRepository.count() > 0 || dishRepository.count() > 0) {
            logger.info("Demo data already present, skipping initial seed.");
            return;
        }

        seedDemoData();
    }

    @Transactional
    @Scheduled(cron = "${demo.reset.cron:0 0 4 ? * MON}")
    public void resetDemoDataWeekly() {
        logger.info("Starting weekly demo data reset.");
        clearDemoData();
        seedDemoData();
        logger.info("Weekly demo data reset completed.");
    }

    private void clearDemoData() {
        familyOrderRepository.deleteAll();
        kitchenOrderRepository.deleteAll();
        orderDishesRepository.deleteAll();
        orderRepository.deleteAll();
        familyRepository.deleteAll();
        colorTimerRepository.deleteAll();
        dateRepository.deleteAll();
        dishRepository.deleteAll();
        userRepository.deleteAll();
    }

    private void seedDemoData() {
        String hashedPassword = passwordEncoder.encode(DEMO_PASSWORD);

        userRepository.save(new User(null, "admin@example.com", hashedPassword, "admin", UserRole.ADMIN));
        userRepository.save(new User(null, "zaal@example.com", hashedPassword, "zaal", UserRole.ZAAL));
        userRepository.save(new User(null, "keuken@example.com", hashedPassword, "keuken", UserRole.KEUKEN));
        userRepository.save(new User(null, "kassa@example.com", hashedPassword, "kassa", UserRole.KASSA));
        userRepository.save(new User(null, "keukenverantwoordelijke@example.com", hashedPassword, "kassaverantwoordelijke", UserRole.KEUKENVERANTW));
        logger.info("Demo accounts loaded.");

        dishRepository.save(new Dish(null, "Mosselen natuur", 22.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen witte wijn", 24.00, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen Provençaals", 25.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen met look", 23.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen met roomsaus", 24.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselkroketten", 12.50, true, false, null));
        dishRepository.save(new Dish(null, "Frietjes", 8.50, true, false, null));
        dishRepository.save(new Dish(null, "Spaghetti", 10.50, true, false, null));
        dishRepository.save(new Dish(null, "Consumptie Bon", 3, false, true, null));
        logger.info("Demo dishes loaded.");

        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 0)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 15)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 30)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 14, 10, 0)));
        logger.info("Demo dates loaded.");

        colorTimerRepository.save(new ColorTimer("#008000", 0, 0));
        colorTimerRepository.save(new ColorTimer("#FFA500", 0, 1));
        colorTimerRepository.save(new ColorTimer("#FF0000", 0, 2));
        logger.info("Demo timers loaded.");
    }
}
