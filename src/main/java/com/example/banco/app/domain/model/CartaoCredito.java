package com.example.banco.app.domain.model;

public class CartaoCredito {
    private Long id;
    private String numero;
    private Double limite;
    private Long idCliente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Double getLimite() {
        return limite;
    }

    public void setLimite(Double limite) {
        this.limite = limite;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

        public CartaoCredito(Long id, String numero, Double limite, Long idCliente){
        this.id = id;
        this.numero = numero;
        this.limite = limite;
        this.idCliente = idCliente;
    }

    public CartaoCredito() {
    }
}
