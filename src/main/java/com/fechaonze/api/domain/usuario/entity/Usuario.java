package com.fechaonze.api.domain.usuario.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Usuarios")
public abstract class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "Usu_Id")
    Long id;
    @Column(name = "Usu_Usuario")
    String usuario;
    @Column(name = "Usu_Email")
    String email;
    @Column(name = "Usu_Senha")
    String senha;
    @Enumerated(EnumType.STRING)
    Tipo tipo;
}
