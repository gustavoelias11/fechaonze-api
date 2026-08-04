package com.fechaonze.api.domain.usuario.service;

import com.fechaonze.api.domain.usuario.dto.DadosAtualizacaoUsuario;
import com.fechaonze.api.domain.usuario.dto.DadosCadastroUsuario;
import com.fechaonze.api.domain.usuario.dto.DadosDetalhamentoUsuario;
import com.fechaonze.api.domain.usuario.entity.Usuario;
import com.fechaonze.api.domain.usuario.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    //@PostMapping / cadastrar
    public DadosDetalhamentoUsuario cadastrar(DadosCadastroUsuario dadosUsuario) {

        if (!dadosUsuario.senha().equals(dadosUsuario.confirmacaoSenha())) {
            throw new IllegalArgumentException("As senhas informadas não conferem.");
        }

        if (repository.existsByEmail(dadosUsuario.email())) {
            throw new RuntimeException("Já existe um usuário cadastrado com este e-mail.");
        }

        var usuario = repository.save(new Usuario(dadosUsuario));
        return new DadosDetalhamentoUsuario(usuario);
    }

    //@PatchMapping / atualizar
    @Transactional
    public DadosDetalhamentoUsuario atualizar(Long id, DadosAtualizacaoUsuario dadosAtualizacao) {
        var usuario = repository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
        usuario.atualizarInformacoes(dadosAtualizacao);
        return new DadosDetalhamentoUsuario(usuario);
    }
}
