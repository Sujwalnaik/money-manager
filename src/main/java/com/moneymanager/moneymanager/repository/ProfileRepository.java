package com.moneymanager.moneymanager.repository;

import com.moneymanager.moneymanager.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {

    //finder method
    // select * from tbl_profile where email = ?
    Optional<ProfileEntity> findByEmail(String email);


    // select * from tbl where activationToken = "";
    Optional<ProfileEntity> findByActivationToken(String activationToken);
}
