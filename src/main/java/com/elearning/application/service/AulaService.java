package com.elearning.application.service;

import com.elearning.application.dto.*;
import com.elearning.application.mapper.AulaMapper;
import com.elearning.domain.model.Aula;
import com.elearning.domain.model.Curso;
import com.elearning.infrastructure.repository.AulaRepository;
import com.elearning.infrastructure.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço para operações com Aulas
 * Demonstra regras de negócio complexas e relacionamentos
 */
@Service
@Transactional
public class AulaService {
    
    private final AulaRepository aulaRepository;
    private final CursoRepository cursoRepository;
    private final AulaMapper aulaMapper;
    
    @Autowired
    public AulaService(AulaRepository aulaRepository, CursoRepository cursoRepository, AulaMapper aulaMapper) {
        this.aulaRepository = aulaRepository;
        this.cursoRepository = cursoRepository;
        this.aulaMapper = aulaMapper;
    }
    
    /**
     * Cria uma nova aula
     */
    public AulaResponse criarAula(AulaDTO aulaDTO) {
        // Validar se o curso existe
        Curso curso = cursoRepository.findById(aulaDTO.getCursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + aulaDTO.getCursoId()));
        
        // Validar se já existe aula com mesmo título no curso
        if (aulaRepository.existsByTituloAndCursoId(aulaDTO.getTitulo(), aulaDTO.getCursoId())) {
            throw new IllegalArgumentException("Já existe uma aula com este título neste curso");
        }
        
        // Converter DTO para entidade
        Aula aula = aulaMapper.toEntity(aulaDTO);
        aula.setCurso(curso);
        
        // Definir ordem automaticamente se não especificada
        if (aula.getOrdem() == null) {
            Integer proximaOrdem = aulaRepository.findMaxOrdemByCursoId(curso.getId())
                    .orElse(0) + 1;
            aula.setOrdem(proximaOrdem);
        }
        
        // Salvar aula
        aula = aulaRepository.save(aula);
        
        // Adicionar aula ao curso
        curso.adicionarAula(aula);
        cursoRepository.save(curso);
        
        return aulaMapper.toResponse(aula);
    }
    
    /**
     * Lista aulas de um curso
     */
    @Transactional(readOnly = true)
    public List<AulaResponse> listarAulasDoCurso(Long cursoId) {
        // Validar se o curso existe
        if (!cursoRepository.existsById(cursoId)) {
            throw new IllegalArgumentException("Curso não encontrado com ID: " + cursoId);
        }
        
        List<Aula> aulas = aulaRepository.findByCursoIdOrderByOrdemAsc(cursoId);
        
        return aulas.stream()
                .map(aulaMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Busca aula por ID
     */
    @Transactional(readOnly = true)
    public AulaResponse buscarAulaPorId(Long id) {
        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada com ID: " + id));
        
        return aulaMapper.toResponse(aula);
    }
    
    /**
     * Atualiza uma aula
     */
    public AulaResponse atualizarAula(Long id, AulaDTO aulaDTO) {
        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada com ID: " + id));
        
        // Validar se o curso existe (se foi alterado)
        if (!aulaDTO.getCursoId().equals(aula.getCurso().getId())) {
            cursoRepository.findById(aulaDTO.getCursoId())
                    .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + aulaDTO.getCursoId()));
        }
        
        // Validar título único no curso
        if (!aula.getTitulo().equals(aulaDTO.getTitulo()) && 
            aulaRepository.existsByTituloAndCursoId(aulaDTO.getTitulo(), aulaDTO.getCursoId())) {
            throw new IllegalArgumentException("Já existe uma aula com este título neste curso");
        }
        
        // Atualizar entidade
        aulaMapper.updateFromDTO(aulaDTO, aula);
        
        aula = aulaRepository.save(aula);
        
        return aulaMapper.toResponse(aula);
    }
    
    /**
     * Remove uma aula
     */
    public void removerAula(Long id) {
        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada com ID: " + id));
        
        // Regra de negócio: não permitir remoção de aula com progressos
        if (!aula.getProgressos().isEmpty()) {
            throw new IllegalStateException("Não é possível remover aula com progressos de estudantes");
        }
        
        // Remover aula do curso
        Curso curso = aula.getCurso();
        curso.removerAula(aula);
        cursoRepository.save(curso);
        
        // Remover aula
        aulaRepository.delete(aula);
    }
    
    /**
     * Lista aulas gratuitas
     */
    @Transactional(readOnly = true)
    public List<AulaResponse> listarAulasGratuitas() {
        List<Aula> aulas = aulaRepository.findByGratuitaTrue();
        
        return aulas.stream()
                .map(aulaMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Reordena aulas de um curso
     */
    public void reordenarAulas(Long cursoId, List<Long> idsAulas) {
        // Validar se o curso existe
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado com ID: " + cursoId));
        
        // Validar se todas as aulas pertencem ao curso
        List<Aula> aulas = aulaRepository.findByCursoIdOrderByOrdemAsc(cursoId);
        if (aulas.size() != idsAulas.size()) {
            throw new IllegalArgumentException("Número de aulas não confere");
        }
        
        // Reordenar aulas
        for (int i = 0; i < idsAulas.size(); i++) {
            Long aulaId = idsAulas.get(i);
            Aula aula = aulas.stream()
                    .filter(a -> a.getId().equals(aulaId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada: " + aulaId));
            
            aula.setOrdem(i + 1);
            aulaRepository.save(aula);
        }
    }
}
