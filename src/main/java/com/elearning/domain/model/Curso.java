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
 * Entidade Curso - Agregado raiz do domínio de cursos
 * Demonstra como o Cursor AI pode gerar entidades JPA complexas automaticamente
 */
@Entity
@Table(name = "cursos")
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do curso é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 500, message = "Descrição deve ter entre 10 e 500 caracteres")
    @Column(nullable = false, length = 500)
    private String descricao;
    
    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusCurso status = StatusCurso.ATIVO;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelDificuldade nivel = NivelDificuldade.INICIANTE;
    
    @Column(name = "carga_horaria")
    private Integer cargaHoraria;
    
    @Column(name = "url_imagem")
    private String urlImagem;
    
    @Column(name = "tags")
    private String tags; // Separadas por vírgula
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Relacionamentos
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Aula> aulas = new ArrayList<>();
    
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscricao> inscricoes = new ArrayList<>();
    
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Avaliacao> avaliacoes = new ArrayList<>();
    
    // Construtores
    public Curso() {}
    
    public Curso(String nome, String descricao, BigDecimal preco, NivelDificuldade nivel) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.nivel = nivel;
        this.status = StatusCurso.ATIVO;
    }
    
    // Métodos de negócio
    public void adicionarAula(Aula aula) {
        if (aula != null) {
            aula.setCurso(this);
            this.aulas.add(aula);
        }
    }
    
    public void removerAula(Aula aula) {
        if (aula != null) {
            this.aulas.remove(aula);
            aula.setCurso(null);
        }
    }
    
    public boolean isAtivo() {
        return StatusCurso.ATIVO.equals(this.status);
    }
    
    public boolean isGratuito() {
        return this.preco == null || this.preco.compareTo(BigDecimal.ZERO) == 0;
    }
    
    public int getTotalAulas() {
        return this.aulas.size();
    }
    
    public BigDecimal calcularDuracaoTotal() {
        return this.aulas.stream()
                .map(Aula::getDuracao)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    
    public StatusCurso getStatus() { return status; }
    public void setStatus(StatusCurso status) { this.status = status; }
    
    public NivelDificuldade getNivel() { return nivel; }
    public void setNivel(NivelDificuldade nivel) { this.nivel = nivel; }
    
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    
    public String getUrlImagem() { return urlImagem; }
    public void setUrlImagem(String urlImagem) { this.urlImagem = urlImagem; }
    
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    
    public List<Aula> getAulas() { return aulas; }
    public void setAulas(List<Aula> aulas) { this.aulas = aulas; }
    
    public List<Inscricao> getInscricoes() { return inscricoes; }
    public void setInscricoes(List<Inscricao> inscricoes) { this.inscricoes = inscricoes; }
    
    public List<Avaliacao> getAvaliacoes() { return avaliacoes; }
    public void setAvaliacoes(List<Avaliacao> avaliacoes) { this.avaliacoes = avaliacoes; }
}
