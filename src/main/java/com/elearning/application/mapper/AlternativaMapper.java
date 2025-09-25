package com.elearning.application.mapper;

import com.elearning.application.dto.*;
import com.elearning.domain.model.Alternativa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * Mapper para Alternativa - Demonstra mappers simples e diretos
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AlternativaMapper {
    
    /**
     * Converte Alternativa para AlternativaDTO
     */
    @Mapping(target = "questaoId", source = "questao.id")
    AlternativaDTO toDTO(Alternativa alternativa);
    
    /**
     * Converte AlternativaDTO para Alternativa
     */
    @Mapping(target = "questao", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    Alternativa toEntity(AlternativaDTO alternativaDTO);
    
    /**
     * Converte Alternativa para AlternativaResponse
     */
    @Mapping(target = "questaoId", source = "questao.id")
    AlternativaResponse toResponse(Alternativa alternativa);
    
    /**
     * Atualiza Alternativa existente com dados do DTO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "questao", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    void updateFromDTO(AlternativaDTO alternativaDTO, @MappingTarget Alternativa alternativa);
    
    /**
     * Converte lista de Alternativas para lista de AlternativaDTOs
     */
    List<AlternativaDTO> toDTOList(List<Alternativa> alternativas);
    
    /**
     * Converte lista de Alternativas para lista de AlternativaResponses
     */
    List<AlternativaResponse> toResponseList(List<Alternativa> alternativas);
}
