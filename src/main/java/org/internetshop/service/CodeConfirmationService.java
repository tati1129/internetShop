package org.internetshop.service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.internetshop.repository.ConfirmationCodeRepository;
import org.internetshop.service.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@RequiredArgsConstructor
@Service
public class CodeConfirmationService {

    private final ConfirmationCodeRepository repository;

    private final int EXPIRATION_PERIOD = 1;

    private final String LINK_PATH = "localhost:8080/api/users/confirmationCode?code=";

    public void confirmationCodeManager(User user) {
        String code = generateCode();
        saveConfirmCode(code, user);
        sendCodeByEmail(code, user);
    }

    private void sendCodeByEmail(String code, User user) {
        String linkToSend = LINK_PATH + code;

    }

    private void saveConfirmCode(String code, User user) {
        ConfirmationCode newCode = ConfirmationCode.builder()
                .code(code)
                .user(user)
                .expiryDateTime(LocalDateTime.now().plusDays(EXPIRATION_PERIOD))
                .isConfirmed(false)
                .build();
    }

    private String generateCode() {
        String code = UUID.randomUUID().toString();
        return code;
    }

    public User changeConfirmationStatusByCode(String code){
        ConfirmationCode confirmationCode = repository.findByCode(code)
                .orElseThrow(() -> new NotFoundException("Confirmation code: " + code + " not found"));

        User user = confirmationCode.getUser();

        confirmationCode.setConfirmed(true);

        repository.save(confirmationCode);

        return user;
    }

    public List<ConfirmationCode> findCodesByUser(User user){
        return repository.findByUser(user);
    }

}
