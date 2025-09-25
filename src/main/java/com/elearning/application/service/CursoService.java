package com.elearning.application.service;

import com.elearning.application.dto.*;
import com.elearning.application.mapper.CursoMapper;
import com.elearning.domain.model.Curso;
import com.elearning.domain.model.NivelDificuldade;
import com.elearning.domain.model.StatusCurso;
import com.elearning.infrastructure.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço para operações com Cursos
 * Demonstra regras de negócio complexas geradas automaticamente pelo Cursor AI
 */
@Service
@Transactional
public class CursoService {
    
    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;
    
    @Autowired
    public CursoService(CursoRepository cursoRepository, CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }
    
    /**
     * Cria um novo curso
     * O Cursor AI sugere automaticamente validações e regras de negócio
     */
    public CursoResponse criarCurso(CriarCursoRequest request) {
        // Validação de negócio: verificar se já existe curso com mesmo nome
        if (cursoRepository.existsByNome(request.getNome())) {
            throw new IllegalArgumentException("Já existe um curso com este nome");
        }
        
        // Converter request para entidade
        Curso curso = cursoMapper.toEntity(request);
        
        // Regras de negócio automáticas sugeridas pelo Cursor AI
        if (curso.getPreco() == null || curso.getPreco().compareTo(BigDecimal.ZERO) == 0) {
            curso.setPreco(BigDecimal.ZERO); // Garantir que cursos gratuitos tenham preço 0
        }
        
        // Salvar no banco
        curso = cursoRepository.save(curso);
        
        // Converter para response
        CursoResponse response = cursoMapper.toResponse(curso);
        
        // Calcular estatísticas
        calcularEstatisticasCurso(response, curso);
        
        return response;
    }
    
    /**
     * Lista cursos com filtros e paginação
     */
    @Transactional(readOnly = true)
    public Page<CursoResponse> listarCursos(Pageable pageable, String nome, String nivel, String status) {
        NivelDificuldade nivelEnum = null;
        StatusCurso statusEnum = null;
        
        // Converter strings para enums
        if (nivel != null && !nivel.trim().isEmpty()) {
            try {
                nivelEnum = NivelDificuldade.valueOf(nivel.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Nível inválido: " + nivel);
            }
        }
        
        if (status != null && !status.trim().isEmpty()) {
            try {
                statusEnum = StatusCurso.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Status inválido: " + status);
            }
        }
        
        Page<Curso> cursos = cursoRepository.findCursosComFiltros(nome, nivelEnum, statusEnum, pageable);
        
        return cursos.map(curso -> {
            CursoResponse response = cursoMapper.toResponse(curso);
            calcularEstatisticasCurso(response, curso);
            return response;
        });
    }
    
    /**
     * Busca curso por ID
     */
    @Transactional(readOnly = true)
    public CursoResponse buscarCursoPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + id));
        
        CursoResponse response = cursoMapper.toResponse(curso);
        calcularEstatisticasCurso(response, curso);
        
        return response;
    }
    
    /**
     * Atualiza um curso existente
     */
    public CursoResponse atualizarCurso(Long id, CursoDTO cursoDTO) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + id));
        
        // Validação: verificar se nome já existe em outro curso
        if (!curso.getNome().equals(cursoDTO.getNome()) && 
            cursoRepository.existsByNome(cursoDTO.getNome())) {
            throw new IllegalArgumentException("Já existe um curso com este nome");
        }
        
        // Atualizar entidade
        cursoMapper.updateFromDTO(cursoDTO, curso);
        
        // Regras de negócio
        if (curso.getPreco() == null || curso.getPreco().compareTo(BigDecimal.ZERO) == 0) {
            curso.setPreco(BigDecimal.ZERO);
        }
        
        curso = cursoRepository.save(curso);
        
        CursoResponse response = cursoMapper.toResponse(curso);
        calcularEstatisticasCurso(response, curso);
        
        return response;
    }
    
    /**
     * Remove um curso
     */
    public void removerCurso(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + id));
        
        // Regra de negócio: não permitir remoção de curso com inscrições ativas
        if (!curso.getInscricoes().isEmpty()) {
            throw new IllegalStateException("Não é possível remover curso com inscrições ativas");
        }
        
        cursoRepository.delete(curso);
    }
    
    /**
     * Lista cursos mais populares
     */
    @Transactional(readOnly = true)
    public List<CursoResponse> listarCursosPopulares(int limite) {
        Pageable pageable = Pageable.ofSize(limite);
        List<Curso> cursos = cursoRepository.findCursosPopulares(pageable);
        
        return cursos.stream()
                .map(curso -> {
                    CursoResponse response = cursoMapper.toResponse(curso);
                    calcularEstatisticasCurso(response, curso);
                    return response;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Lista cursos gratuitos
     */
    @Transactional(readOnly = true)
    public List<CursoResponse> listarCursosGratuitos() {
        List<Curso> cursos = cursoRepository.findCursosGratuitos();
        
        return cursos.stream()
                .map(curso -> {
                    CursoResponse response = cursoMapper.toResponse(curso);
                    calcularEstatisticasCurso(response, curso);
                    return response;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Busca cursos por termo
     */
    @Transactional(readOnly = true)
    public List<CursoResponse> buscarCursos(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            throw new IllegalArgumentException("Termo de busca não pode ser vazio");
        }
        
        List<Curso> cursos = cursoRepository.buscarCursosPorTermo(termo.trim());
        
        return cursos.stream()
                .map(curso -> {
                    CursoResponse response = cursoMapper.toResponse(curso);
                    calcularEstatisticasCurso(response, curso);
                    return response;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Calcula estatísticas do curso
     * Demonstra lógica de negócio complexa gerada automaticamente
     */
    private void calcularEstatisticasCurso(CursoResponse response, Curso curso) {
        // Total de aulas
        response.setTotalAulas(curso.getAulas() != null ? curso.getAulas().size() : 0);
        
        // Duração total
        response.setDuracaoTotal(curso.calcularDuracaoTotal());
        
        // Total de inscritos
        response.setTotalInscritos(curso.getInscricoes() != null ? curso.getInscricoes().size() : 0);
        
        // Média de avaliações
        if (curso.getAvaliacoes() != null && !curso.getAvaliacoes().isEmpty()) {
            double media = curso.getAvaliacoes().stream()
                    .mapToInt(avaliacao -> avaliacao.getNota())
                    .average()
                    .orElse(0.0);
            response.setMediaAvaliacoes(BigDecimal.valueOf(media));
            response.setTotalAvaliacoes(curso.getAvaliacoes().size());
        } else {
            response.setMediaAvaliacoes(BigDecimal.ZERO);
            response.setTotalAvaliacoes(0);
        }
        
        // Verificar se é gratuito
        response.setGratuito(curso.isGratuito());
    }
}
