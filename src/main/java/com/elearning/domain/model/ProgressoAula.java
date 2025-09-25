package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade ProgressoAula - Controla o progresso do estudante em cada aula
 */
@Entity
@Table(name = "progresso_aulas")
public class ProgressoAula {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Estudante é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudante_id", nullable = false)
    private Estudante estudante;
    
    @NotNull(message = "Aula é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aula_id", nullable = false)
    private Aula aula;
    
    @Column(name = "tempo_assistido", precision = 8, scale = 2)
    private BigDecimal tempoAssistido = BigDecimal.ZERO; // em minutos
    
    @Column(name = "percentual_concluido", precision = 5, scale = 2)
    private BigDecimal percentualConcluido = BigDecimal.ZERO;
    
    @Column(name = "concluida")
    private Boolean concluida = false;
    
    @Column(name = "data_inicio")
    private LocalDateTime dataInicio;
    
    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public ProgressoAula() {}
    
    public ProgressoAula(Estudante estudante, Aula aula) {
        this.estudante = estudante;
        this.aula = aula;
        this.tempoAssistido = BigDecimal.ZERO;
        this.percentualConcluido = BigDecimal.ZERO;
        this.concluida = false;
        this.dataInicio = LocalDateTime.now();
    }
    
    // Métodos de negócio
    public void atualizarProgresso(BigDecimal tempoAssistido, BigDecimal percentualConcluido) {
        if (tempoAssistido != null && tempoAssistido.compareTo(BigDecimal.ZERO) >= 0) {
            this.tempoAssistido = tempoAssistido;
        }
        
        if (percentualConcluido != null && percentualConcluido.compareTo(BigDecimal.ZERO) >= 0 
            && percentualConcluido.compareTo(BigDecimal.valueOf(100)) <= 0) {
            this.percentualConcluido = percentualConcluido;
            
            if (percentualConcluido.compareTo(BigDecimal.valueOf(100)) >= 0) {
                this.concluida = true;
                this.dataConclusao = LocalDateTime.now();
            }
        }
    }
    
    public void marcarComoConcluida() {
        this.concluida = true;
        this.percentualConcluido = BigDecimal.valueOf(100);
        this.dataConclusao = LocalDateTime.now();
    }
    
    public boolean isConcluida() {
        return Boolean.TRUE.equals(this.concluida);
    }
    
    public BigDecimal calcularTempoRestante() {
        if (this.aula != null && this.aula.getDuracao() != null) {
            return this.aula.getDuracao().subtract(this.tempoAssistido);
        }
        return BigDecimal.ZERO;
    }
    
    public boolean isIniciada() {
        return this.dataInicio != null;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }
    
    public Aula getAula() { return aula; }
    public void setAula(Aula aula) { this.aula = aula; }
    
    public BigDecimal getTempoAssistido() { return tempoAssistido; }
    public void setTempoAssistido(BigDecimal tempoAssistido) { this.tempoAssistido = tempoAssistido; }
    
    public BigDecimal getPercentualConcluido() { return percentualConcluido; }
    public void setPercentualConcluido(BigDecimal percentualConcluido) { this.percentualConcluido = percentualConcluido; }
    
    public Boolean getConcluida() { return concluida; }
    public void setConcluida(Boolean concluida) { this.concluida = concluida; }
    
    public LocalDateTime getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDateTime dataInicio) { this.dataInicio = dataInicio; }
    
    public LocalDateTime getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(LocalDateTime dataConclusao) { this.dataConclusao = dataConclusao; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
