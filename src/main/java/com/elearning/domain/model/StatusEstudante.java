package com.elearning.domain.model;

/**
 * Enum para status dos estudantes
 */
public enum StatusEstudante {
    ATIVO("Ativo"),
    INATIVO("Inativo"),
    SUSPENSO("Suspenso"),
    BLOQUEADO("Bloqueado");
    
    private final String descricao;
    
    StatusEstudante(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
