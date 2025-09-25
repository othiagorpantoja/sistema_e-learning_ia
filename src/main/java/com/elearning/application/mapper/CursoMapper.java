package com.elearning.application.mapper;

import com.elearning.application.dto.*;
import com.elearning.domain.model.Curso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * Mapper para Curso - Demonstra geração automática de mappers pelo Cursor AI
 * O MapStruct gera automaticamente a implementação deste mapper
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CursoMapper {
    
    /**
     * Converte Curso para CursoDTO
     */
    @Mapping(target = "totalAulas", expression = "java(curso.getAulas() != null ? curso.getAulas().size() : 0)")
    @Mapping(target = "duracaoTotal", expression = "java(curso.calcularDuracaoTotal())")
    @Mapping(target = "mediaAvaliacoes", ignore = true) // Será calculado no serviço
    @Mapping(target = "totalAvaliacoes", ignore = true) // Será calculado no serviço
    CursoDTO toDTO(Curso curso);
    
    /**
     * Converte CursoDTO para Curso
     */
    @Mapping(target = "aulas", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    @Mapping(target = "avaliacoes", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    Curso toEntity(CursoDTO cursoDTO);
    
    /**
     * Converte Curso para CursoResponse
     */
    @Mapping(target = "totalAulas", expression = "java(curso.getAulas() != null ? curso.getAulas().size() : 0)")
    @Mapping(target = "duracaoTotal", expression = "java(curso.calcularDuracaoTotal())")
    @Mapping(target = "gratuito", expression = "java(curso.isGratuito())")
    @Mapping(target = "mediaAvaliacoes", ignore = true) // Será calculado no serviço
    @Mapping(target = "totalAvaliacoes", ignore = true) // Será calculado no serviço
    @Mapping(target = "totalInscritos", ignore = true) // Será calculado no serviço
    CursoResponse toResponse(Curso curso);
    
    /**
     * Converte CriarCursoRequest para Curso
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ATIVO")
    @Mapping(target = "aulas", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    @Mapping(target = "avaliacoes", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    Curso toEntity(CriarCursoRequest request);
    
    /**
     * Atualiza Curso existente com dados do DTO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "aulas", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    @Mapping(target = "avaliacoes", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    void updateFromDTO(CursoDTO cursoDTO, @MappingTarget Curso curso);
    
    /**
     * Converte lista de Cursos para lista de CursoDTOs
     */
    List<CursoDTO> toDTOList(List<Curso> cursos);
    
    /**
     * Converte lista de Cursos para lista de CursoResponses
     */
    List<CursoResponse> toResponseList(List<Curso> cursos);
}
