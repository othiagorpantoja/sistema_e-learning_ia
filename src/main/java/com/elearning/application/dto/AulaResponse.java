package com.elearning.application.dto;

import com.elearning.domain.model.StatusAula;
import com.elearning.domain.model.TipoAula;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO para aulas
 */
@Schema(description = "Response para operações com aulas")
public class AulaResponse {
    
    @Schema(description = "ID único da aula", example = "1")
    private Long id;
    
    @Schema(description = "Título da aula", example = "Introdução ao Java")
    private String titulo;
    
    @Schema(description = "Descrição da aula", example = "Conceitos básicos de Java")
    private String descricao;
    
    @Schema(description = "Duração em minutos", example = "45.5")
    private BigDecimal duracao;
    
    @Schema(description = "URL do vídeo", example = "https://example.com/video.mp4")
    private String urlVideo;
    
    @Schema(description = "URL do material", example = "https://example.com/material.pdf")
    private String urlMaterial;
    
    @Schema(description = "Tipo da aula", example = "VIDEO")
    private TipoAula tipo;
    
    @Schema(description = "Status da aula", example = "ATIVA")
    private StatusAula status;
    
    @Schema(description = "Ordem da aula no curso", example = "1")
    private Integer ordem;
    
    @Schema(description = "Indica se a aula é gratuita", example = "false")
    private Boolean gratuita;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    @Schema(description = "ID do curso")
    private Long cursoId;
    
    @Schema(description = "Lista de questões da aula")
    private List<QuestaoResponse> questoes;
    
    @Schema(description = "Total de questões", example = "5")
    private Integer totalQuestoes;
    
    // Construtores
    public AulaResponse() {}
    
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
    
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    
    public List<QuestaoResponse> getQuestoes() { return questoes; }
    public void setQuestoes(List<QuestaoResponse> questoes) { this.questoes = questoes; }
    
    public Integer getTotalQuestoes() { return totalQuestoes; }
    public void setTotalQuestoes(Integer totalQuestoes) { this.totalQuestoes = totalQuestoes; }
}
