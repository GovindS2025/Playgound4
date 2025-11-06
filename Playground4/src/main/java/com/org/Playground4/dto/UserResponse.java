package com.org.Playground4.dto;

public record UserResponse(

        Long id,
        String username,
        String email

//notice we are not responsing password in response that is the benefit of DTO(Security or to prevent our crendials .)
) {

}
