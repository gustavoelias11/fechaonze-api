package com.fechaonze.api.domain.usuario.dto;

import com.fechaonze.api.domain.usuario.entity.Tipo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DadosCadastroUsuario(
        @NotBlank
        String usuario,
        @Email
        @NotBlank
        String email,
        @NotBlank
        @Size(min = 8, max = 100)
        String senha,
        @NotBlank
        String confirmacaoSenha,
        @NotNull
        Tipo tipo
) {
}
