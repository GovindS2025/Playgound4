package com.org.Playground4.service.impl;

import com.org.Playground4.dto.UserRequest;
import com.org.Playground4.dto.UserResponse;
import com.org.Playground4.entity.User;
import com.org.Playground4.exception.InvalidCredentialsException;
import com.org.Playground4.exception.ResourceNotFoundException;
import com.org.Playground4.mapper.UserMapper;
import com.org.Playground4.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserRequest request) {
       User user = UserMapper.toEntity(request, passwordEncoder);
       User saved = userRepository.save(user);
       return UserMapper.toResponse(saved);
    }

    @Override
    public UserResponse login(@Valid UserRequest request) {
        // Try to find by username first, then by email
        User user = userRepository.findByUsername(request.username())
                .orElseGet(() -> userRepository.findByEmail(request.email())
                        .orElseThrow(() -> new InvalidCredentialsException("Invalid username/email or password")));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username/email or password");
        }

        return UserMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {
     User user = userRepository.findById(id)
             .orElseThrow(()->new ResourceNotFoundException("User not found with ID :"+id));

    return UserMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User existing = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found with ID:"+id));

        UserMapper.updateEntity(existing, request, passwordEncoder);

        return UserMapper.toResponse(userRepository.save(existing));
    }

    @Override
    public void deleteUser(Long id) {
if(!userRepository.existsById(id)){
    throw new ResourceNotFoundException("User not found with ID:"+id);
}
userRepository.deleteById(id);
    }
}
