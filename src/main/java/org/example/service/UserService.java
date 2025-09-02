package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.Role;
import org.example.entity.User;
import org.example.repository.RoleRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;

    @Transactional
    public User createUser(String jobNumber, String phone, String password, String name, String roleName) {
        Role role = roleRepo.findByRoleName(roleName)
                .orElseGet(() -> roleRepo.save(Role.builder().roleName(roleName).build()));

        User u = User.builder()
                .jobNumber(jobNumber)
                .phoneNumber(phone)
                .password(password) // TODO: 加密
                .name(name)
                .role(role)
                .build();

        return userRepo.save(u);
    }
}
