package org.internetshop.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.internetshop.controller.api.PublicApi;
import org.internetshop.dto.UserRequestDto;
import org.internetshop.dto.UserResponseDto;
import org.internetshop.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PublicController implements PublicApi {

    private final UserService service;

    @Override
    public ResponseEntity<UserResponseDto> userRegistration(@Valid @RequestBody UserRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.registration(request));
    }

    @Override
    public ResponseEntity<String> confirmRegistration(@RequestParam String code) {
        return ResponseEntity.ok(service.confirmationEmail(code));
    }
}
