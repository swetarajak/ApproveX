package com.example.ApproveX.Service;

import com.example.ApproveX.Repository.UserRespository;
import com.example.ApproveX.dto.CreateUserDTO;
import com.example.ApproveX.dto.UpdateUserDTO;
import com.example.ApproveX.dto.UserResponseDTO;
import com.example.ApproveX.entity.Enums;
import com.example.ApproveX.entity.User;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRespository userRepo;

    public UserServiceImpl(UserRespository userRepo) {
        this.userRepo = userRepo;
    }


    @Override
    public UserResponseDTO createUser(CreateUserDTO dto) {
        // 🔐 Email uniqueness check
        if (userRepo.existsByEmail(dto.email())) {
            throw new RuntimeException("Email already exists");
        }

            User user = new User();
            user.setName(dto.name());
            user.setEmail(dto.email());
            user.setPassword(dto.password());
            user.setLeaveBalance(20);
            user.setRole(dto.role());

            // ADMIN: must NOT have manager
            if (dto.role() == Enums.Role.ADMIN) {
                if (dto.managerId() != null) {
                    throw new RuntimeException("Admin cannot have a manager");
                }
                user.setManager(null);
            }
            // EMPLOYEE or MANAGER: must have a manager
            else {
                if (dto.managerId() == null) {
                    throw new RuntimeException("Non-admin users must have a manager");
                }

                User manager = userRepo.findById(dto.managerId())
                        .orElseThrow(() -> new RuntimeException("Manager not found"));

                if (manager.getRole() != Enums.Role.MANAGER
                        && manager.getRole() != Enums.Role.ADMIN) {
                    throw new RuntimeException("Assigned user is not a manager or admin");
                }

                user.setManager(manager);
            }

            User saved = userRepo.save(user);

            return new UserResponseDTO(
                    saved.getId(),
                    saved.getName(),
                    saved.getEmail(),
                    saved.getLeaveBalance(),
                    saved.getRole(),
                    saved.getManager() != null ? saved.getManager().getId() : null
            );
        }



        @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepo.findAll().stream().map(u ->
                new UserResponseDTO(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getLeaveBalance(),
                        u.getRole(),
                        u.getManager() != null ? u.getManager().getId() : null
                )
        ).collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User u = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserResponseDTO(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getLeaveBalance(),
                u.getRole(),
                u.getManager() != null ? u.getManager().getId() : null
        );
    }

    @Override
    public UserResponseDTO updateUser(Long userId, UpdateUserDTO dto) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔹 Update name
        if (dto.name() != null && !dto.name().isBlank()) {
            user.setName(dto.name());
        }

        // 🔹 Update email with uniqueness check
        if (dto.email() != null && !dto.email().equals(user.getEmail())) {
            if (userRepo.existsByEmail(dto.email())) {
                throw new RuntimeException("Email already exists");
            }
            user.setEmail(dto.email());
        }

        // 🔹 Update role + manager logic
        if (dto.role() != null) {
            user.setRole(dto.role());
        }

        // ADMIN → no manager
        if (user.getRole() == Enums.Role.ADMIN) {
            user.setManager(null);
        }
        // MANAGER / EMPLOYEE → manager required
        else {
            if (dto.managerId() == null) {
                throw new RuntimeException("Manager is required");
            }

            User manager = userRepo.findById(dto.managerId())
                    .orElseThrow(() -> new RuntimeException("Manager not found"));

            if (manager.getRole() != Enums.Role.MANAGER
                    && manager.getRole() != Enums.Role.ADMIN) {
                throw new RuntimeException("Assigned user is not a manager or admin");
            }

            // Prevent self-assignment
            if (manager.getId().equals(user.getId())) {
                throw new RuntimeException("User cannot be their own manager");
            }

            user.setManager(manager);
        }

        User updated = userRepo.save(user);

        return new UserResponseDTO(
                updated.getId(),
                updated.getName(),
                updated.getEmail(),
                updated.getLeaveBalance(),
                updated.getRole(),
                updated.getManager() != null ? updated.getManager().getId() : null
        );
    }

}
