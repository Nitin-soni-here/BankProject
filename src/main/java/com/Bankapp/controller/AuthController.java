package com.Bankapp.controller;

import com.Bankapp.dto.AuthRequest;
import com.Bankapp.dto.AuthResponse;
import com.Bankapp.entity.User;
import com.Bankapp.pojo.userLogin;
import com.Bankapp.repository.UserRepository;
import com.Bankapp.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;


@Controller
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    // ❌ Old method - disabled intentionally
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        return ResponseEntity.badRequest().body(
                "Use /signup with JSON body {email, name, password}"
        );
    }

    // ✅ Proper Signup Endpoint
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Map<String, String> body) {
        try {
            String email = body.get("email");
            String name = body.get("name");
            String password = body.get("password");

            if (email == null || password == null) {
                return ResponseEntity.badRequest().body("Email and password are required");
            }

            User u = new User();
            u.setEmail(email);
            u.setName(name);

            AuthResponse response = authService.register(u, password);
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Login Endpoint
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
//        try {
//            AuthResponse response = authService.authenticate(req);
//            System.out.println("auth : "+response);
//            return ResponseEntity.ok(response);
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(401).body(e.getMessage());
//        }
//    }

    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
    public String login(@ModelAttribute("loginRequest") userLogin loginRequest, Model model, HttpSession session, RedirectAttributes redirectAttributes) {
        AuthRequest req = new AuthRequest();
        req.setEmail(loginRequest.getEmail());
        req.setPassword(loginRequest.getPassword());
        try {
            AuthResponse response = authService.authenticate(req);
            model.addAttribute("token", response.getToken());
            Long userId=userRepository.finduserIdByEmail(loginRequest.getEmail()).orElseThrow(()->
                    new RuntimeException("User not found"));
            session.setAttribute("userId", userId);
            session.setAttribute("session", session.getId());

            return "views/token";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials");
            return "redirect:/api/users/login";
        }
    }

}
