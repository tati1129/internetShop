package org.internetshop.controller;

import lombok.RequiredArgsConstructor;
import org.internetshop.controller.api.AdminApi;
import org.internetshop.controller.api.AuthApi;
import org.internetshop.dto.UserResponseDto;
import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.internetshop.security.dto.AuthRequest;
import org.internetshop.security.dto.AuthResponse;
import org.internetshop.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class AdminController implements AdminApi{

    private final UserService service;

    @Override
    public ResponseEntity<List<User>> findAllFullDetails() {
        return ResponseEntity.ok(service.getAllUsersFullDetails() ) ;
    }

    @Override
    public ResponseEntity<List<UserResponseDto>> findAll() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @Override
    public ResponseEntity<List<ConfirmationCode>> findAllCodes(String email) {
        return ResponseEntity.ok(service.findCodesByUser(email));
    }
}

