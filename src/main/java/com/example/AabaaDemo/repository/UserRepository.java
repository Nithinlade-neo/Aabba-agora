package com.example.AabaaDemo.repository;






import com.example.AabaaDemo.enitity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByMobileNumber(
            String mobileNumber);

    Optional<AppUser> findByUserId(
            String userId);
}