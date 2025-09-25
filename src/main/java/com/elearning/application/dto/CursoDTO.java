package com.elearning.application.dto;

import com.elearning.domain.model.NivelDificuldade;
import com.elearning.domain.model.StatusCurso;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para Curso - Demonstra geração automática de DTOs pelo Cursor AI
 */
@Schema(description = "DTO para operações com cursos")
public class CursoDTO {
    
    @Schema(description = "ID único do curso", example = "1")
    private Long id;
    
    @NotBlank(message = "Nome do curso é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Schema(description = "Nome do curso", example = "Java para Iniciantes", required = true)
    private String nome;
    
    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 10, max = 500, message = "Descrição deve ter entre 10 e 500 caracteres")
    @Schema(description = "Descrição detalhada do curso", example = "Aprenda Java do zero ao avançado", required = true)
    private String descricao;
    
    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    @Schema(description = "Preço do curso", example = "99.90", required = true)
    private BigDecimal preco;
    
    @Schema(description = "Status atual do curso", example = "ATIVO")
    private StatusCurso status;
    
    @Schema(description = "Nível de dificuldade do curso", example = "INICIANTE")
    private NivelDificuldade nivel;
    
    @Schema(description = "Carga horária em horas", example = "40")
    private Integer cargaHoraria;
    
    @Schema(description = "URL da imagem do curso", example = "https://example.com/curso.jpg")
    private String urlImagem;
    
    @Schema(description = "Tags do curso separadas por vírgula", example = "java,programação,iniciante")
    private String tags;
    
    @Schema(description = "Data de criação do curso")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    @Schema(description = "Lista de aulas do curso")
    private List<AulaDTO> aulas;
    
    @Schema(description = "Total de aulas no curso", example = "15")
    private Integer totalAulas;
    
    @Schema(description = "Duração total do curso em minutos", example = "2400")
    private BigDecimal duracaoTotal;
    
    @Schema(description = "Média de avaliações do curso", example = "4.5")
    private BigDecimal mediaAvaliacoes;
    
    @Schema(description = "Total de avaliações", example = "150")
    private Integer totalAvaliacoes;
    
    // Construtores
    public CursoDTO() {}
    
    public CursoDTO(String nome, String descricao, BigDecimal preco, NivelDificuldade nivel) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.nivel = nivel;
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
    
    public List<AulaDTO> getAulas() { return aulas; }
    public void setAulas(List<AulaDTO> aulas) { this.aulas = aulas; }
    
    public Integer getTotalAulas() { return totalAulas; }
    public void setTotalAulas(Integer totalAulas) { this.totalAulas = totalAulas; }
    
    public BigDecimal getDuracaoTotal() { return duracaoTotal; }
    public void setDuracaoTotal(BigDecimal duracaoTotal) { this.duracaoTotal = duracaoTotal; }
    
    public BigDecimal getMediaAvaliacoes() { return mediaAvaliacoes; }
    public void setMediaAvaliacoes(BigDecimal mediaAvaliacoes) { this.mediaAvaliacoes = mediaAvaliacoes; }
    
    public Integer getTotalAvaliacoes() { return totalAvaliacoes; }
    public void setTotalAvaliacoes(Integer totalAvaliacoes) { this.totalAvaliacoes = totalAvaliacoes; }
}
