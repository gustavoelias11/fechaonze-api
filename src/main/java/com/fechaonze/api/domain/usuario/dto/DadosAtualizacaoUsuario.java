package com.fechaonze.api.domain.usuario.dto;

import jakarta.validation.constraints.Size;

public record DadosAtualizacaoUsuario(
        String usuario,
        String email,
        @Size(min = 8, max = 100)
        String senha
) {
}
