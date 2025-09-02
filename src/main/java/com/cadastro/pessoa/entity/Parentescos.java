package com.cadastro.pessoa.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "parentescos")
public class Parentescos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;

    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    @JsonBackReference
    private Pessoa pessoa;

    @ManyToOne
    @JoinColumn(name = "pessoa_relacionada_id")
    private Pessoa pessoaRelacionada;

    public Parentescos() {}

    public Parentescos(String tipo, Pessoa pessoa, Pessoa pessoaRelacionada) {
        this.tipo = tipo;
        this.pessoa = pessoa;
        this.pessoaRelacionada = pessoaRelacionada;
    }

    public Long getId() { return id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Pessoa getPessoa() { return pessoa; }
    public Pessoa getPessoaRelacionada() { return pessoaRelacionada; }

}

