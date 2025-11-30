package com.financeiro.repository;

import com.financeiro.model.Orcamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
    
    List<Orcamento> findByIdUsuario(Long idUsuario);
    
    List<Orcamento> findByIdUsuarioAndAtivoTrue(Long idUsuario);
}
