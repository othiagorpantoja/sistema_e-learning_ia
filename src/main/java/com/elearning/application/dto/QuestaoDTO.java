package com.elearning.application.dto;

import com.elearning.domain.model.StatusQuestao;
import com.elearning.domain.model.TipoQuestao;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para Questão
 */
@Schema(description = "DTO para operações com questões")
public class QuestaoDTO {
    
    @Schema(description = "ID único da questão", example = "1")
    private Long id;
    
    @NotBlank(message = "Enunciado é obrigatório")
    @Size(min = 10, max = 1000, message = "Enunciado deve ter entre 10 e 1000 caracteres")
    @Schema(description = "Enunciado da questão", example = "Qual é a principal característica do Java?", required = true)
    private String enunciado;
    
    @NotNull(message = "Aula é obrigatória")
    @Schema(description = "ID da aula", example = "1", required = true)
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
    private List<AlternativaDTO> alternativas;
    
    // Construtores
    public QuestaoDTO() {}
    
    public QuestaoDTO(String enunciado, Long aulaId, TipoQuestao tipo) {
        this.enunciado = enunciado;
        this.aulaId = aulaId;
        this.tipo = tipo;
    }
    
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
    
    public List<AlternativaDTO> getAlternativas() { return alternativas; }
    public void setAlternativas(List<AlternativaDTO> alternativas) { this.alternativas = alternativas; }
}
