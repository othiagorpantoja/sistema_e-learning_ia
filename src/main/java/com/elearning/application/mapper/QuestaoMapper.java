package com.elearning.application.mapper;

import com.elearning.application.dto.*;
import com.elearning.domain.model.Questao;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * Mapper para Questão - Demonstra mappers com relacionamentos complexos
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface QuestaoMapper {
    
    /**
     * Converte Questao para QuestaoDTO
     */
    @Mapping(target = "aulaId", source = "aula.id")
    QuestaoDTO toDTO(Questao questao);
    
    /**
     * Converte QuestaoDTO para Questao
     */
    @Mapping(target = "aula", ignore = true)
    @Mapping(target = "alternativas", ignore = true)
    @Mapping(target = "respostas", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    Questao toEntity(QuestaoDTO questaoDTO);
    
    /**
     * Converte Questao para QuestaoResponse
     */
    @Mapping(target = "aulaId", source = "aula.id")
    QuestaoResponse toResponse(Questao questao);
    
    /**
     * Atualiza Questao existente com dados do DTO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "aula", ignore = true)
    @Mapping(target = "alternativas", ignore = true)
    @Mapping(target = "respostas", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    void updateFromDTO(QuestaoDTO questaoDTO, @MappingTarget Questao questao);
    
    /**
     * Converte lista de Questoes para lista de QuestaoDTOs
     */
    List<QuestaoDTO> toDTOList(List<Questao> questoes);
    
    /**
     * Converte lista de Questoes para lista de QuestaoResponses
     */
    List<QuestaoResponse> toResponseList(List<Questao> questoes);
}
