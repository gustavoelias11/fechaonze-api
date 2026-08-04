package com.fechaonze.api.domain.usuario.controller;

import com.fechaonze.api.domain.usuario.dto.DadosAtualizacaoUsuario;
import com.fechaonze.api.domain.usuario.dto.DadosCadastroUsuario;
import com.fechaonze.api.domain.usuario.dto.DadosDetalhamentoUsuario;
import com.fechaonze.api.domain.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoUsuario> cadastrar(@RequestBody @Valid DadosCadastroUsuario dadosUsuario, UriComponentsBuilder uriBuilder) {
        var usuarioDto = service.cadastrar(dadosUsuario);
        var uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuarioDto.id()).toUri();
        return ResponseEntity.created(uri).body(usuarioDto);
    }

    @PatchMapping("/atualizar/{id}")
    public ResponseEntity<DadosDetalhamentoUsuario> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoUsuario dadosAtualizacaoUsuario) {
        var retorno = service.atualizar(id, dadosAtualizacaoUsuario);
        return ResponseEntity.ok(retorno);
    }
}
