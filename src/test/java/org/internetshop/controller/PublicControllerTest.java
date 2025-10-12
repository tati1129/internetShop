package org.internetshop.controller;

import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.internetshop.repository.ConfirmationCodeRepository;
import org.internetshop.repository.UserRepository;
import org.internetshop.service.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false) // 🔹 отключаем Spring Security
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//@Import(PublicControllerTest.TestSecurityConfig.class) // подключаем тестовую конфигурацию
class PublicControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ConfirmationCodeRepository confirmationCodeRepository;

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
    void dropDatabase() {
        // сперва дочерние таблицы, потом родительские
        // confirmationCodeRepository.truncateAndResetAutoIncrement();
        // userRepository.truncateAndResetAutoIncrement();

        confirmationCodeRepository.deleteAll();
        userRepository.deleteAll();

    }


    @Test
    void testRegisterUserSucces() throws Exception {
        String newUserJson = """
                {
                "firstName": "user1",
                    "lastName": "user1",
                    "email": "user1@company.com",
                    "hashPassword": "Pass11111"
                }
                """;

        String requestPath = "/api/public/registration";

        mockMvc.perform(post(requestPath)
                .contentType(MediaType.APPLICATION_JSON)
                .content(newUserJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("user1@company.com"))
                .andExpect(jsonPath("$.role").value("USER"));
    }
}