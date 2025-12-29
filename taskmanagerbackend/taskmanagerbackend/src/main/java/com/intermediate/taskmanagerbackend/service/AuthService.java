//package com.intermediate.taskmanagerbackend.service;
//
//import com.intermediate.taskmanagerbackend.dto.UserDTO;
//import com.intermediate.taskmanagerbackend.entity.Role;
//import com.intermediate.taskmanagerbackend.entity.User;
//import com.intermediate.taskmanagerbackend.exception.*;
//import com.intermediate.taskmanagerbackend.mapper.UserMapper;
//import com.intermediate.taskmanagerbackend.repository.UserRepository;
//import lombok.AllArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@AllArgsConstructor
//public class AuthService {
//    private UserRepository userRepository;
//    private PasswordEncoder passwordEncoder;
//
//    public UserDTO register(String name,String email,String password){
//        if(userRepository.existsByEmail(email)){
//            throw new ResourceAlreadyExistsException("Email already exists");
//        }
//        if (name == null || name.isBlank()) {
//            throw new BadRequestException("Name cannot be empty");
//        }
//        if (password == null || password.length() < 6) {
//            throw new ValidationException("Password must be at least 6 characters");
//        }
//        User user=new User();
//        user.setName(name);
//        user.setEmail(email);
//        user.setPassword(passwordEncoder.encode(password));
//        user.setRole(Role.USER);
//        user.setActive(true);
//
//        User savedUser=userRepository.save(user);
//        return UserMapper.toUserDTO(savedUser);
//    }
//
//    public UserDTO login(String email,String password){
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Invalid email or password")
//                );
//        if(!user.isActive()){
//            throw new UserInactiveException("User account is deactivated");
//        }
//        if(!passwordEncoder.matches(password,user.getPassword())){
//            throw new BadRequestException("Invalid email or password");
//        }
//        return UserMapper.toUserDTO(user);
//    }
//
//}
