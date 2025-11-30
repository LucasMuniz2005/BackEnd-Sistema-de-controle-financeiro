package com.financeiro.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "lancamento")
public class Lancamento implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lancamento")
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Tipo é obrigatório")
    @Column(nullable = false, length = 20)
    private TipoLancamento tipo;
    
    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser maior que zero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;
    
    @NotNull(message = "Data é obrigatória")
    @Column(nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate data;
    
    @Column(length = 200)
    private String descricao;
    
    @NotNull(message = "ID do usuário é obrigatório")
    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;
    
    @NotNull(message = "ID da categoria é obrigatório")
    @Column(name = "id_categoria", nullable = false)
    private Long idCategoria;
    
    @Column(name = "id_orcamento")
    private Long idOrcamento;
    
    // Construtores
    public Lancamento() {}
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public TipoLancamento getTipo() { return tipo; }
    public void setTipo(TipoLancamento tipo) { this.tipo = tipo; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    
    public Long getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Long idCategoria) { this.idCategoria = idCategoria; }
    
    public Long getIdOrcamento() { return idOrcamento; }
    public void setIdOrcamento(Long idOrcamento) { this.idOrcamento = idOrcamento; }
    
    public boolean isDespesa() {
        return this.tipo == TipoLancamento.DESPESA;
    }
    
    public boolean isReceita() {
        return this.tipo == TipoLancamento.RECEITA;
    }
}
