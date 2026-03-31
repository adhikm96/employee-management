package com.employee.management.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;

import static com.employee.management.utils.ConstantUtils.ROLE_PREFIX;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final EmployeeService employeeService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User user = new DefaultOAuth2UserService().loadUser(userRequest);

        String email = user.getAttribute("email");

        String role = employeeService.getRoleByEmail(email);

        // Set role as authority
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(ROLE_PREFIX + role);

        return new org.springframework.security.oauth2.core.user.DefaultOAuth2User(
                Collections.singleton(authority),
                user.getAttributes(),
                "email"
        );
    }
}

