package com.elearning.domain.model;

/**
 * Enum para tipos de aula
 */
public enum TipoAula {
    VIDEO("Vídeo"),
    TEXTO("Texto"),
    AUDIO("Áudio"),
    INTERATIVA("Interativa"),
    QUIZ("Quiz"),
    EXERCICIO("Exercício");
    
    private final String descricao;
    
    TipoAula(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
