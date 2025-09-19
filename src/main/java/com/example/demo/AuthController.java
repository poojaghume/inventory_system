package com.example.demo;

import java.io.IOException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword) {

        Optional<User> optionalUser = userRepo.findByUsername(username);
        if (optionalUser.isPresent()) {
            return "Username already exists!";
        }

        if (!password.equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        userRepo.save(new User(username, password));
        return "User registered successfully!";
    }

    @PostMapping("/login")
    public void login(@RequestParam String username,
                      @RequestParam String password,
                      HttpServletResponse response) throws IOException {

        Optional<User> optionalUser = userRepo.findByUsername(username);

        if (optionalUser.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("User not found! Please register first.");
            return;
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(password)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Incorrect password!");
            return;
        }

        response.sendRedirect("/dashboard.html");
    }
}
