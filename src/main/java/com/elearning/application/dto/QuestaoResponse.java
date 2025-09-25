package com.elearning.application.dto;

import com.elearning.domain.model.StatusQuestao;
import com.elearning.domain.model.TipoQuestao;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO para questões
 */
@Schema(description = "Response para operações com questões")
public class QuestaoResponse {
    
    @Schema(description = "ID único da questão", example = "1")
    private Long id;
    
    @Schema(description = "Enunciado da questão", example = "Qual é a principal característica do Java?")
    private String enunciado;
    
    @Schema(description = "ID da aula", example = "1")
    private Long aulaId;
    
    @Schema(description = "Tipo da questão", example = "MULTIPLA_ESCOLHA")
    private TipoQuestao tipo;
    
    @Schema(description = "Pontos da questão", example = "1")
    private Integer pontos;
    
    @Schema(description = "Ordem da questão", example = "1")
    private Integer ordem;
    
    @Schema(description = "Status da questão", example = "ATIVA")
    private StatusQuestao status;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    @Schema(description = "Lista de alternativas")
    private List<AlternativaResponse> alternativas;
    
    // Construtores
    public QuestaoResponse() {}
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }
    
    public Long getAulaId() { return aulaId; }
    public void setAulaId(Long aulaId) { this.aulaId = aulaId; }
    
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
    
    public List<AlternativaResponse> getAlternativas() { return alternativas; }
    public void setAlternativas(List<AlternativaResponse> alternativas) { this.alternativas = alternativas; }
}
