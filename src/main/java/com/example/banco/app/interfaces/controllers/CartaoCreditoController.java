package com.example.banco.app.interfaces.controllers;

import com.example.banco.app.application.service.CartaoCreditoService;
import com.example.banco.app.application.service.ClienteService;
import com.example.banco.app.domain.model.CartaoCredito;
import com.example.banco.app.domain.model.Cliente;
import com.example.banco.app.interfaces.dto.CartaoCreditoDTO;
import com.example.banco.app.interfaces.dto.ClienteDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartoes-credito")
public class CartaoCreditoController {
    private final CartaoCreditoService service;

    public CartaoCreditoController(CartaoCreditoService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody CartaoCreditoDTO dto) {
        try {
            var cartao = new CartaoCredito();
            BeanUtils.copyProperties(dto, cartao);
            var salvo = service.salvar(cartao);
            return ResponseEntity.ok(salvo);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<CartaoCreditoDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }
    @GetMapping
    @RequestMapping("/cliente/{idCliente}")
    public ResponseEntity<List<CartaoCreditoDTO>> listarPorCliente(@PathVariable Long idCliente){
        return ResponseEntity.ok(service.listarPorIdCliente(idCliente));
    }

    @GetMapping
    @RequestMapping("/limite/{limite}")
    public ResponseEntity<List<CartaoCreditoDTO>> listarPorLimiteMaiorQue(@PathVariable Double limite){
        return ResponseEntity.ok(service.listarPorLimiteMaiorQue(limite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {
        try {
            service.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

}
