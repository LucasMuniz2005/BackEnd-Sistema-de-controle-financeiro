package com.financeiro.controller;

import com.financeiro.model.Lancamento;
import com.financeiro.repository.LancamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/lancamentos")
@CrossOrigin(origins = "*")
public class LancamentoController {
    
    @Autowired
    private LancamentoRepository repository;
    
    @GetMapping
    public List<Lancamento> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Lancamento> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/usuario/{idUsuario}")
    public List<Lancamento> listarPorUsuario(@PathVariable Long idUsuario) {
        return repository.findByIdUsuarioOrderByDataDesc(idUsuario);
    }
    
    @PostMapping
    public Lancamento criar(@Valid @RequestBody Lancamento lancamento) {
        return repository.save(lancamento);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Lancamento> atualizar(@PathVariable Long id, @Valid @RequestBody Lancamento lancamento) {
        return repository.findById(id)
                .map(existente -> {
                    lancamento.setId(id);
                    Lancamento atualizado = repository.save(lancamento);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        return repository.findById(id)
                .map(lancamento -> {
                    repository.delete(lancamento);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
