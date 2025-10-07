package com.example.banco.app.infra.repository;

import com.example.banco.app.application.port.CartaoCreditoRepositoryPort;
import com.example.banco.app.domain.model.CartaoCredito;
import com.example.banco.app.infra.entity.CartaoCreditoEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CartaoCreditoRepositoryAdapter implements CartaoCreditoRepositoryPort {
    private final CartaoCreditoJpaRepository jpa;

    public CartaoCreditoRepositoryAdapter(CartaoCreditoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public CartaoCredito salvar(CartaoCredito cartaoCredito) {
        return jpa.save(CartaoCreditoEntity.fromDomain(cartaoCredito)).toDomain();
    }

    @Override
    public List<CartaoCredito> listar() {
        return jpa.findAll().stream().map(CartaoCreditoEntity::toDomain).toList();
    }

    @Override
    public List<CartaoCredito> findByClienteId(Long clienteId) {
        return jpa.findByClienteId(clienteId).stream().map(CartaoCreditoEntity::toDomain).toList();
    }

    @Override
    public List<CartaoCredito> findByLimiteGreaterThan(Double limite) {
        return jpa.findByLimiteGreaterThan(limite).stream().map(CartaoCreditoEntity::toDomain).toList();
    }

    @Override
    public boolean existsByIdCliente(Long idCliente) {
        return jpa.existsByClienteId(idCliente);

    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }

    @Override
    public void excluir(Long id) {
        jpa.deleteById(id);
    }


}
