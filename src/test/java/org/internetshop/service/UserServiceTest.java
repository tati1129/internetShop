package org.internetshop.service;

import lombok.AllArgsConstructor;
import org.internetshop.dto.UserRequestDto;
import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.internetshop.repository.ConfirmationCodeRepository;
import org.internetshop.repository.UserRepository;
import org.internetshop.service.exception.AlreadyExistException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
//@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(locations = "classpath:application-test.properties")
class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ConfirmationCodeRepository  confirmationCodeRepository;

    @Autowired
    private UserService userService;

    @BeforeEach
    void setUp() {
        LocalDateTime now = LocalDateTime.now();
        User testUser = User.builder()
                .firstName("userTest")
                .lastName("userTest")
                .email("userTest@company.com")
                .hashPassword("Pass12345")
                .role(User.Role.USER)
                .status(User.Status.NOT_CONFIRMED)
                .createDate(now)
                .updateDate(now)
                .build();

        User savedUser = userRepository.save(testUser);

        ConfirmationCode confirmationCode = ConfirmationCode.builder()
                .code("someConfirmationCode")
                .user(savedUser)
                .expiryDateTime(now.plusDays(1))
                .build();

        confirmationCodeRepository.save(confirmationCode);
    }

    @AfterEach
    void dropDataBase(){
        confirmationCodeRepository.deleteAll();
        userRepository.deleteAll();
    }


    @Test
    void whenDublicatedEmail(){
        UserRequestDto request = UserRequestDto.builder()
                .firstName("user")
                .lastName("user")
                .email("userTest@company.com")
                .hashPassword("Pass111")
                .build();

        assertThrows(AlreadyExistException.class, () -> userService.registration(request));
    }


}

/*
@SpringBootTest - поднимает полный контекст SpringBoot, все бины, конфигурации,
репозитории,сервисы и т.д.
По сути это будет интеграционный тест уровня Сервис +JPA +реальная конфигурация
нашего профиля

@ActiveProfiles("test") включает профиль тест, т.е. спрингбут будет искать файл либо application.properties либо application.yml активный

@AutoConfigureTestDatabase запрещает SpringBoot-у автоматически подменять наш датасоурс, кот мы будем использовать на встраиваемую датабазу(которая описана в application-test.properties) для тестирования реальной датабазы с реальными драйверами, и базой данных



 */