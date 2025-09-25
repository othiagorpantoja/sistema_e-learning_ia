package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Aula - Parte do agregado Curso
 * Demonstra relacionamentos JPA complexos gerados automaticamente
 */
@Entity
@Table(name = "aulas")
public class Aula {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Título da aula é obrigatório")
    @Size(min = 3, max = 100, message = "Título deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String titulo;
    
    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 1000, message = "Descrição deve ter entre 10 e 1000 caracteres")
    @Column(nullable = false, length = 1000)
    private String descricao;
    
    @NotNull(message = "Duração é obrigatória")
    @Positive(message = "Duração deve ser positiva")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal duracao; // em minutos
    
    @Column(name = "url_video")
    private String urlVideo;
    
    @Column(name = "url_material")
    private String urlMaterial;
    
    @Column(name = "conteudo", columnDefinition = "TEXT")
    private String conteudo;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAula tipo = TipoAula.VIDEO;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAula status = StatusAula.ATIVA;
    
    @Column(name = "ordem")
    private Integer ordem;
    
    @Column(name = "gratuita")
    private Boolean gratuita = false;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Relacionamentos
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;
    
    @OneToMany(mappedBy = "aula", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProgressoAula> progressos = new ArrayList<>();
    
    @OneToMany(mappedBy = "aula", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Questao> questoes = new ArrayList<>();
    
    // Construtores
    public Aula() {}
    
    public Aula(String titulo, String descricao, BigDecimal duracao, Curso curso) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.duracao = duracao;
        this.curso = curso;
        this.status = StatusAula.ATIVA;
        this.tipo = TipoAula.VIDEO;
    }
    
    // Métodos de negócio
    public void adicionarQuestao(Questao questao) {
        if (questao != null) {
            questao.setAula(this);
            this.questoes.add(questao);
        }
    }
    
    public void removerQuestao(Questao questao) {
        if (questao != null) {
            this.questoes.remove(questao);
            questao.setAula(null);
        }
    }
    
    public boolean isAtiva() {
        return StatusAula.ATIVA.equals(this.status);
    }
    
    public boolean isGratuita() {
        return Boolean.TRUE.equals(this.gratuita);
    }
    
    public boolean temVideo() {
        return this.urlVideo != null && !this.urlVideo.trim().isEmpty();
    }
    
    public boolean temMaterial() {
        return this.urlMaterial != null && !this.urlMaterial.trim().isEmpty();
    }
    
    public int getTotalQuestoes() {
        return this.questoes.size();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public BigDecimal getDuracao() { return duracao; }
    public void setDuracao(BigDecimal duracao) { this.duracao = duracao; }
    
    public String getUrlVideo() { return urlVideo; }
    public void setUrlVideo(String urlVideo) { this.urlVideo = urlVideo; }
    
    public String getUrlMaterial() { return urlMaterial; }
    public void setUrlMaterial(String urlMaterial) { this.urlMaterial = urlMaterial; }
    
    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
    
    public TipoAula getTipo() { return tipo; }
    public void setTipo(TipoAula tipo) { this.tipo = tipo; }
    
    public StatusAula getStatus() { return status; }
    public void setStatus(StatusAula status) { this.status = status; }
    
    public Integer getOrdem() { return ordem; }
    public void setOrdem(Integer ordem) { this.ordem = ordem; }
    
    public Boolean getGratuita() { return gratuita; }
    public void setGratuita(Boolean gratuita) { this.gratuita = gratuita; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
    
    public List<ProgressoAula> getProgressos() { return progressos; }
    public void setProgressos(List<ProgressoAula> progressos) { this.progressos = progressos; }
    
    public List<Questao> getQuestoes() { return questoes; }
    public void setQuestoes(List<Questao> questoes) { this.questoes = questoes; }
}
