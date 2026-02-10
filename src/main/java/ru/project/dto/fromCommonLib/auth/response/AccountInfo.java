package ru.project.dto.fromCommonLib.auth.response;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Builder
@Data
public class AccountInfo {
    @NotNull
    private List<@Valid LoginDto> logins;
    @NotNull
    private Instant createdAt;
    private Instant passwordExpiryDate;
    @NotNull
    private Instant updatedAt;

    @Builder
    @Data
    public static class LoginDto {
        @NotNull
        private Instant loginDate;
        @NotBlank
        private String loginOs;
        @NotBlank
        private String browser;
    }
}
