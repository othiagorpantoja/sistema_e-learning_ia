package com.elearning.application.mapper;

import com.elearning.application.dto.*;
import com.elearning.domain.model.Aula;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * Mapper para Aula - Demonstra mappers aninhados e relacionamentos complexos
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AulaMapper {
    
    /**
     * Converte Aula para AulaDTO
     */
    @Mapping(target = "cursoId", source = "curso.id")
    @Mapping(target = "totalQuestoes", expression = "java(aula.getQuestoes() != null ? aula.getQuestoes().size() : 0)")
    AulaDTO toDTO(Aula aula);
    
    /**
     * Converte AulaDTO para Aula
     */
    @Mapping(target = "curso", ignore = true)
    @Mapping(target = "progressos", ignore = true)
    @Mapping(target = "questoes", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    Aula toEntity(AulaDTO aulaDTO);
    
    /**
     * Converte Aula para AulaResponse
     */
    @Mapping(target = "cursoId", source = "curso.id")
    @Mapping(target = "totalQuestoes", expression = "java(aula.getQuestoes() != null ? aula.getQuestoes().size() : 0)")
    AulaResponse toResponse(Aula aula);
    
    /**
     * Atualiza Aula existente com dados do DTO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "curso", ignore = true)
    @Mapping(target = "progressos", ignore = true)
    @Mapping(target = "questoes", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    void updateFromDTO(AulaDTO aulaDTO, @MappingTarget Aula aula);
    
    /**
     * Converte lista de Aulas para lista de AulaDTOs
     */
    List<AulaDTO> toDTOList(List<Aula> aulas);
    
    /**
     * Converte lista de Aulas para lista de AulaResponses
     */
    List<AulaResponse> toResponseList(List<Aula> aulas);
}
