package com.todoapp.todo.service;

import com.todoapp.todo.dto.UserRequest;
import com.todoapp.todo.dto.UserResponse;
import com.todoapp.todo.entity.User;
import com.todoapp.todo.repository.UserRepository;
import com.todoapp.todo.utility.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    public UserResponse create(UserRequest userRequest) {
        User user = User.builder()
                .username(userRequest.getUsername())
                .email(userRequest.getEmail())
                .fullName(userRequest.getFullName())
                .password(userRequest.getPassword())
                .build();
        return UserMapper.toDto(userRepository.save(user));
    }

    public UserResponse getUser(UUID uuid) {
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if(optionalUser.isEmpty()){
            throw new RuntimeException("User not found");
        }
        return UserMapper.toDto(optionalUser.get());
    }

    /**
     * Delete a user
     * @param uuid the uuid of the user to be deleted
     * @throws RuntimeException if use not found
     */
    @Override
    public void delete(UUID uuid) {
        log.debug("Delete user: {}",uuid);
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if(optionalUser.isEmpty()){
            log.warn("User not found: {}",uuid);
            throw new RuntimeException("User not found");
        }
        User user = optionalUser.get();
        log.info("Delete user: {}",user);
        userRepository.delete(user);
    }
}
