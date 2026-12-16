package kh.edu.istad.ecommerce.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class Datalnitialization {
    private final UserRepository userRepository;

    @Value("${app.seed.user-password:}")
    private String seedUserPassword;

    @PostConstruct
    void init() {
        if (seedUserPassword.isBlank()) {
            log.info("Skipping starter-user initialization because SEED_USER_PASSWORD is not configured");
            return;
        }

        if (userRepository.count() == 0) {
            // insert user into table m1_users
            // 1. Create entity object
            User user = new User();
            user.setFullName("Administrator");
            user.setUsername("admin");
            user.setPassword(seedUserPassword);
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Editor");
            user2.setUsername("editor");
            user2.setPassword(seedUserPassword);
            user2.setIsActive(true);

            User user3 = new User();
            user3.setFullName("KenikeKenn");
            user3.setUsername("Kenn");
            user3.setPassword(seedUserPassword);
            user3.setIsActive(false);

            // 2. Invoke repository method
            userRepository.save(user);
            userRepository.save(user2);
            userRepository.save(user3);
        }
    }
}
