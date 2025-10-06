package org.internetshop.controller.api;

import org.internetshop.dto.UserResponseDto;
import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequestMapping("/api/admin")
public interface AdminApi {

    @GetMapping("/users/fulldetails")
    ResponseEntity<List<User>> findAllFullDetails();

    @GetMapping("/users/details")
    ResponseEntity<List<UserResponseDto>> findAll();

    @GetMapping("/users/allCodes")
    ResponseEntity<List<ConfirmationCode>> findAllCodes(@RequestParam String email);

}
