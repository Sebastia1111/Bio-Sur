package cl.biosur.backend.controller;

import cl.biosur.backend.model.User;
import cl.biosur.backend.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. LOGIN: POST /api/users/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        if (password == null) {
            password = loginRequest.get("passwordHash");
        }

        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required"));
        }

        Optional<User> userOpt = userRepository.findByEmail(email.trim());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found"));
        }

        User user = userOpt.get();
        if (!password.equals(user.getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid password"));
        }

        return ResponseEntity.ok(user);
    }

    // 2. REGISTRO: POST /api/users o POST /api/users/register
    @PostMapping
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        return processRegistration(user);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUserEndpoint(@Valid @RequestBody User user) {
        return processRegistration(user);
    }

    private ResponseEntity<?> processRegistration(User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email is required"));
        }
        if (userRepository.existsByEmail(user.getEmail().trim())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email is already registered"));
        }

        // Valida o asigna un rol predeterminado si no se especifica
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole(User.ROLE_OPERARIO);
        } else {
            user.setRole(user.getRole());
        }

        User savedUser = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    // 3. RECUPERACIÓN / CAMBIO DE CONTRASEÑA: POST /api/users/recover-password
    @PostMapping("/recover-password")
    public ResponseEntity<?> recoverPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String newPassword = request.get("newPassword");
        if (newPassword == null) {
            newPassword = request.get("password");
        }

        if (email == null || email.isBlank() || newPassword == null || newPassword.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email and newPassword are required"));
        }

        Optional<User> userOpt = userRepository.findByEmail(email.trim());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User with this email was not found"));
        }

        User user = userOpt.get();
        user.setPasswordHash(newPassword);
        User updatedUser = userRepository.save(user);

        return ResponseEntity.ok(Map.of(
                "message", "Password updated successfully",
                "user", updatedUser
        ));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        return recoverPassword(request);
    }

    // 4. MODIFICACIÓN DE PERFIL: PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUserProfile(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found with id: " + id));
        }

        User existingUser = userOpt.get();

        if (userDetails.getFullName() != null) {
            existingUser.setFullName(userDetails.getFullName());
        }
        if (userDetails.getPhone() != null) {
            existingUser.setPhone(userDetails.getPhone());
        }
        if (userDetails.getRole() != null && !userDetails.getRole().isBlank()) {
            existingUser.setRole(userDetails.getRole());
        }
        if (userDetails.getPasswordHash() != null && !userDetails.getPasswordHash().isBlank()) {
            existingUser.setPasswordHash(userDetails.getPasswordHash());
        }
        if (userDetails.getEmail() != null && !userDetails.getEmail().isBlank() && !userDetails.getEmail().equals(existingUser.getEmail())) {
            if (userRepository.existsByEmail(userDetails.getEmail().trim())) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email already in use by another user"));
            }
            existingUser.setEmail(userDetails.getEmail().trim());
        }

        User updatedUser = userRepository.save(existingUser);
        return ResponseEntity.ok(updatedUser);
    }

    // 5. OBTENER TODOS LOS USUARIOS (O FILTRAR POR ROL)
    @GetMapping
    public List<User> getAllUsers(@RequestParam(required = false) String role) {
        if (role != null && !role.isBlank()) {
            return userRepository.findAll().stream()
                    .filter(u -> role.equalsIgnoreCase(u.getRole()))
                    .toList();
        }
        return userRepository.findAll();
    }

    // 6. OBTENER USUARIO POR ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found with id: " + id));
    }

    // 7. ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found with id: " + id));
    }
}
