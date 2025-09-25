package com.elearning.application.service;

import com.elearning.application.dto.*;
import com.elearning.domain.model.*;
import com.elearning.infrastructure.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço para sistema de avaliações
 * Demonstra regras complexas de avaliação e relatórios automáticos
 */
@Service
@Transactional
public class AvaliacaoService {
    
    private final AvaliacaoRepository avaliacaoRepository;
    private final CursoRepository cursoRepository;
    private final EstudanteRepository estudanteRepository;
    private final RespostaQuestaoRepository respostaQuestaoRepository;
    private final ProgressoAulaRepository progressoAulaRepository;
    
    @Autowired
    public AvaliacaoService(AvaliacaoRepository avaliacaoRepository,
                           CursoRepository cursoRepository,
                           EstudanteRepository estudanteRepository,
                           RespostaQuestaoRepository respostaQuestaoRepository,
                           ProgressoAulaRepository progressoAulaRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.cursoRepository = cursoRepository;
        this.estudanteRepository = estudanteRepository;
        this.respostaQuestaoRepository = respostaQuestaoRepository;
        this.progressoAulaRepository = progressoAulaRepository;
    }
    
    /**
     * Cria uma nova avaliação de curso
     */
    public AvaliacaoResponse criarAvaliacao(CriarAvaliacaoRequest request) {
        // Validar se o curso existe
        Curso curso = cursoRepository.findById(request.getCursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));
        
        // Validar se o estudante existe
        Estudante estudante = estudanteRepository.findById(request.getEstudanteId())
                .orElseThrow(() -> new IllegalArgumentException("Estudante não encontrado"));
        
        // Validar se o estudante está inscrito no curso
        boolean inscrito = curso.getInscricoes().stream()
                .anyMatch(inscricao -> inscricao.getEstudante().getId().equals(estudante.getId()) 
                        && inscricao.isAtiva());
        
        if (!inscrito) {
            throw new IllegalStateException("Estudante não está inscrito no curso");
        }
        
        // Validar se já existe avaliação do estudante para o curso
        boolean jaAvaliou = avaliacaoRepository.existsByEstudanteIdAndCursoId(estudante.getId(), curso.getId());
        if (jaAvaliou) {
            throw new IllegalStateException("Estudante já avaliou este curso");
        }
        
        // Criar avaliação
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setEstudante(estudante);
        avaliacao.setCurso(curso);
        avaliacao.setNota(request.getNota());
        avaliacao.setComentario(request.getComentario());
        avaliacao.setRecomenda(request.getRecomenda());
        avaliacao.setStatus(StatusAvaliacao.ATIVA);
        
        avaliacao = avaliacaoRepository.save(avaliacao);
        
        // Adicionar pontos ao estudante
        estudante.adicionarPontos(10); // 10 pontos por avaliar
        estudanteRepository.save(estudante);
        
