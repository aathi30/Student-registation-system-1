package my.sms.controller;

import my.sms.model.User;
import my.sms.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class Usercontroller {

    @Autowired
    private Userservice userService;

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        User savedUser = userService.registerUser(user);

        if (savedUser == null) {
            return ResponseEntity
                    .status(400)
                    .body("Email already registered!");
        }

        return ResponseEntity.ok("User registered successfully!");
    }

    // Login with ROLE support
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User existingUser = userService.loginUser(user.getEmail(), user.getPassword());

        if (existingUser != null) {

            // Create JSON response with role
            Map<String, Object> response = new HashMap<>();
            response.put("id", existingUser.getId());
            response.put("name", existingUser.getName());
            response.put("email", existingUser.getEmail());
            response.put("role", existingUser.getRole()); // ⭐ ROLE INCLUDED

            return ResponseEntity.ok(response);
        }

        return ResponseEntity
                .status(401)
                .body("Invalid email or password!");
    }
}
