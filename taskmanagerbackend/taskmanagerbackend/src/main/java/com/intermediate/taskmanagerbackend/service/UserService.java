package com.intermediate.taskmanagerbackend.service;

import com.intermediate.taskmanagerbackend.dto.UserDTO;
import com.intermediate.taskmanagerbackend.entity.User;
import com.intermediate.taskmanagerbackend.exception.ResourceAlreadyExistsException;
import com.intermediate.taskmanagerbackend.exception.ResourceNotFoundException;
import com.intermediate.taskmanagerbackend.mapper.UserMapper;
import com.intermediate.taskmanagerbackend.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService{
    private final UserRepository userRepository;

    public UserDTO getUserById(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id: " + id));
        return UserMapper.toUserDTO(user);
    }

    public UserDTO getUserByEmail(String email){
        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User not found with email: " + email));
        return UserMapper.toUserDTO(user);
    }

    public UserDTO updateUser(Long id,UserDTO userDTO){
        User user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id: " + id));
        if(userDTO.getName()!=null){
            user.setName(userDTO.getName());
        }
        if(userDTO.getEmail()!=null && !userDTO.getEmail().equals(user.getEmail())){
            if(userRepository.existsByEmail(userDTO.getEmail())){
                throw new ResourceAlreadyExistsException("Email already exists");
            }
            user.setEmail(userDTO.getEmail());
        }
        if(userDTO.getIsActive() != null){
            user.setActive(userDTO.getIsActive());
        }

        User updatedUser=userRepository.save(user);
        return UserMapper.toUserDTO(updatedUser);
    }

    public void deactivateUser(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id: " + id));
        user.setActive(false);
        userRepository.save(user);
    }
}
