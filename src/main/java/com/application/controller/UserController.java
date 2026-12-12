package com.application.controller;

import com.application.controller.dto.response.UserResponse;
import com.application.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    //  @PreAuthorize("hasAuthority('SCOPE_USER')")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse findById(@PathVariable long id) {
        var user = service.findById(id);

        return new UserResponse(user.getId(), user.getEmail(), user.getRoles());
    }
}
