//package com.intermediate.taskmanagerbackend.service;
//
//import com.intermediate.taskmanagerbackend.config.UserPrinciple;
//import com.intermediate.taskmanagerbackend.entity.User;
//import com.intermediate.taskmanagerbackend.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.nio.file.attribute.UserPrincipal;
//import java.util.Optional;
//
//@Service
//public class MyUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
//        Optional<User> user=userRepository.findByEmail(username);
//        if(user.isEmpty()) throw new UsernameNotFoundException("User not found");
//        return new UserPrinciple(user.get());
//
//    }
//}
