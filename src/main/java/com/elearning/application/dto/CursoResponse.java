package com.elearning.application.dto;

import com.elearning.domain.model.NivelDificuldade;
import com.elearning.domain.model.StatusCurso;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO para cursos - Demonstra estrutura de resposta padronizada
 */
@Schema(description = "Response para operações com cursos")
public class CursoResponse {
    
    @Schema(description = "ID único do curso", example = "1")
    private Long id;
    
    @Schema(description = "Nome do curso", example = "Java para Iniciantes")
    private String nome;
    
    @Schema(description = "Descrição do curso", example = "Aprenda Java do zero ao avançado")
    private String descricao;
    
    @Schema(description = "Preço do curso", example = "99.90")
    private BigDecimal preco;
    
    @Schema(description = "Status do curso", example = "ATIVO")
    private StatusCurso status;
    
    @Schema(description = "Nível de dificuldade", example = "INICIANTE")
    private NivelDificuldade nivel;
    
    @Schema(description = "Carga horária em horas", example = "40")
    private Integer cargaHoraria;
    
    @Schema(description = "URL da imagem", example = "https://example.com/curso.jpg")
    private String urlImagem;
    
    @Schema(description = "Tags do curso", example = "java,programação,iniciante")
    private String tags;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    @Schema(description = "Lista de aulas")
    private List<AulaResponse> aulas;
    
    @Schema(description = "Total de aulas", example = "15")
    private Integer totalAulas;
    
    @Schema(description = "Duração total em minutos", example = "2400")
    private BigDecimal duracaoTotal;
    
    @Schema(description = "Média de avaliações", example = "4.5")
    private BigDecimal mediaAvaliacoes;
    
    @Schema(description = "Total de avaliações", example = "150")
    private Integer totalAvaliacoes;
    
    @Schema(description = "Total de estudantes inscritos", example = "500")
    private Integer totalInscritos;
    
    @Schema(description = "Indica se o curso é gratuito", example = "false")
    private Boolean gratuito;
    
    // Construtores
    public CursoResponse() {}
    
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
    
    public List<AulaResponse> getAulas() { return aulas; }
    public void setAulas(List<AulaResponse> aulas) { this.aulas = aulas; }
    
    public Integer getTotalAulas() { return totalAulas; }
    public void setTotalAulas(Integer totalAulas) { this.totalAulas = totalAulas; }
    
    public BigDecimal getDuracaoTotal() { return duracaoTotal; }
    public void setDuracaoTotal(BigDecimal duracaoTotal) { this.duracaoTotal = duracaoTotal; }
    
    public BigDecimal getMediaAvaliacoes() { return mediaAvaliacoes; }
    public void setMediaAvaliacoes(BigDecimal mediaAvaliacoes) { this.mediaAvaliacoes = mediaAvaliacoes; }
    
    public Integer getTotalAvaliacoes() { return totalAvaliacoes; }
    public void setTotalAvaliacoes(Integer totalAvaliacoes) { this.totalAvaliacoes = totalAvaliacoes; }
    
    public Integer getTotalInscritos() { return totalInscritos; }
    public void setTotalInscritos(Integer totalInscritos) { this.totalInscritos = totalInscritos; }
    
    public Boolean getGratuito() { return gratuito; }
    public void setGratuito(Boolean gratuito) { this.gratuito = gratuito; }
}
