package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Questao - Questões para avaliação das aulas
 */
@Entity
@Table(name = "questoes")
public class Questao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Enunciado é obrigatório")
    @Size(min = 10, max = 1000, message = "Enunciado deve ter entre 10 e 1000 caracteres")
    @Column(nullable = false, length = 1000)
    private String enunciado;
    
    @NotNull(message = "Aula é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aula_id", nullable = false)
    private Aula aula;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoQuestao tipo = TipoQuestao.MULTIPLA_ESCOLHA;
    
    @Column(name = "pontos")
    private Integer pontos = 1;
    
    @Column(name = "ordem")
    private Integer ordem;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusQuestao status = StatusQuestao.ATIVA;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Relacionamentos
    @OneToMany(mappedBy = "questao", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Alternativa> alternativas = new ArrayList<>();
    
    @OneToMany(mappedBy = "questao", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RespostaQuestao> respostas = new ArrayList<>();
    
    // Construtores
    public Questao() {}
    
    public Questao(String enunciado, Aula aula, TipoQuestao tipo) {
        this.enunciado = enunciado;
        this.aula = aula;
        this.tipo = tipo;
        this.status = StatusQuestao.ATIVA;
        this.pontos = 1;
    }
    
    // Métodos de negócio
    public void adicionarAlternativa(Alternativa alternativa) {
        if (alternativa != null) {
            alternativa.setQuestao(this);
            this.alternativas.add(alternativa);
        }
    }
    
    public void removerAlternativa(Alternativa alternativa) {
        if (alternativa != null) {
            this.alternativas.remove(alternativa);
            alternativa.setQuestao(null);
        }
    }
    
    public boolean isAtiva() {
        return StatusQuestao.ATIVA.equals(this.status);
    }
    
    public boolean isMultiplaEscolha() {
        return TipoQuestao.MULTIPLA_ESCOLHA.equals(this.tipo);
    }
    
    public boolean isVerdadeiroFalso() {
        return TipoQuestao.VERDADEIRO_FALSO.equals(this.tipo);
    }
    
    public boolean isDissertativa() {
        return TipoQuestao.DISSERTATIVA.equals(this.tipo);
    }
    
    public Alternativa getAlternativaCorreta() {
        return this.alternativas.stream()
                .filter(Alternativa::isCorreta)
                .findFirst()
                .orElse(null);
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }
    
    public Aula getAula() { return aula; }
    public void setAula(Aula aula) { this.aula = aula; }
    
    public TipoQuestao getTipo() { return tipo; }
    public void setTipo(TipoQuestao tipo) { this.tipo = tipo; }
    
    public Integer getPontos() { return pontos; }
    public void setPontos(Integer pontos) { this.pontos = pontos; }
    
    public Integer getOrdem() { return ordem; }
    public void setOrdem(Integer ordem) { this.ordem = ordem; }
    
    public StatusQuestao getStatus() { return status; }
    public void setStatus(StatusQuestao status) { this.status = status; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    
    public List<Alternativa> getAlternativas() { return alternativas; }
    public void setAlternativas(List<Alternativa> alternativas) { this.alternativas = alternativas; }
    
    public List<RespostaQuestao> getRespostas() { return respostas; }
    public void setRespostas(List<RespostaQuestao> respostas) { this.respostas = respostas; }
}
