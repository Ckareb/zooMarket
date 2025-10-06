package com.material.resources.auth.service;

import com.material.resources.auth.config.JwtUtil;
import com.material.resources.auth.model.dto.UsersDto;
import com.material.resources.auth.model.entity.UsersEntity;
import com.material.resources.auth.model.mapper.UserMapper;
import com.material.resources.auth.repository.UsersRepository;
import com.material.resources.exception.IncorrectVariableException;
import com.material.resources.exception.DuplicateException;
import com.material.resources.exception.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthService(UsersRepository usersRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public ResponseEntity<String> createUser(UsersDto usersDto) {

        String normalizedLogin = usersDto.getLogin().toLowerCase().trim();
        usersDto.setLogin(normalizedLogin);

        // Проверка уникальности логина
        if (usersRepository.existsByLogin(normalizedLogin)) {
            throw new DuplicateException("Имя пользователя "  + normalizedLogin + " уже существует");
        }

        String hash = passwordEncoder.encode(usersDto.getPassword());
        usersDto.setPassword(hash);

        UsersEntity usersEntity = UserMapper.INSTANCE.toEntity(usersDto);

        usersRepository.save(usersEntity);

        return ResponseEntity.ok("Пользователь зарегистрирован");
    }

    public String getToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (!authHeader.startsWith("Basic ")) {
            throw new SecurityException("Ошибка в запросе при авторизации");
        }

        // Извлекаем Base64-закодированные credentials
        String base64Credentials = authHeader.substring(6); // Убираем "Basic "
        String credentials;
        try {
            credentials = new String(Base64.getDecoder().decode(base64Credentials));
        } catch (IllegalArgumentException e) {
            throw new SecurityException("Ошибка в запросе при авторизации");
        }

        // Разделяем username:password
        String[] parts = credentials.split(":", 2);

        String login = parts[0];
        String password = parts[1];

        if (login == null || password == null) {
            throw new IncorrectVariableException("Пустой логин или пароль");
        }

        UsersEntity user = usersRepository.findByLogin(login);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new EntityNotFoundException("Данный пользователь и/или пароль не найдены", UsersEntity.class);
        }

        return jwtUtil.generateToken(login);
    }

    public static String getCurrentLogin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }
}
