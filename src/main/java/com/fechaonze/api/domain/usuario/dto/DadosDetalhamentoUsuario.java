package com.fechaonze.api.domain.usuario.dto;

import com.fechaonze.api.domain.usuario.entity.Usuario;

public record DadosDetalhamentoUsuario(
        Long id,
        String usuario,
        String email
) {
    public DadosDetalhamentoUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getUsuario(), usuario.getEmail());
    }
}
