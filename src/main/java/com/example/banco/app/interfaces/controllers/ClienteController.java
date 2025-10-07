package com.example.banco.app.interfaces.controllers;

import com.example.banco.app.application.service.ClienteService;
import com.example.banco.app.domain.model.Cliente;
import com.example.banco.app.interfaces.dto.ClienteDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;

    public ClienteController(ClienteService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> criar(@RequestBody ClienteDTO dto){
        var cliente = new Cliente();
        BeanUtils.copyProperties(dto, cliente);
        return ResponseEntity.ok((service.criarCliente(cliente)));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody ClienteDTO dto) {
        try {
            var cliente = new Cliente();
            BeanUtils.copyProperties(dto, cliente);
            var atualizado = service.atualizar(id, cliente);
            return ResponseEntity.ok(atualizado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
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


