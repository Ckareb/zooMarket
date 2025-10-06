package com.material.resources.auth.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UsersDto {
    @Schema(description = "Логин пользователя")
    private String login;

    @Schema(description = "Пароль")
    private String password;

    @Schema(description = "Почта")
    private String email;

    @Schema(description = "Примечание")
    private String notes;

    @Schema(description = "Телефон")
    private String phone;
}
