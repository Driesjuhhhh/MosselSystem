package be.pxl.research.config;

import be.pxl.research.domain.*;
import be.pxl.research.repository.ColorTimerRepository;
import be.pxl.research.repository.DateRepository;
import be.pxl.research.repository.DishRepository;
import be.pxl.research.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

@Component
@Profile("!test")
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    private final DishRepository dishRepository;
    private final UserRepository userRepository;
    private final DateRepository dateRepository;
    private final ColorTimerRepository colorTimerRepository;

    public DataLoader(UserRepository userRepository, DishRepository dishRepository, DateRepository dateRepository, ColorTimerRepository colorTimerRepository) {
        this.userRepository = userRepository;
        this.dishRepository = dishRepository;
        this.dateRepository = dateRepository;
        this.colorTimerRepository = colorTimerRepository;
    }

    @Override
    public void run(String... args) {
        String hashedPassword = passwordEncoder.encode("securepassword");
        userRepository.save(new User(null, "admin@example.com", hashedPassword, "admin", UserRole.ADMIN));
        userRepository.save(new User(null, "zaal@example.com", hashedPassword, "zaal", UserRole.ZAAL));
        userRepository.save(new User(null, "keuken@example.com", hashedPassword, "keuken", UserRole.KEUKEN));
        userRepository.save(new User(null, "kassa@example.com", hashedPassword, "kassa", UserRole.KASSA));
        userRepository.save(new User(null, "keukenverantwoordelijke@example.com", hashedPassword, "kassaverantwoordelijke", UserRole.KEUKENVERANTW));

        logger.info("Accounts zijn ingeladen!");

        dishRepository.save(new Dish(null, "Mosselen natuur", 22.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen witte wijn", 24.00, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen Provençaals", 25.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen met look", 23.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselen met roomsaus", 24.50, false, false, null));
        dishRepository.save(new Dish(null, "Mosselkroketten", 12.50, true, false, null));
        dishRepository.save(new Dish(null, "Frietjes", 8.50, true, false, null));
        dishRepository.save(new Dish(null, "Spaghetti", 10.50, true, false, null));
        dishRepository.save(new Dish(null, "Consumptie Bon", 3, false, true, null));

        logger.info("Mosselgerechten zijn ingeladen!");

        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 0)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 15)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 12, 10, 30)));
        dateRepository.save(new Date(null, LocalDateTime.of(2025, 3, 14, 10, 0)));

        logger.info("Dates zijn ingeladen!");

        colorTimerRepository.save(new ColorTimer("#008000", 0, 0));
        colorTimerRepository.save(new ColorTimer("#FFA500", 0, 1));
        colorTimerRepository.save(new ColorTimer("#FF0000", 0, 2));

        logger.info("colors zijn ingeladen!");

    }
}