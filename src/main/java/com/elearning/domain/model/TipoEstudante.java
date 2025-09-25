package com.elearning.domain.model;

/**
 * Enum para tipos de estudantes
 */
public enum TipoEstudante {
    COMUM("Comum"),
    PREMIUM("Premium"),
    VIP("VIP");
    
    private final String descricao;
    
    TipoEstudante(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
