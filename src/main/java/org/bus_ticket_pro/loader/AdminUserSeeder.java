package org.bus_ticket_pro.loader;

import org.bus_ticket_pro.entity.Role;
import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.entity.User.UserProfile;
import org.bus_ticket_pro.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        seedUser("admin", "admin123", Role.ADMIN,
                "Administrator", "0987654321", "admin@buspro.vn");

        seedUser("staff01", "staff123", Role.STAFF,
                "Staff One", "0912345678", "staff01@buspro.vn");
    }

    private void seedUser(String username,
                          String rawPassword,
                          Role role,
                          String fullName,
                          String phone,
                          String email) {

        if (userRepository.findByUsername(username).isEmpty()) {

            // ===== USER =====
            User user = new User();
            user.setUsername(username);
            user.setPasswordHash(passwordEncoder.encode(rawPassword));
            user.setRole(role);
            user.setEnabled(true);

            // ===== PROFILE (CORE-03) =====
            UserProfile profile = new UserProfile();
            profile.setUser(user);
            profile.setFullName(fullName);
            profile.setPhone(phone);
            profile.setEmail(email);

            user.setProfile(profile);

            userRepository.save(user);

            System.out.println(" Created user + profile: " + username);
        }
    }
}