package com.elearning.application.dto;

import com.elearning.domain.model.StatusAula;
import com.elearning.domain.model.TipoAula;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para Aula - Demonstra DTOs aninhados e relacionamentos
 */
@Schema(description = "DTO para operações com aulas")
public class AulaDTO {
    
    @Schema(description = "ID único da aula", example = "1")
    private Long id;
    
    @NotBlank(message = "Título da aula é obrigatório")
    @Size(min = 3, max = 100, message = "Título deve ter entre 3 e 100 caracteres")
    @Schema(description = "Título da aula", example = "Introdução ao Java", required = true)
    private String titulo;
    
    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 1000, message = "Descrição deve ter entre 10 e 1000 caracteres")
    @Schema(description = "Descrição da aula", example = "Conceitos básicos de Java", required = true)
    private String descricao;
    
    @NotNull(message = "Duração é obrigatória")
    @Positive(message = "Duração deve ser positiva")
    @Schema(description = "Duração em minutos", example = "45.5", required = true)
    private BigDecimal duracao;
    
    @Schema(description = "URL do vídeo", example = "https://example.com/video.mp4")
    private String urlVideo;
    
    @Schema(description = "URL do material", example = "https://example.com/material.pdf")
    private String urlMaterial;
    
    @Schema(description = "Conteúdo da aula")
    private String conteudo;
    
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
    private List<QuestaoDTO> questoes;
    
    @Schema(description = "Total de questões", example = "5")
    private Integer totalQuestoes;
    
    // Construtores
    public AulaDTO() {}
    
    public AulaDTO(String titulo, String descricao, BigDecimal duracao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.duracao = duracao;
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
    
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    
    public List<QuestaoDTO> getQuestoes() { return questoes; }
    public void setQuestoes(List<QuestaoDTO> questoes) { this.questoes = questoes; }
    
    public Integer getTotalQuestoes() { return totalQuestoes; }
    public void setTotalQuestoes(Integer totalQuestoes) { this.totalQuestoes = totalQuestoes; }
}
