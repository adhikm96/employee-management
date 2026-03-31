package com.employee.management.util;

import com.employee.management.entity.Employee;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static com.employee.management.utils.ConstantUtils.ROLE_PREFIX;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;


@Service
public class UtilTestService {

    @Autowired
    private ObjectMapper objectMapper;

    public MockHttpServletRequestBuilder setUp(MockHttpServletRequestBuilder builder, Object body, Employee employee) throws Exception {
        return builder.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
                .with(jwt()
                        .jwt(jwt -> jwt
                                .claim("email", employee.getEmail()))
                        .authorities(new SimpleGrantedAuthority(ROLE_PREFIX +employee.getRole().name()))
                )
                .content(objectMapper.writeValueAsString(body));
    }

    public MockHttpServletRequestBuilder setUp(MockHttpServletRequestBuilder builder, Employee employee) {
        return builder.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
                .with(jwt()
                        .jwt(jwt -> jwt
                                .claim("email", employee.getEmail()))
                        .authorities(new SimpleGrantedAuthority(ROLE_PREFIX +employee.getRole().name()))
                );
    }
}
