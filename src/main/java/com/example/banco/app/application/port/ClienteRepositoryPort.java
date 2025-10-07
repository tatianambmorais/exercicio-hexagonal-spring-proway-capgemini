package com.example.banco.app.application.port;

import com.example.banco.app.domain.model.Cliente;

import java.util.List;

public interface ClienteRepositoryPort {
    Cliente salvar(Cliente cliente);
    List<Cliente> listar();
    boolean existsById(Long id);
    Cliente buscarPorId(Long id);
    void excluir(Long id);
}
