package com.org.Playground4.mapper;

import com.org.Playground4.dto.UserRequest;
import com.org.Playground4.dto.UserResponse;
import com.org.Playground4.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper {

    /**
     * Maps UserRequest DTO to User Entity
     * Note: Password encoding should be handled separately in the service layer
     * This method sets the password as-is (service will encode it)
     */
    public static User toEntity(UserRequest request, PasswordEncoder passwordEncoder) {
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        return user;
    }

    /**
     * Maps UserRequest DTO to User Entity without password encoding
     * Use this when password encoding is handled separately
     */
    public static User toEntity(UserRequest request) {
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        // Password should be set separately after encoding
        return user;
    }

    /**
     * Maps User Entity to UserResponse DTO
     */
    public static UserResponse toResponse(User user) {
        if (user == null) {
            return null;
        }
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }

    /**
     * Updates an existing User entity with values from UserRequest DTO
     */
    public static void updateEntity(User existingUser, UserRequest request, PasswordEncoder passwordEncoder) {
        existingUser.setUsername(request.username());
        existingUser.setEmail(request.email());
        existingUser.setPassword(passwordEncoder.encode(request.password()));
    }

    /**
     * Updates an existing User entity with values from UserRequest DTO without password
     * Use this when password should not be updated
     */
    public static void updateEntityWithoutPassword(User existingUser, UserRequest request) {
        existingUser.setUsername(request.username());
        existingUser.setEmail(request.email());
        // Password is not updated
    }
}
