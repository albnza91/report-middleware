package com.gg.middleware.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailRequestDTO {

    @NotNull
    @NotBlank
    @Email
    private String para;

    @NotNull
    @NotBlank
    private String asunto;

    @NotNull
    @NotBlank
    private String url;

    @NotNull
    @NotBlank
    private String body;

    private String username;
}
