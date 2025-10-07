package com.example.banco.app.application.service;

import com.example.banco.app.application.port.CartaoCreditoRepositoryPort;
import com.example.banco.app.application.port.ClienteRepositoryPort;
import com.example.banco.app.domain.model.Cliente;
import com.example.banco.app.interfaces.dto.ClienteDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepositoryPort repository;
    private final CartaoCreditoRepositoryPort creditoRepositoryPort;

    public ClienteService(ClienteRepositoryPort repository, CartaoCreditoRepositoryPort creditoRepositoryPort){
        this.repository = repository;
        this.creditoRepositoryPort = creditoRepositoryPort;
    }

    public ClienteDTO criarCliente(Cliente cliente){
         repository.salvar(cliente);
         return toDto(cliente);
    }

    public List<ClienteDTO> listar(){
        repository.listar();
        for (Cliente cliente : repository.listar()) {
            toDto(cliente);
        }
        return repository.listar().stream().map(this::toDto).toList();
    }


    public ClienteDTO atualizar(Long id, Cliente clienteAtualizado) {
        try {
            Cliente clienteExistente = repository.buscarPorId(id);
        }
        catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Cliente não encontrado");
            }

        clienteAtualizado.setId(id);
        repository.salvar(clienteAtualizado);
        return toDto(clienteAtualizado);
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        boolean possuiCartoes = creditoRepositoryPort.existsByIdCliente(id);
        if (possuiCartoes) {
            throw new IllegalStateException("Não é possível excluir cliente com cartões vinculados");
        }

        repository.excluir(id);
    }

    public ClienteDTO toDto(Cliente cliente){
        var dto = new ClienteDTO(cliente.getId(), cliente.getNome(), cliente.getEmail());
        return dto;
    }

}
