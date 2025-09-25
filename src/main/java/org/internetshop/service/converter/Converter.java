package org.internetshop.service.converter;

import lombok.RequiredArgsConstructor;
import org.internetshop.dto.UserRequestDto;
import org.internetshop.dto.UserResponseDto;
import org.internetshop.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class Converter {

    public User fromDto(UserRequestDto request) {

        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .hashPassword(request.getHashPassword())
                .build();
    }

    public UserResponseDto toDto(User user) {

        return UserResponseDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    public List<UserResponseDto> fromDto(List<User> users) {
        return users.stream()
                .map(u -> toDto(u))
                .toList();
    }
}
