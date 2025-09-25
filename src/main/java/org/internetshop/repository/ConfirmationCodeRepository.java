package org.internetshop.repository;

import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ConfirmationCodeRepository extends JpaRepository<ConfirmationCode, Integer> {

    Optional<ConfirmationCode> findByCode(String code);
    Optional<ConfirmationCode> findByCodeAndExpiryDateTimeAfter(String code, LocalDateTime currentDateTime);

    List<ConfirmationCode> findByUser(User user);
}
