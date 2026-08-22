package com.example.demo.services;

import com.example.demo.models.UserAccount;
import com.example.demo.repos.UserAccountRepo;
import com.example.demo.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        Optional<UserAccount> userAccount = userAccountRepo.findOneByUsername(username);
        if (userAccount.isEmpty()) {
            throw CustomResponseException.BadRequest("Bad Credentials");
        }
        UserAccount user = userAccount.get();
        return User.builder().username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
