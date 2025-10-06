package org.internetshop.controller;


import lombok.RequiredArgsConstructor;
import org.internetshop.controller.api.PublicApi;
import org.internetshop.dto.UserRequestDto;
import org.internetshop.dto.UserResponseDto;
import org.internetshop.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PublicController implements PublicApi {

    private final UserService service;

    @Override
    public ResponseEntity<UserResponseDto> userRegistration(UserRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.registration(request));
    }

    @Override
    public ResponseEntity<String> confirmRegistration(String code) {
        return ResponseEntity.ok(service.confirmationEmail(code));
    }
}
