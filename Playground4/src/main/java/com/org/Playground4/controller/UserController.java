package com.org.Playground4.controller;

import com.org.Playground4.dto.UserRequest;
import com.org.Playground4.dto.UserResponse;
import com.org.Playground4.service.impl.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//it is handling the http requests like GET , POST, PUT and Delete and returns data - usually in JSON format.
//@RestController= combination of @Controller and @ResponseBody
//@RestController tells Spring this class handles REST requests.
//@RequestMapping defines the base path.
@RestController
@RequestMapping("api/users")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

  @PostMapping("/register")
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
  }

  @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody UserRequest request){
        return ResponseEntity.ok(userService.login(request));
  }
  @GetMapping("{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id)
  {
      return ResponseEntity.ok(userService.getUserById(id));
  }
  @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

  @PutMapping("{id}")
    public ResponseEntity<UserResponse> update (@PathVariable Long id, @Valid @RequestBody UserRequest request){
        return ResponseEntity.ok(userService.updateUser(id, request));
  }
  @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
  }
}
