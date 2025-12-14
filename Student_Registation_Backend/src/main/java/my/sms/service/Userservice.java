package my.sms.service;

import my.sms.model.User;
import my.sms.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Userservice {

    @Autowired
    private Userrepo userRepository;

    // Register new user
    public User registerUser(User user) {

        // Check if email already used
        User existing = userRepository.findByEmail(user.getEmail());
        if (existing != null) {
            return null;
        }

        // Set default role if empty
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("Customer");   // ⭐ Default role
        }

        return userRepository.save(user);
    }

    // Login user
    public User loginUser(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
}