        return new AvaliacaoResponse(avaliacao);
    }
    
    /**
     * Lista avaliações de um curso
     */
    @Transactional(readOnly = true)
    public List<AvaliacaoResponse> listarAvaliacoesDoCurso(Long cursoId) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.findByCursoIdAndStatusOrderByDataCriacaoDesc(cursoId, StatusAvaliacao.ATIVA);
        
        return avaliacoes.stream()
                .map(AvaliacaoResponse::new)
                .collect(Collectors.toList());
    }
    
    /**
     * Calcula estatísticas de avaliações de um curso
     */
    @Transactional(readOnly = true)
    public EstatisticasAvaliacaoResponse calcularEstatisticasCurso(Long cursoId) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.findByCursoIdAndStatusOrderByDataCriacaoDesc(cursoId, StatusAvaliacao.ATIVA);
        
        if (avaliacoes.isEmpty()) {
            return new EstatisticasAvaliacaoResponse(0, BigDecimal.ZERO, 0L, 0L, 0L, 0L, 0L);
        }
        
        // Calcular média
        double media = avaliacoes.stream()
                .mapToInt(Avaliacao::getNota)
                .average()
                .orElse(0.0);
        
        // Contar por nota
        long nota5 = avaliacoes.stream().filter(a -> a.getNota() == 5).count();
        long nota4 = avaliacoes.stream().filter(a -> a.getNota() == 4).count();
        long nota3 = avaliacoes.stream().filter(a -> a.getNota() == 3).count();
        long nota2 = avaliacoes.stream().filter(a -> a.getNota() == 2).count();
        long nota1 = avaliacoes.stream().filter(a -> a.getNota() == 1).count();
        
        // Contar recomendações
        long recomenda = avaliacoes.stream()
                .filter(a -> Boolean.TRUE.equals(a.getRecomenda()))
                .count();
        
        return new EstatisticasAvaliacaoResponse(
                avaliacoes.size(),
                BigDecimal.valueOf(media).setScale(1, RoundingMode.HALF_UP),
                nota5, nota4, nota3, nota2, nota1,
                recomenda
        );
    }
    
    /**
     * Gera relatório de progresso do estudante
     */
    @Transactional(readOnly = true)
    public RelatorioProgressoResponse gerarRelatorioProgresso(Long estudanteId, Long cursoId) {
        Estudante estudante = estudanteRepository.findById(estudanteId)
                .orElseThrow(() -> new IllegalArgumentException("Estudante não encontrado"));
        
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));
        
        // Buscar progressos do estudante no curso
        List<ProgressoAula> progressos = progressoAulaRepository.findByEstudanteIdAndAulaCursoId(estudanteId, cursoId);
        
        // Calcular estatísticas
        int totalAulas = curso.getAulas().size();
        int aulasIniciadas = progressos.size();
        int aulasConcluidas = (int) progressos.stream().filter(ProgressoAula::isConcluida).count();
        
        // Calcular tempo total assistido
        BigDecimal tempoTotal = progressos.stream()
                .map(ProgressoAula::getTempoAssistido)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        // Calcular percentual de conclusão
        BigDecimal percentualConclusao = totalAulas > 0 ? 
                BigDecimal.valueOf(aulasConcluidas * 100.0 / totalAulas).setScale(1, RoundingMode.HALF_UP) :
                BigDecimal.ZERO;
        
        // Buscar respostas às questões
        List<RespostaQuestao> respostas = respostaQuestaoRepository.findByEstudanteIdAndQuestaoAulaCursoId(estudanteId, cursoId);
        
        int totalQuestoes = respostas.size();
        int questoesCorretas = (int) respostas.stream().filter(RespostaQuestao::isCorreta).count();
        int pontosObtidos = respostas.stream().mapToInt(RespostaQuestao::getPontosObtidos).sum();
        
        return new RelatorioProgressoResponse(
                estudante.getNome(),
                curso.getNome(),
                totalAulas,
                aulasIniciadas,
                aulasConcluidas,
                percentualConclusao,
                tempoTotal,
                totalQuestoes,
                questoesCorretas,
                pontosObtidos
        );
    }
    
    /**
     * Gera relatório geral do sistema
     */
    @Transactional(readOnly = true)
    public RelatorioGeralResponse gerarRelatorioGeral() {
        // Estatísticas de cursos
        long totalCursos = cursoRepository.count();
        long cursosAtivos = cursoRepository.countByStatus(StatusCurso.ATIVO);
        long cursosGratuitos = cursoRepository.findCursosGratuitos().size();
        
        // Estatísticas de estudantes
        long totalEstudantes = estudanteRepository.count();
        long estudantesAtivos = estudanteRepository.countByStatus(StatusEstudante.ATIVO);
        
        // Estatísticas de avaliações
        long totalAvaliacoes = avaliacaoRepository.count();
        double mediaGeral = avaliacaoRepository.findAll().stream()
                .mapToInt(Avaliacao::getNota)
                .average()
                .orElse(0.0);
        
        // Cursos mais populares
        List<Curso> cursosPopulares = cursoRepository.findCursosPopulares(org.springframework.data.domain.Pageable.ofSize(5));
        
        return new RelatorioGeralResponse(
                totalCursos, cursosAtivos, cursosGratuitos,
                totalEstudantes, estudantesAtivos,
                totalAvaliacoes, BigDecimal.valueOf(mediaGeral).setScale(1, RoundingMode.HALF_UP),
                cursosPopulares.stream().map(Curso::getNome).collect(Collectors.toList())
        );
    }
}
