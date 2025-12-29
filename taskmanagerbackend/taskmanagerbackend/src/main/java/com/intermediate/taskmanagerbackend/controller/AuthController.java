package com.intermediate.taskmanagerbackend.controller;
//
//import com.intermediate.taskmanagerbackend.config.JwtUtil;
//import com.intermediate.taskmanagerbackend.dto.LoginRequest;
//import com.intermediate.taskmanagerbackend.dto.RegisterRequest;
//import com.intermediate.taskmanagerbackend.dto.UserDTO;
//import com.intermediate.taskmanagerbackend.service.AuthService;
//import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import javax.management.remote.JMXAuthenticator;
//
//@RestController
//@AllArgsConstructor
//@RequestMapping("/api/auth")
//@CrossOrigin(origins = "http://localhost:5173")
//public class AuthController {
//
////    @GetMapping("/hello")
////    public String hello() {
////        return "Hello! You are authenticated via Keycloak JWT.";
////    }
//
//    private AuthService authService;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    @PostMapping("/register")
//    public ResponseEntity<UserDTO> register(@RequestBody RegisterRequest request){
//        UserDTO userDTO=authService.register(request.getName(), request.getEmail(), request.getPassword());
//        return ResponseEntity.ok(userDTO);
//    }
//

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

////    @PostMapping("/login")
////    public ResponseEntity<UserDTO> login(@RequestBody LoginRequest request){
////        UserDTO userDTO=authService.login(request.getEmail(), request.getPassword());
////        return ResponseEntity.ok(userDTO);
////    }
//
//
//    @PostMapping("/login")
//    public String login(@RequestBody LoginRequest request) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
//        );
//
//        // Mark user as authenticated
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//
//        // Get role of the authenticated user
//        String role = authentication.getAuthorities().stream()
//                .map(GrantedAuthority::getAuthority)
//                .findFirst()
//                .orElse("USER");
//
//        // Generate JWT token
//        return jwtUtil.generateToken(request.getEmail(), role);
//    }
//
//}


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/health")
    public String health() {
        return "Auth handled by Keycloak";
    }
}
