package com.example.banco.app.infra.repository;

import ch.qos.logback.core.net.server.Client;
import com.example.banco.app.application.port.ClienteRepositoryPort;
import com.example.banco.app.domain.model.Cliente;
import com.example.banco.app.infra.entity.ClienteEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClienteRepositoryAdapter implements ClienteRepositoryPort {
    private final ClienteJpaRepository jpa;

    public ClienteRepositoryAdapter(ClienteJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Cliente salvar(Cliente cliente) {
        return jpa.save(ClienteEntity.fromDomain(cliente)).toDomain();
    }

    @Override
    public List<Cliente> listar() {
        return jpa.findAll().stream().map(ClienteEntity::toDomain).toList();
    }

    @Override
    public boolean existsById(Long idCliente) {
        return jpa.existsById(idCliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return jpa.findById(id).orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado")).toDomain();

    }


    @Override
    public void excluir(Long id) {
        jpa.deleteById(id);
    }

}
