package com.example.demo.utils;

import com.example.demo.repos.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SecurityUtils {
    @Autowired
    UserAccountRepo userAccountRepo;

    public boolean isOwner(UUID id) {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userAccountRepo.isOwner(userDetails.getUsername(), id);
    }
}
