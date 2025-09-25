package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade Inscricao - Representa a inscrição de um estudante em um curso
 */
@Entity
@Table(name = "inscricoes")
public class Inscricao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Estudante é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudante_id", nullable = false)
    private Estudante estudante;
    
    @NotNull(message = "Curso é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusInscricao status = StatusInscricao.ATIVA;
    
    @Column(name = "valor_pago", precision = 10, scale = 2)
    private BigDecimal valorPago;
    
    @Column(name = "desconto_aplicado", precision = 5, scale = 2)
    private BigDecimal descontoAplicado;
    
    @CreationTimestamp
    @Column(name = "data_inscricao", nullable = false, updatable = false)
    private LocalDateTime dataInscricao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;
    
    @Column(name = "progresso_percentual", precision = 5, scale = 2)
    private BigDecimal progressoPercentual = BigDecimal.ZERO;
    
    // Construtores
    public Inscricao() {}
    
    public Inscricao(Estudante estudante, Curso curso) {
        this.estudante = estudante;
        this.curso = curso;
        this.status = StatusInscricao.ATIVA;
        this.valorPago = curso.getPreco();
        this.progressoPercentual = BigDecimal.ZERO;
    }
    
    // Métodos de negócio
    public void aplicarDesconto(BigDecimal percentualDesconto) {
        if (percentualDesconto != null && percentualDesconto.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal valorOriginal = this.curso.getPreco();
            BigDecimal desconto = valorOriginal.multiply(percentualDesconto.divide(BigDecimal.valueOf(100)));
            this.descontoAplicado = desconto;
            this.valorPago = valorOriginal.subtract(desconto);
        }
    }
    
    public void atualizarProgresso(BigDecimal novoProgresso) {
        if (novoProgresso != null && novoProgresso.compareTo(BigDecimal.ZERO) >= 0 
            && novoProgresso.compareTo(BigDecimal.valueOf(100)) <= 0) {
            this.progressoPercentual = novoProgresso;
            
            if (novoProgresso.compareTo(BigDecimal.valueOf(100)) == 0) {
                this.status = StatusInscricao.CONCLUIDA;
                this.dataConclusao = LocalDateTime.now();
            }
        }
    }
    
    public boolean isAtiva() {
        return StatusInscricao.ATIVA.equals(this.status);
    }
    
    public boolean isConcluida() {
        return StatusInscricao.CONCLUIDA.equals(this.status);
    }
    
    public boolean isGratuita() {
        return this.valorPago == null || this.valorPago.compareTo(BigDecimal.ZERO) == 0;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }
    
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
    
    public StatusInscricao getStatus() { return status; }
    public void setStatus(StatusInscricao status) { this.status = status; }
    
    public BigDecimal getValorPago() { return valorPago; }
    public void setValorPago(BigDecimal valorPago) { this.valorPago = valorPago; }
    
    public BigDecimal getDescontoAplicado() { return descontoAplicado; }
    public void setDescontoAplicado(BigDecimal descontoAplicado) { this.descontoAplicado = descontoAplicado; }
    
    public LocalDateTime getDataInscricao() { return dataInscricao; }
    public void setDataInscricao(LocalDateTime dataInscricao) { this.dataInscricao = dataInscricao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    
    public LocalDateTime getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(LocalDateTime dataConclusao) { this.dataConclusao = dataConclusao; }
    
    public BigDecimal getProgressoPercentual() { return progressoPercentual; }
    public void setProgressoPercentual(BigDecimal progressoPercentual) { this.progressoPercentual = progressoPercentual; }
}
