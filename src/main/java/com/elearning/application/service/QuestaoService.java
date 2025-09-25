package com.elearning.application.service;

import com.elearning.application.dto.*;
import com.elearning.application.mapper.AlternativaMapper;
import com.elearning.application.mapper.QuestaoMapper;
import com.elearning.domain.model.Alternativa;
import com.elearning.domain.model.Aula;
import com.elearning.domain.model.Questao;
import com.elearning.infrastructure.repository.AlternativaRepository;
import com.elearning.infrastructure.repository.AulaRepository;
import com.elearning.infrastructure.repository.QuestaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço para operações com Questões
 * Demonstra regras de negócio complexas para sistema de avaliações
 */
@Service
@Transactional
public class QuestaoService {
    
    private final QuestaoRepository questaoRepository;
    private final AlternativaRepository alternativaRepository;
    private final AulaRepository aulaRepository;
    private final QuestaoMapper questaoMapper;
    private final AlternativaMapper alternativaMapper;
    
    @Autowired
    public QuestaoService(QuestaoRepository questaoRepository, 
                         AlternativaRepository alternativaRepository,
                         AulaRepository aulaRepository,
                         QuestaoMapper questaoMapper,
                         AlternativaMapper alternativaMapper) {
        this.questaoRepository = questaoRepository;
        this.alternativaRepository = alternativaRepository;
        this.aulaRepository = aulaRepository;
        this.questaoMapper = questaoMapper;
        this.alternativaMapper = alternativaMapper;
    }
    
    /**
     * Cria uma nova questão
     */
    public QuestaoResponse criarQuestao(QuestaoDTO questaoDTO) {
        // Validar se a aula existe
        Aula aula = aulaRepository.findById(questaoDTO.getAulaId())
                .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada com ID: " + questaoDTO.getAulaId()));
        
        // Validar se já existe questão com mesmo enunciado na aula
        if (questaoRepository.existsByEnunciadoAndAulaId(questaoDTO.getEnunciado(), questaoDTO.getAulaId())) {
            throw new IllegalArgumentException("Já existe uma questão com este enunciado nesta aula");
        }
        
        // Converter DTO para entidade
        Questao questao = questaoMapper.toEntity(questaoDTO);
        questao.setAula(aula);
        
        // Definir ordem automaticamente se não especificada
        if (questao.getOrdem() == null) {
            Integer proximaOrdem = questaoRepository.findMaxOrdemByAulaId(aula.getId())
                    .orElse(0) + 1;
            questao.setOrdem(proximaOrdem);
        }
        
        // Definir pontos padrão se não especificado
        if (questao.getPontos() == null) {
            questao.setPontos(1);
        }
        
        // Salvar questão
        questao = questaoRepository.save(questao);
        
        // Adicionar questão à aula
        aula.adicionarQuestao(questao);
        aulaRepository.save(aula);
        
        return questaoMapper.toResponse(questao);
    }
    
