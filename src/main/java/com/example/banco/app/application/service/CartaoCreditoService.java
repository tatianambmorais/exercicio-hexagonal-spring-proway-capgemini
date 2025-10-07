package com.example.banco.app.application.service;

import com.example.banco.app.application.port.CartaoCreditoRepositoryPort;
import com.example.banco.app.application.port.ClienteRepositoryPort;
import com.example.banco.app.domain.model.CartaoCredito;
import com.example.banco.app.domain.model.Cliente;
import com.example.banco.app.interfaces.dto.CartaoCreditoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartaoCreditoService {
    private final CartaoCreditoRepositoryPort repository;
    private final ClienteRepositoryPort clienteRepositoryPort;
    public CartaoCreditoService(CartaoCreditoRepositoryPort repository, ClienteRepositoryPort clienteRepositoryPort) {
        this.repository = repository;
        this.clienteRepositoryPort = clienteRepositoryPort;
    }

    public CartaoCreditoDTO salvar(CartaoCredito cartaoCredito){


        if (cartaoCredito.getIdCliente() == null || !clienteRepositoryPort.existsById(cartaoCredito.getIdCliente())) {
            throw new IllegalArgumentException("Erro ao criar o cartão de crédito. Cliente com ID " + cartaoCredito.getIdCliente() + " não existe.");
        }

        repository.salvar(cartaoCredito);
        return toDto(cartaoCredito);
    }

    public List<CartaoCreditoDTO> listar(){
        repository.listar();
        return repository.listar().stream().map(this::toDto).toList();
    }

    public List<CartaoCreditoDTO> listarPorIdCliente(Long idCliente){
        repository.findByClienteId(idCliente);
        return repository.findByClienteId(idCliente).stream().map(this::toDto).toList();
    }

    public List<CartaoCreditoDTO> listarPorLimiteMaiorQue(Double limite){
        repository.findByLimiteGreaterThan(limite);
        return repository.findByLimiteGreaterThan(limite).stream().map(this::toDto).toList();
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Cartão não encontrado");
        }

        repository.excluir(id);
    }

    public CartaoCreditoDTO toDto(CartaoCredito cartaoCredito){
        var dto = new CartaoCreditoDTO(cartaoCredito.getId(), cartaoCredito.getNumero(), cartaoCredito.getLimite(), cartaoCredito.getIdCliente());

        return dto;
    }
}
