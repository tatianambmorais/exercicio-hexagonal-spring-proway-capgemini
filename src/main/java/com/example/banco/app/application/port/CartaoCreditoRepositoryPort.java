package com.example.banco.app.application.port;


import com.example.banco.app.domain.model.CartaoCredito;

import java.util.List;

public interface CartaoCreditoRepositoryPort {
    CartaoCredito salvar(CartaoCredito cartaoCredito);
    List<CartaoCredito> listar();
    List<CartaoCredito> findByClienteId(Long clienteId);
    List<CartaoCredito> findByLimiteGreaterThan(Double limite);
    boolean existsByIdCliente(Long idCliente);
    boolean existsById(Long id);
    void excluir(Long id);
}
