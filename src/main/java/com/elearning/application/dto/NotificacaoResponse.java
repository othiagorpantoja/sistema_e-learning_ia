package com.elearning.application.dto;

import com.elearning.domain.model.Notificacao;
import com.elearning.domain.model.StatusNotificacao;
import com.elearning.domain.model.TipoNotificacao;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response para notificações
 */
@Schema(description = "Response para operações com notificações")
public class NotificacaoResponse {
    
    @Schema(description = "ID da notificação", example = "1")
    private Long id;
    
    @Schema(description = "Título da notificação", example = "Novo Curso Disponível!")
    private String titulo;
    
    @Schema(description = "Mensagem da notificação", example = "O curso 'Java Avançado' está disponível!")
    private String mensagem;
    
    @Schema(description = "Tipo da notificação", example = "INFO")
    private TipoNotificacao tipo;
    
    @Schema(description = "Status da notificação", example = "NAO_LIDA")
    private StatusNotificacao status;
    
    @Schema(description = "URL de ação (opcional)", example = "/cursos/1")
    private String urlAcao;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data de leitura")
    private LocalDateTime dataLeitura;
    
    // Construtores
    public NotificacaoResponse() {}
    
    public NotificacaoResponse(Notificacao notificacao) {
        this.id = notificacao.getId();
        this.titulo = notificacao.getTitulo();
        this.mensagem = notificacao.getMensagem();
        this.tipo = notificacao.getTipo();
        this.status = notificacao.getStatus();
        this.urlAcao = notificacao.getUrlAcao();
        this.dataCriacao = notificacao.getDataCriacao();
        this.dataLeitura = notificacao.getDataLeitura();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataLeitura() { return dataLeitura; }
    public void setDataLeitura(LocalDateTime dataLeitura) { this.dataLeitura = dataLeitura; }
}
