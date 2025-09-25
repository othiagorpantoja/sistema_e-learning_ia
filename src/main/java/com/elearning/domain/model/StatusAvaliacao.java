package com.elearning.domain.model;

/**
 * Enum para status das avaliações
 */
public enum StatusAvaliacao {
    ATIVA("Ativa"),
    MODERADA("Moderada"),
    REMOVIDA("Removida");
    
    private final String descricao;
    
    StatusAvaliacao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
