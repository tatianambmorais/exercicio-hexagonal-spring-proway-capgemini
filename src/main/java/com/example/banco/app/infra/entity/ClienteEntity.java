package com.example.banco.app.infra.entity;

import com.example.banco.app.domain.model.Cliente;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ClienteEntity {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;

    public Cliente toDomain(){
        return new Cliente(id, nome, email);
    }

    public static ClienteEntity fromDomain(Cliente cliente){
        ClienteEntity entity = new ClienteEntity();
        entity.id = cliente.getId();
        entity.nome = cliente.getNome();
        entity.email = cliente.getEmail();
        return entity;
    }

}