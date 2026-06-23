package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.dto.UserCreateDTO;
import com.codingshuttle.hackathon.scoutmind.dto.UserResponseDTO;
import com.codingshuttle.hackathon.scoutmind.dto.UserUpdateDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO createUser(UserCreateDTO dto);

    UserResponseDTO getUserById(Long id);

    UserResponseDTO getUserByEmail(String email);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long id, UserUpdateDTO dto);

    void deleteUser(Long id);
}
