package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response DTO para alternativas
 */
@Schema(description = "Response para operações com alternativas")
public class AlternativaResponse {
    
    @Schema(description = "ID único da alternativa", example = "1")
    private Long id;
    
    @Schema(description = "Texto da alternativa", example = "Orientação a objetos")
    private String texto;
    
    @Schema(description = "ID da questão", example = "1")
    private Long questaoId;
    
    @Schema(description = "Indica se é a alternativa correta", example = "true")
    private Boolean correta;
    
    @Schema(description = "Ordem da alternativa", example = "1")
    private Integer ordem;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public AlternativaResponse() {}
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    
    public Long getQuestaoId() { return questaoId; }
    public void setQuestaoId(Long questaoId) { this.questaoId = questaoId; }
    
    public Boolean getCorreta() { return correta; }
    public void setCorreta(Boolean correta) { this.correta = correta; }
    
    public Integer getOrdem() { return ordem; }
    public void setOrdem(Integer ordem) { this.ordem = ordem; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
