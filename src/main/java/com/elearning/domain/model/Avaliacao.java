package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Entidade Avaliacao - Sistema de avaliações dos cursos
 */
@Entity
@Table(name = "avaliacoes")
public class Avaliacao {
    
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
    
    @NotNull(message = "Nota é obrigatória")
    @Min(value = 1, message = "Nota deve ser pelo menos 1")
    @Max(value = 5, message = "Nota deve ser no máximo 5")
    @Column(nullable = false)
    private Integer nota;
    
    @Size(max = 1000, message = "Comentário deve ter no máximo 1000 caracteres")
    @Column(name = "comentario", length = 1000)
    private String comentario;
    
    @Column(name = "recomenda")
    private Boolean recomenda;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAvaliacao status = StatusAvaliacao.ATIVA;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public Avaliacao() {}
    
    public Avaliacao(Estudante estudante, Curso curso, Integer nota) {
        this.estudante = estudante;
        this.curso = curso;
        this.nota = nota;
        this.status = StatusAvaliacao.ATIVA;
    }
    
    // Métodos de negócio
    public void atualizarAvaliacao(Integer nota, String comentario, Boolean recomenda) {
        if (nota != null && nota >= 1 && nota <= 5) {
            this.nota = nota;
        }
        if (comentario != null) {
            this.comentario = comentario;
        }
        if (recomenda != null) {
            this.recomenda = recomenda;
        }
    }
    
    public boolean isPositiva() {
        return this.nota != null && this.nota >= 4;
    }
    
    public boolean isNegativa() {
        return this.nota != null && this.nota <= 2;
    }
    
    public boolean isNeutra() {
        return this.nota != null && this.nota == 3;
    }
    
    public boolean isAtiva() {
        return StatusAvaliacao.ATIVA.equals(this.status);
    }
    
    public String getClassificacaoNota() {
        if (this.nota == null) return "Não avaliado";
        
        switch (this.nota) {
            case 5: return "Excelente";
            case 4: return "Muito Bom";
            case 3: return "Bom";
            case 2: return "Regular";
            case 1: return "Ruim";
            default: return "Inválido";
        }
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }
    
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
    
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
    
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    
    public Boolean getRecomenda() { return recomenda; }
    public void setRecomenda(Boolean recomenda) { this.recomenda = recomenda; }
    
    public StatusAvaliacao getStatus() { return status; }
    public void setStatus(StatusAvaliacao status) { this.status = status; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
