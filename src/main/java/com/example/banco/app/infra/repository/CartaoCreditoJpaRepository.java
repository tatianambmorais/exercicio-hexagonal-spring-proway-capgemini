package com.example.banco.app.infra.repository;

import com.example.banco.app.infra.entity.CartaoCreditoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;


@Repository
public interface CartaoCreditoJpaRepository extends JpaRepository<CartaoCreditoEntity, Long> {

    List<CartaoCreditoEntity> findByClienteId(Long clienteId);

    List<CartaoCreditoEntity> findByLimiteGreaterThan(Double limite);

    boolean existsByClienteId(Long idCliente);
}
