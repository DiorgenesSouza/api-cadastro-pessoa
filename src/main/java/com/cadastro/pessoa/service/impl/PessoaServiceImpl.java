package com.cadastro.pessoa.service.impl;

import com.cadastro.pessoa.entity.Parentescos;
import com.cadastro.pessoa.entity.Pessoa;
import com.cadastro.pessoa.repository.PessoaRepository;
import com.cadastro.pessoa.service.PessoaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaServiceImpl implements PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaServiceImpl(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    @Override
    public Pessoa salvar(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    @Override
    public List<Pessoa> listarTodas() {
        return pessoaRepository.findAll();
    }

    @Override
    public Pessoa buscarPorId(Long id) {
        return pessoaRepository.findById(id).orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    @Override
    public Pessoa criarVinculo(Long id1, Long id2, String tipo) {
        Pessoa p1 = buscarPorId(id1);
        Pessoa p2 = buscarPorId(id2);

        Parentescos parentesco = new Parentescos(tipo, p1, p2);
        p1.getParentescos().add(parentesco);

        return pessoaRepository.save(p1);
    }
}