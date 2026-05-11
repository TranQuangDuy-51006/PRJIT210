package org.bus_ticket_pro.service;

import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.entity.User.UserProfile;
import org.bus_ticket_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;

    public User getCurrentUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional
    public void updateProfile(String username, String fullName, String phone, String email) {

        User user = getCurrentUser(username);

        // tạo profile nếu null
        if (user.getProfile() == null) {
            UserProfile profile = new UserProfile();
            profile.setUser(user);
            user.setProfile(profile);
        }

        user.getProfile().setFullName(fullName);
        user.getProfile().setPhone(phone);
        user.getProfile().setEmail(email);

        userRepository.save(user);
    }
}