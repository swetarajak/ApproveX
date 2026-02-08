package com.example.ApproveX.Service;

import com.example.ApproveX.dto.CreateUserDTO;
import com.example.ApproveX.dto.UpdateUserDTO;
import com.example.ApproveX.dto.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO createUser(CreateUserDTO dto);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Long id);
    UserResponseDTO updateUser(Long userId, UpdateUserDTO dto);


}
