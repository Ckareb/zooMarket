package com.material.resources.auth.config;

import com.material.resources.auth.model.entity.UsersEntity;
import com.material.resources.auth.repository.UsersRepository;
import com.material.resources.exception.IncorrectVariableException;
import com.material.resources.exception.EntityNotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final UsersRepository usersRepository;
    private final JwtUtil jwtUtil;

    public JwtFilter(UsersRepository usersRepository, JwtUtil jwtUtil) {
        this.usersRepository = usersRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        final String authorizationHeader = request.getHeader("Authorization");

        String jwt = null;
        String login = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            jwt = authorizationHeader.substring(7);
            login = jwtUtil.extractLogin(jwt);
        }

        if (login != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UsersEntity user = usersRepository.findByLogin(login);
            if (user == null) {
                throw new EntityNotFoundException("Данный пользователь и/или пароль не найдены", UsersEntity.class);
            }
            if (!jwtUtil.isTokenValid(jwt, login)) {
                throw new IncorrectVariableException("Ошибка в данных токена");
            }
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    login, null, Collections.emptyList()); // Без authorities
            authentication.setDetails(new org.springframework.security.web.authentication.WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        chain.doFilter(request, response);
    }
}