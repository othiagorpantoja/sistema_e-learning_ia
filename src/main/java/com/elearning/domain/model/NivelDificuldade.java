package com.elearning.domain.model;

/**
 * Enum para níveis de dificuldade dos cursos
 */
public enum NivelDificuldade {
    INICIANTE("Iniciante"),
    INTERMEDIARIO("Intermediário"),
    AVANCADO("Avançado"),
    EXPERT("Expert");
    
    private final String descricao;
    
    NivelDificuldade(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
