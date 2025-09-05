package com.HDFC.HDFC.HDFCLogin.Services;

import com.HDFC.HDFC.HDFCLogin.Entity.LoginBankEntity;
import com.HDFC.HDFC.HDFCLogin.Repos.LoginBankRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final LoginBankRepo loginBankRepo;

    public CustomUserDetailsService(LoginBankRepo loginBankRepo) {
        this.loginBankRepo = loginBankRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LoginBankEntity user = loginBankRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
