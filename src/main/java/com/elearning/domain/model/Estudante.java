package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Estudante - Agregado raiz do domínio de estudantes
 * Demonstra validações complexas e relacionamentos JPA
 */
@Entity
@Table(name = "estudantes")
public class Estudante {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ter formato válido")
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 6, message = "Senha deve ter pelo menos 6 caracteres")
    @Column(nullable = false)
    private String senha;
    
    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;
    
    @Column(name = "telefone", length = 20)
    private String telefone;
    
    @Column(name = "url_foto")
    private String urlFoto;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEstudante status = StatusEstudante.ATIVO;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEstudante tipo = TipoEstudante.COMUM;
    
    @Column(name = "pontos")
    private Integer pontos = 0;
    
    @Column(name = "nivel")
    private Integer nivel = 1;
    
    @Column(name = "bio", length = 500)
    private String bio;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    @Column(name = "ultimo_acesso")
    private LocalDateTime ultimoAcesso;
    
    // Relacionamentos
    @OneToMany(mappedBy = "estudante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscricao> inscricoes = new ArrayList<>();
    
    @OneToMany(mappedBy = "estudante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProgressoAula> progressos = new ArrayList<>();
    
    @OneToMany(mappedBy = "estudante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Avaliacao> avaliacoes = new ArrayList<>();
    
    @OneToMany(mappedBy = "estudante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notificacao> notificacoes = new ArrayList<>();
    
    // Construtores
    public Estudante() {}
    
    public Estudante(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.status = StatusEstudante.ATIVO;
        this.tipo = TipoEstudante.COMUM;
        this.pontos = 0;
        this.nivel = 1;
    }
    
    // Métodos de negócio
    public void adicionarPontos(Integer pontos) {
        if (pontos != null && pontos > 0) {
            this.pontos += pontos;
            this.calcularNivel();
        }
    }
    
    public void removerPontos(Integer pontos) {
        if (pontos != null && pontos > 0) {
            this.pontos = Math.max(0, this.pontos - pontos);
        }
    }
    
    private void calcularNivel() {
        // Sistema de níveis baseado em pontos
        if (this.pontos >= 1000) {
            this.nivel = 5; // Expert
        } else if (this.pontos >= 500) {
            this.nivel = 4; // Avançado
        } else if (this.pontos >= 200) {
            this.nivel = 3; // Intermediário
        } else if (this.pontos >= 50) {
            this.nivel = 2; // Iniciante Avançado
        } else {
            this.nivel = 1; // Iniciante
        }
    }
    
    public boolean isAtivo() {
        return StatusEstudante.ATIVO.equals(this.status);
    }
    
    public boolean isPremium() {
        return TipoEstudante.PREMIUM.equals(this.tipo);
    }
    
    public void atualizarUltimoAcesso() {
        this.ultimoAcesso = LocalDateTime.now();
    }
    
    public int getTotalCursosInscritos() {
        return this.inscricoes.size();
    }
    
    public int getTotalAulasConcluidas() {
        return (int) this.progressos.stream()
                .filter(p -> p.isConcluida())
                .count();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getUrlFoto() { return urlFoto; }
    public void setUrlFoto(String urlFoto) { this.urlFoto = urlFoto; }
    
    public StatusEstudante getStatus() { return status; }
    public void setStatus(StatusEstudante status) { this.status = status; }
    
    public TipoEstudante getTipo() { return tipo; }
    public void setTipo(TipoEstudante tipo) { this.tipo = tipo; }
    
    public Integer getPontos() { return pontos; }
    public void setPontos(Integer pontos) { this.pontos = pontos; }
    
    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    
    public LocalDateTime getUltimoAcesso() { return ultimoAcesso; }
    public void setUltimoAcesso(LocalDateTime ultimoAcesso) { this.ultimoAcesso = ultimoAcesso; }
    
    public List<Inscricao> getInscricoes() { return inscricoes; }
    public void setInscricoes(List<Inscricao> inscricoes) { this.inscricoes = inscricoes; }
    
    public List<ProgressoAula> getProgressos() { return progressos; }
    public void setProgressos(List<ProgressoAula> progressos) { this.progressos = progressos; }
    
    public List<Avaliacao> getAvaliacoes() { return avaliacoes; }
    public void setAvaliacoes(List<Avaliacao> avaliacoes) { this.avaliacoes = avaliacoes; }
    
    public List<Notificacao> getNotificacoes() { return notificacoes; }
    public void setNotificacoes(List<Notificacao> notificacoes) { this.notificacoes = notificacoes; }
}
