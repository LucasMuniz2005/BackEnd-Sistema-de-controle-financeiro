package com.financeiro.controller;

import com.financeiro.model.Orcamento;
import com.financeiro.repository.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/orcamentos")
@CrossOrigin(origins = "*")
public class OrcamentoController {
    
    @Autowired
    private OrcamentoRepository repository;
    
    @GetMapping
    public List<Orcamento> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Orcamento> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/usuario/{idUsuario}")
    public List<Orcamento> listarPorUsuario(@PathVariable Long idUsuario) {
        return repository.findByIdUsuario(idUsuario);
    }
    
    @GetMapping("/usuario/{idUsuario}/ativos")
    public List<Orcamento> listarAtivosPorUsuario(@PathVariable Long idUsuario) {
        return repository.findByIdUsuarioAndAtivoTrue(idUsuario);
    }
    
    @PostMapping
    public Orcamento criar(@Valid @RequestBody Orcamento orcamento) {
        return repository.save(orcamento);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Orcamento> atualizar(@PathVariable Long id, @Valid @RequestBody Orcamento orcamento) {
        return repository.findById(id)
                .map(existente -> {
                    orcamento.setId(id);
                    Orcamento atualizado = repository.save(orcamento);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        return repository.findById(id)
                .map(orcamento -> {
                    repository.delete(orcamento);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
