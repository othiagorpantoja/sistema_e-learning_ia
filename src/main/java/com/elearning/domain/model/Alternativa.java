package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Entidade Alternativa - Alternativas para questões de múltipla escolha
 */
@Entity
@Table(name = "alternativas")
public class Alternativa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Texto da alternativa é obrigatório")
    @Size(min = 1, max = 500, message = "Texto deve ter entre 1 e 500 caracteres")
    @Column(nullable = false, length = 500)
    private String texto;
    
    @NotNull(message = "Questão é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "questao_id", nullable = false)
    private Questao questao;
    
    @Column(name = "correta")
    private Boolean correta = false;
    
    @Column(name = "ordem")
    private Integer ordem;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public Alternativa() {}
    
    public Alternativa(String texto, Questao questao, Boolean correta) {
        this.texto = texto;
        this.questao = questao;
        this.correta = correta;
    }
    
    // Métodos de negócio
    public boolean isCorreta() {
        return Boolean.TRUE.equals(this.correta);
    }
    
    public void marcarComoCorreta() {
        this.correta = true;
    }
    
    public void marcarComoIncorreta() {
        this.correta = false;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    
    public Questao getQuestao() { return questao; }
    public void setQuestao(Questao questao) { this.questao = questao; }
    
    public Boolean getCorreta() { return correta; }
    public void setCorreta(Boolean correta) { this.correta = correta; }
    
    public Integer getOrdem() { return ordem; }
    public void setOrdem(Integer ordem) { this.ordem = ordem; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
