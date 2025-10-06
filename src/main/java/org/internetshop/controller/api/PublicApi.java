package org.internetshop.controller.api;

import jakarta.validation.Valid;
import org.internetshop.dto.UserRequestDto;
import org.internetshop.dto.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/public")
public interface PublicApi {

    @PostMapping("/registration")
    public ResponseEntity<UserResponseDto> userRegistration(@Valid @RequestBody UserRequestDto request);

    @GetMapping("/confirm")
    public ResponseEntity<String> confirmRegistration(@RequestParam String code);
}
