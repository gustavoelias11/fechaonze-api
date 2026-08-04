package com.fechaonze.api.domain.usuario.entity;

import com.fechaonze.api.domain.usuario.dto.DadosAtualizacaoUsuario;
import com.fechaonze.api.domain.usuario.dto.DadosCadastroUsuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@NoArgsConstructor
@Getter
@Setter
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "Usu_Id")
    private Long id;
    @Column(name = "usu_usuario")
    private String usuario;
    @Column(name = "usu_email")
    private String email;
    @Column(name = "usu_senha")
    private String senha;
    @Enumerated(EnumType.STRING)
    @Column(name = "usu_tipo")
    private Tipo tipo;
    @Column(name = "usu_ativo")
    private boolean ativo;

    public Usuario (DadosCadastroUsuario dados) {
        this.usuario = dados.usuario();
        this.email = dados.email();
        this.senha = dados.senha();
        this.tipo = dados.tipo();
        this.ativo = true;
    }

    public void atualizarInformacoes(DadosAtualizacaoUsuario dadosAtualizacao) {
        if (dadosAtualizacao.usuario() != null) {
            this.usuario = dadosAtualizacao.usuario();
        }
        if (dadosAtualizacao.email() != null) {
            this.email = dadosAtualizacao.email();
        }
        if (dadosAtualizacao.senha() != null) {
            this.senha = dadosAtualizacao.senha();
        }
    }
}
