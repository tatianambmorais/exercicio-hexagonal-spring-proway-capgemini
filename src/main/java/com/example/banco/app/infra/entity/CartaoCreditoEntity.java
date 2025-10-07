package com.example.banco.app.infra.entity;

import com.example.banco.app.domain.model.CartaoCredito;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CartaoCreditoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private Double limite;
    private Long clienteId;

    public CartaoCredito toDomain(){
        return new CartaoCredito(id, numero, limite, clienteId);
    }

    public static CartaoCreditoEntity fromDomain(CartaoCredito cartaoCredito){
        CartaoCreditoEntity entity = new CartaoCreditoEntity();
        entity.id = cartaoCredito.getId();
        entity.numero = cartaoCredito.getNumero();
        entity.limite = cartaoCredito.getLimite();
        entity.clienteId = cartaoCredito.getIdCliente();
        return entity;
    }
}
