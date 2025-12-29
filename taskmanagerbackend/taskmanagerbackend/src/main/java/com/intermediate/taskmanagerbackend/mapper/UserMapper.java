package com.intermediate.taskmanagerbackend.mapper;

import com.intermediate.taskmanagerbackend.dto.UserDTO;
import com.intermediate.taskmanagerbackend.entity.User;

public class UserMapper {

    //Entity to DTO
    //sending data from database to frontend
    public static UserDTO toUserDTO(User user){
        if(user==null){
            return null;
        }
        UserDTO userDTO=new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        userDTO.setRole(user.getRole());
        userDTO.setIsActive(user.isActive());

        userDTO.setCreatedAt(user.getCreatedAt());
        userDTO.setUpdatedAt(user.getUpdatedAt());
//        userDTO.setTaskList(user.getTaskList().stream()
//                .map(TaskMapper::toTaskDTO).toList());
        return userDTO;
    }


    //sending data from frontend to database
    public static User toUserEntity(UserDTO userDTO){
        if(userDTO==null) return null;
        User user=new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setRole(userDTO.getRole());
        if(userDTO.getIsActive() != null){ // only update if not null
            user.setActive(userDTO.getIsActive());
        }
//        user.setTaskList(userDTO.getTaskList());
        return user;

    }
}
