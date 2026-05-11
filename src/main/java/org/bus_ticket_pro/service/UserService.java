package org.bus_ticket_pro.service;

import org.bus_ticket_pro.dto.RegisterRequest;
import org.bus_ticket_pro.entity.Role;
import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.entity.User.UserProfile;
import org.bus_ticket_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public User register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại!");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.PASSENGER);

        UserProfile profile = new UserProfile();
        profile.setUser(user);
        profile.setFullName(req.getFullName());
        profile.setPhone(req.getPhone());
        profile.setEmail(req.getEmail());

        user.setProfile(profile);

        return userRepository.save(user);
    }

    // ==================== THÊM MỚI CHO CORE-03 ====================

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng: " + username));
    }

    @Transactional
    public void updateProfile(String username, User updatedUser) {
        User user = findByUsername(username);
        UserProfile profile = user.getProfile();

        // Nếu chưa có profile thì tạo mới
        if (profile == null) {
            profile = new UserProfile();
            profile.setUser(user);
            user.setProfile(profile);
        }

        // Cập nhật thông tin profile
        if (updatedUser.getProfile() != null) {
            profile.setFullName(updatedUser.getProfile().getFullName());
            profile.setPhone(updatedUser.getProfile().getPhone());
            profile.setEmail(updatedUser.getProfile().getEmail());
        }

        userRepository.save(user);
    }

    // ==================== HỖ TRỢ KHÁC ====================

    public Optional<User> findOptionalByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }


}