    /**
     * Lista questões de uma aula
     */
    @Transactional(readOnly = true)
    public List<QuestaoResponse> listarQuestoesDaAula(Long aulaId) {
        // Validar se a aula existe
        if (!aulaRepository.existsById(aulaId)) {
            throw new IllegalArgumentException("Aula não encontrada com ID: " + aulaId);
        }
        
        List<Questao> questoes = questaoRepository.findByAulaIdOrderByOrdemAsc(aulaId);
        
        return questoes.stream()
                .map(questaoMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Busca questão por ID
     */
    @Transactional(readOnly = true)
    public QuestaoResponse buscarQuestaoPorId(Long id) {
        Questao questao = questaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Questão não encontrada com ID: " + id));
        
        return questaoMapper.toResponse(questao);
    }
    
    /**
     * Atualiza uma questão
     */
    public QuestaoResponse atualizarQuestao(Long id, QuestaoDTO questaoDTO) {
        Questao questao = questaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Questão não encontrada com ID: " + id));
        
        // Validar se a aula existe (se foi alterada)
        if (!questaoDTO.getAulaId().equals(questao.getAula().getId())) {
            Aula aula = aulaRepository.findById(questaoDTO.getAulaId())
                    .orElseThrow(() -> new IllegalArgumentException("Aula não encontrada com ID: " + questaoDTO.getAulaId()));
            questao.setAula(aula);
        }
        
        // Validar enunciado único na aula
        if (!questao.getEnunciado().equals(questaoDTO.getEnunciado()) && 
            questaoRepository.existsByEnunciadoAndAulaId(questaoDTO.getEnunciado(), questaoDTO.getAulaId())) {
            throw new IllegalArgumentException("Já existe uma questão com este enunciado nesta aula");
        }
        
        // Atualizar entidade
        questaoMapper.updateFromDTO(questaoDTO, questao);
        
        questao = questaoRepository.save(questao);
        
        return questaoMapper.toResponse(questao);
    }
    
    /**
     * Remove uma questão
     */
    public void removerQuestao(Long id) {
        Questao questao = questaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Questão não encontrada com ID: " + id));
        
        // Regra de negócio: não permitir remoção de questão com respostas
        if (!questao.getRespostas().isEmpty()) {
            throw new IllegalStateException("Não é possível remover questão com respostas de estudantes");
        }
        
        // Remover questão da aula
        Aula aula = questao.getAula();
        aula.removerQuestao(questao);
        aulaRepository.save(aula);
        
        // Remover questão
        questaoRepository.delete(questao);
    }
    
    /**
     * Cria uma nova alternativa para uma questão
     */
    public AlternativaResponse criarAlternativa(Long questaoId, AlternativaDTO alternativaDTO) {
        // Validar se a questão existe
        Questao questao = questaoRepository.findById(questaoId)
                .orElseThrow(() -> new IllegalArgumentException("Questão não encontrada com ID: " + questaoId));
        
        // Validar se é questão de múltipla escolha
        if (!questao.isMultiplaEscolha()) {
            throw new IllegalStateException("Alternativas só podem ser adicionadas a questões de múltipla escolha");
        }
        
        // Converter DTO para entidade
        Alternativa alternativa = alternativaMapper.toEntity(alternativaDTO);
        alternativa.setQuestao(questao);
        
        // Definir ordem automaticamente se não especificada
        if (alternativa.getOrdem() == null) {
            Integer proximaOrdem = alternativaRepository.findMaxOrdemByQuestaoId(questaoId)
                    .orElse(0) + 1;
            alternativa.setOrdem(proximaOrdem);
        }
        
        // Salvar alternativa
        alternativa = alternativaRepository.save(alternativa);
        
        // Adicionar alternativa à questão
        questao.adicionarAlternativa(alternativa);
        questaoRepository.save(questao);
        
        return alternativaMapper.toResponse(alternativa);
    }
    
    /**
     * Lista alternativas de uma questão
     */
    @Transactional(readOnly = true)
    public List<AlternativaResponse> listarAlternativas(Long questaoId) {
        // Validar se a questão existe
        if (!questaoRepository.existsById(questaoId)) {
            throw new IllegalArgumentException("Questão não encontrada com ID: " + questaoId);
        }
        
        List<Alternativa> alternativas = alternativaRepository.findByQuestaoIdOrderByOrdemAsc(questaoId);
        
        return alternativas.stream()
                .map(alternativaMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Atualiza uma alternativa
     */
    public AlternativaResponse atualizarAlternativa(Long id, AlternativaDTO alternativaDTO) {
        Alternativa alternativa = alternativaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Alternativa não encontrada com ID: " + id));
        
        // Atualizar entidade
        alternativaMapper.updateFromDTO(alternativaDTO, alternativa);
        
        alternativa = alternativaRepository.save(alternativa);
        
        return alternativaMapper.toResponse(alternativa);
    }
    
    /**
     * Remove uma alternativa
     */
    public void removerAlternativa(Long id) {
        Alternativa alternativa = alternativaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Alternativa não encontrada com ID: " + id));
        
        // Regra de negócio: não permitir remoção da última alternativa
        long totalAlternativas = alternativaRepository.countByQuestaoId(alternativa.getQuestao().getId());
        if (totalAlternativas <= 1) {
            throw new IllegalStateException("Não é possível remover a última alternativa da questão");
        }
        
        // Regra de negócio: não permitir remoção de alternativa correta se for a única
        if (alternativa.isCorreta()) {
            long alternativasCorretas = alternativaRepository.countAlternativasCorretas(alternativa.getQuestao().getId());
            if (alternativasCorretas <= 1) {
                throw new IllegalStateException("Não é possível remover a única alternativa correta");
            }
        }
        
        // Remover alternativa da questão
        Questao questao = alternativa.getQuestao();
        questao.removerAlternativa(alternativa);
        questaoRepository.save(questao);
        
        // Remover alternativa
        alternativaRepository.delete(alternativa);
    }
}
