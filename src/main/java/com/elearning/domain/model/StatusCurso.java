package com.elearning.domain.model;

/**
 * Enum para status dos cursos
 * Demonstra como o Cursor AI pode gerar enums com descrições automáticas
 */
public enum StatusCurso {
    ATIVO("Ativo"),
    INATIVO("Inativo"),
    EM_ANDAMENTO("Em Andamento"),
    CONCLUIDO("Concluído"),
    SUSPENSO("Suspenso");
    
    private final String descricao;
    
    StatusCurso(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
