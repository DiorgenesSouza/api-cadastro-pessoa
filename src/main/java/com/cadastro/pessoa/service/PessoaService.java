package com.cadastro.pessoa.service;

import com.cadastro.pessoa.entity.Pessoa;

import java.util.List;

public interface PessoaService {
    Pessoa salvar(Pessoa pessoa);
    List<Pessoa> listarTodas();
    Pessoa buscarPorId(Long id);
    Pessoa criarVinculo(Long id1, Long id2, String tipo);


}
