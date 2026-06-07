package com.senac.meccontrol.controller;

import com.senac.meccontrol.model.OrdemServico;
import com.senac.meccontrol.service.OrdemServicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ordens-servico")
@CrossOrigin(origins = "*")
public class OrdemServicoController {

    @Autowired
    private OrdemServicoService service;

    @PostMapping
    public ResponseEntity<OrdemServico> criar(@RequestBody OrdemServico os) {
        return ResponseEntity.ok(service.criarOS(os));
    }

    @GetMapping
    public ResponseEntity<List<OrdemServico>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdemServico> buscarPorId(@PathVariable String id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdemServico> atualizar(@PathVariable String id, @RequestBody OrdemServico os) {
        try {
            return ResponseEntity.ok(service.atualizarOS(id, os));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // A ROTA CRUCIAL: Agora chamando o método correto que grava no Mongo!
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<OrdemServico> finalizar(@PathVariable String id) {
        try {
            OrdemServico osFinalizada = service.finalizarOS(id);
            return ResponseEntity.ok(osFinalizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OrdemServico> atualizarParcial(@PathVariable String id, @RequestBody Map<String, Object> campos) {
        try {
            return ResponseEntity.ok(service.atualizarParcialOS(id, campos));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        try {
            service.deletarOS(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}