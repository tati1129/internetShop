package org.internetshop.controller;


import lombok.RequiredArgsConstructor;
import org.internetshop.controller.api.UserApi;
import org.internetshop.dto.UserResponseDto;
import org.internetshop.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController implements UserApi {

    private final UserService service;


    @Override
    public ResponseEntity<UserResponseDto> getUserById(int userId) {
        return ResponseEntity.ok(service.getUserById(userId));
    }
}
