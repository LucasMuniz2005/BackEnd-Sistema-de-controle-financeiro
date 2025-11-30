package com.financeiro.repository;

import com.financeiro.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
    
    // Spring cria automaticamente: save(), findAll(), findById(), delete()
    
    // Métodos customizados:
    List<Lancamento> findByIdUsuario(Long idUsuario);
    
    List<Lancamento> findByIdUsuarioOrderByDataDesc(Long idUsuario);
}
