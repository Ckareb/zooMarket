package com.material.resources.auth.controller;


import com.material.resources.auth.model.dto.UsersDto;
import com.material.resources.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Контроллер аутентификации")
@RequestMapping("/auth")
@RestController
public class AuthController {
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(description = "Регистрация")
    @PostMapping("/registration")
    public ResponseEntity<String> registration(@RequestBody UsersDto usersDto){
            return authService.createUser(usersDto);
    }

    // Авторизация через Basic Auth
    @PostMapping("/login")
    public String login(HttpServletRequest request) {
        return authService.getToken(request);
    }
}
