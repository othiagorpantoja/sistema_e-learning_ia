package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Entidade Notificacao - Sistema de notificações em tempo real
 */
@Entity
@Table(name = "notificacoes")
public class Notificacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Estudante é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudante_id", nullable = false)
    private Estudante estudante;
    
    @NotBlank(message = "Título é obrigatório")
    @Size(min = 3, max = 100, message = "Título deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String titulo;
    
    @NotBlank(message = "Mensagem é obrigatória")
    @Size(min = 10, max = 500, message = "Mensagem deve ter entre 10 e 500 caracteres")
    @Column(nullable = false, length = 500)
    private String mensagem;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoNotificacao tipo = TipoNotificacao.INFO;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusNotificacao status = StatusNotificacao.NAO_LIDA;
    
    @Column(name = "url_acao")
    private String urlAcao;
    
    @Column(name = "data_leitura")
    private LocalDateTime dataLeitura;
    
    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public Notificacao() {}
    
    public Notificacao(Estudante estudante, String titulo, String mensagem, TipoNotificacao tipo) {
        this.estudante = estudante;
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.tipo = tipo;
        this.status = StatusNotificacao.NAO_LIDA;
    }
    
    // Métodos de negócio
    public void marcarComoLida() {
        this.status = StatusNotificacao.LIDA;
        this.dataLeitura = LocalDateTime.now();
    }
    
    public void marcarComoNaoLida() {
        this.status = StatusNotificacao.NAO_LIDA;
        this.dataLeitura = null;
    }
    
    public boolean isLida() {
        return StatusNotificacao.LIDA.equals(this.status);
    }
    
    public boolean isNaoLida() {
        return StatusNotificacao.NAO_LIDA.equals(this.status);
    }
    
    public boolean isInfo() {
        return TipoNotificacao.INFO.equals(this.tipo);
    }
    
    public boolean isSucesso() {
        return TipoNotificacao.SUCESSO.equals(this.tipo);
    }
    
    public boolean isAviso() {
        return TipoNotificacao.AVISO.equals(this.tipo);
    }
    
    public boolean isErro() {
        return TipoNotificacao.ERRO.equals(this.tipo);
    }
    
    public boolean temAcao() {
        return this.urlAcao != null && !this.urlAcao.trim().isEmpty();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    
    public TipoNotificacao getTipo() { return tipo; }
    public void setTipo(TipoNotificacao tipo) { this.tipo = tipo; }
    
    public StatusNotificacao getStatus() { return status; }
    public void setStatus(StatusNotificacao status) { this.status = status; }
    
    public String getUrlAcao() { return urlAcao; }
    public void setUrlAcao(String urlAcao) { this.urlAcao = urlAcao; }
    
    public LocalDateTime getDataLeitura() { return dataLeitura; }
    public void setDataLeitura(LocalDateTime dataLeitura) { this.dataLeitura = dataLeitura; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
