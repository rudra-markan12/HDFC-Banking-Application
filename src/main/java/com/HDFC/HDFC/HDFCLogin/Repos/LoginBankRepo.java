package com.HDFC.HDFC.HDFCLogin.Repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.HDFC.HDFC.HDFCLogin.Entity.LoginBankEntity;


@Repository
public interface LoginBankRepo extends JpaRepository<LoginBankEntity, Long> {

    Optional<LoginBankEntity> findByUsername(String username);
}
