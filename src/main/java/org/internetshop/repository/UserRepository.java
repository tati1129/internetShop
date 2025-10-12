package org.internetshop.repository;

import org.internetshop.entity.ConfirmationCode;
import org.internetshop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

   List<User> findByLastName(String lastName);

   @Query(value = "ALTER TABLE account AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}
