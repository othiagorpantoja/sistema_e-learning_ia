package com.elearning.application.dto;

import com.elearning.domain.model.NivelDificuldade;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO para criação de cursos - Demonstra validações automáticas do Cursor AI
 */
@Schema(description = "Request para criação de um novo curso")
public class CriarCursoRequest {
    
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
    
    @NotNull(message = "Nível é obrigatório")
    @Schema(description = "Nível de dificuldade do curso", example = "INICIANTE", required = true)
    private NivelDificuldade nivel;
    
    @Schema(description = "Carga horária em horas", example = "40")
    private Integer cargaHoraria;
    
    @Schema(description = "URL da imagem do curso", example = "https://example.com/curso.jpg")
    private String urlImagem;
    
    @Schema(description = "Tags do curso separadas por vírgula", example = "java,programação,iniciante")
    private String tags;
    
    // Construtores
    public CriarCursoRequest() {}
    
    public CriarCursoRequest(String nome, String descricao, BigDecimal preco, NivelDificuldade nivel) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.nivel = nivel;
    }
    
    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    
    public NivelDificuldade getNivel() { return nivel; }
    public void setNivel(NivelDificuldade nivel) { this.nivel = nivel; }
    
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    
    public String getUrlImagem() { return urlImagem; }
    public void setUrlImagem(String urlImagem) { this.urlImagem = urlImagem; }
    
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
}
