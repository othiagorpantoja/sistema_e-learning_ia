package com.elearning.application.mapper;

import com.elearning.application.dto.AlternativaDTO;
import com.elearning.application.dto.AlternativaResponse;
import com.elearning.application.dto.AulaDTO;
import com.elearning.application.dto.AulaResponse;
import com.elearning.application.dto.CriarCursoRequest;
import com.elearning.application.dto.CursoDTO;
import com.elearning.application.dto.CursoResponse;
import com.elearning.application.dto.QuestaoDTO;
import com.elearning.application.dto.QuestaoResponse;
import com.elearning.domain.model.Alternativa;
import com.elearning.domain.model.Aula;
import com.elearning.domain.model.Curso;
import com.elearning.domain.model.Questao;
import com.elearning.domain.model.StatusCurso;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-25T00:07:07-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class CursoMapperImpl implements CursoMapper {

    @Override
    public CursoDTO toDTO(Curso curso) {
        if ( curso == null ) {
            return null;
        }

        CursoDTO cursoDTO = new CursoDTO();

        cursoDTO.setId( curso.getId() );
        cursoDTO.setNome( curso.getNome() );
        cursoDTO.setDescricao( curso.getDescricao() );
        cursoDTO.setPreco( curso.getPreco() );
        cursoDTO.setStatus( curso.getStatus() );
        cursoDTO.setNivel( curso.getNivel() );
        cursoDTO.setCargaHoraria( curso.getCargaHoraria() );
        cursoDTO.setUrlImagem( curso.getUrlImagem() );
        cursoDTO.setTags( curso.getTags() );
        cursoDTO.setDataCriacao( curso.getDataCriacao() );
        cursoDTO.setDataAtualizacao( curso.getDataAtualizacao() );
        cursoDTO.setAulas( aulaListToAulaDTOList( curso.getAulas() ) );

        cursoDTO.setTotalAulas( curso.getAulas() != null ? curso.getAulas().size() : 0 );
        cursoDTO.setDuracaoTotal( curso.calcularDuracaoTotal() );

        return cursoDTO;
    }

    @Override
    public Curso toEntity(CursoDTO cursoDTO) {
        if ( cursoDTO == null ) {
            return null;
        }

        Curso curso = new Curso();

        curso.setId( cursoDTO.getId() );
        curso.setNome( cursoDTO.getNome() );
        curso.setDescricao( cursoDTO.getDescricao() );
        curso.setPreco( cursoDTO.getPreco() );
        curso.setStatus( cursoDTO.getStatus() );
        curso.setNivel( cursoDTO.getNivel() );
        curso.setCargaHoraria( cursoDTO.getCargaHoraria() );
        curso.setUrlImagem( cursoDTO.getUrlImagem() );
        curso.setTags( cursoDTO.getTags() );

        return curso;
    }

    @Override
    public CursoResponse toResponse(Curso curso) {
        if ( curso == null ) {
            return null;
        }

        CursoResponse cursoResponse = new CursoResponse();

        cursoResponse.setId( curso.getId() );
        cursoResponse.setNome( curso.getNome() );
        cursoResponse.setDescricao( curso.getDescricao() );
        cursoResponse.setPreco( curso.getPreco() );
        cursoResponse.setStatus( curso.getStatus() );
        cursoResponse.setNivel( curso.getNivel() );
        cursoResponse.setCargaHoraria( curso.getCargaHoraria() );
        cursoResponse.setUrlImagem( curso.getUrlImagem() );
        cursoResponse.setTags( curso.getTags() );
        cursoResponse.setDataCriacao( curso.getDataCriacao() );
        cursoResponse.setDataAtualizacao( curso.getDataAtualizacao() );
        cursoResponse.setAulas( aulaListToAulaResponseList( curso.getAulas() ) );

        cursoResponse.setTotalAulas( curso.getAulas() != null ? curso.getAulas().size() : 0 );
        cursoResponse.setDuracaoTotal( curso.calcularDuracaoTotal() );
        cursoResponse.setGratuito( curso.isGratuito() );

        return cursoResponse;
    }

    @Override
    public Curso toEntity(CriarCursoRequest request) {
        if ( request == null ) {
            return null;
        }

        Curso curso = new Curso();

        curso.setNome( request.getNome() );
        curso.setDescricao( request.getDescricao() );
        curso.setPreco( request.getPreco() );
        curso.setNivel( request.getNivel() );
        curso.setCargaHoraria( request.getCargaHoraria() );
        curso.setUrlImagem( request.getUrlImagem() );
        curso.setTags( request.getTags() );

        curso.setStatus( StatusCurso.ATIVO );

        return curso;
    }

    @Override
    public void updateFromDTO(CursoDTO cursoDTO, Curso curso) {
        if ( cursoDTO == null ) {
            return;
        }

        if ( cursoDTO.getNome() != null ) {
            curso.setNome( cursoDTO.getNome() );
        }
        if ( cursoDTO.getDescricao() != null ) {
            curso.setDescricao( cursoDTO.getDescricao() );
        }
        if ( cursoDTO.getPreco() != null ) {
            curso.setPreco( cursoDTO.getPreco() );
        }
        if ( cursoDTO.getStatus() != null ) {
            curso.setStatus( cursoDTO.getStatus() );
        }
        if ( cursoDTO.getNivel() != null ) {
            curso.setNivel( cursoDTO.getNivel() );
        }
        if ( cursoDTO.getCargaHoraria() != null ) {
            curso.setCargaHoraria( cursoDTO.getCargaHoraria() );
        }
        if ( cursoDTO.getUrlImagem() != null ) {
            curso.setUrlImagem( cursoDTO.getUrlImagem() );
        }
        if ( cursoDTO.getTags() != null ) {
            curso.setTags( cursoDTO.getTags() );
        }
    }

    @Override
    public List<CursoDTO> toDTOList(List<Curso> cursos) {
        if ( cursos == null ) {
            return null;
        }

        List<CursoDTO> list = new ArrayList<CursoDTO>( cursos.size() );
        for ( Curso curso : cursos ) {
            list.add( toDTO( curso ) );
        }

        return list;
    }

    @Override
    public List<CursoResponse> toResponseList(List<Curso> cursos) {
        if ( cursos == null ) {
            return null;
        }

        List<CursoResponse> list = new ArrayList<CursoResponse>( cursos.size() );
        for ( Curso curso : cursos ) {
            list.add( toResponse( curso ) );
        }

        return list;
    }

    protected AlternativaDTO alternativaToAlternativaDTO(Alternativa alternativa) {
        if ( alternativa == null ) {
            return null;
        }

        AlternativaDTO alternativaDTO = new AlternativaDTO();

        alternativaDTO.setId( alternativa.getId() );
        alternativaDTO.setTexto( alternativa.getTexto() );
        alternativaDTO.setCorreta( alternativa.getCorreta() );
        alternativaDTO.setOrdem( alternativa.getOrdem() );
        alternativaDTO.setDataCriacao( alternativa.getDataCriacao() );
        alternativaDTO.setDataAtualizacao( alternativa.getDataAtualizacao() );

        return alternativaDTO;
    }

    protected List<AlternativaDTO> alternativaListToAlternativaDTOList(List<Alternativa> list) {
        if ( list == null ) {
            return null;
        }

        List<AlternativaDTO> list1 = new ArrayList<AlternativaDTO>( list.size() );
        for ( Alternativa alternativa : list ) {
            list1.add( alternativaToAlternativaDTO( alternativa ) );
        }

        return list1;
    }

    protected QuestaoDTO questaoToQuestaoDTO(Questao questao) {
        if ( questao == null ) {
            return null;
        }

        QuestaoDTO questaoDTO = new QuestaoDTO();

        questaoDTO.setId( questao.getId() );
        questaoDTO.setEnunciado( questao.getEnunciado() );
        questaoDTO.setTipo( questao.getTipo() );
        questaoDTO.setPontos( questao.getPontos() );
        questaoDTO.setOrdem( questao.getOrdem() );
        questaoDTO.setStatus( questao.getStatus() );
        questaoDTO.setDataCriacao( questao.getDataCriacao() );
        questaoDTO.setDataAtualizacao( questao.getDataAtualizacao() );
        questaoDTO.setAlternativas( alternativaListToAlternativaDTOList( questao.getAlternativas() ) );

        return questaoDTO;
    }

    protected List<QuestaoDTO> questaoListToQuestaoDTOList(List<Questao> list) {
        if ( list == null ) {
            return null;
        }

        List<QuestaoDTO> list1 = new ArrayList<QuestaoDTO>( list.size() );
        for ( Questao questao : list ) {
            list1.add( questaoToQuestaoDTO( questao ) );
        }

        return list1;
    }

    protected AulaDTO aulaToAulaDTO(Aula aula) {
        if ( aula == null ) {
            return null;
        }

        AulaDTO aulaDTO = new AulaDTO();

        aulaDTO.setId( aula.getId() );
        aulaDTO.setTitulo( aula.getTitulo() );
        aulaDTO.setDescricao( aula.getDescricao() );
        aulaDTO.setDuracao( aula.getDuracao() );
        aulaDTO.setUrlVideo( aula.getUrlVideo() );
        aulaDTO.setUrlMaterial( aula.getUrlMaterial() );
        aulaDTO.setConteudo( aula.getConteudo() );
        aulaDTO.setTipo( aula.getTipo() );
        aulaDTO.setStatus( aula.getStatus() );
        aulaDTO.setOrdem( aula.getOrdem() );
        aulaDTO.setGratuita( aula.getGratuita() );
        aulaDTO.setDataCriacao( aula.getDataCriacao() );
        aulaDTO.setDataAtualizacao( aula.getDataAtualizacao() );
        aulaDTO.setQuestoes( questaoListToQuestaoDTOList( aula.getQuestoes() ) );
        aulaDTO.setTotalQuestoes( aula.getTotalQuestoes() );

        return aulaDTO;
    }

    protected List<AulaDTO> aulaListToAulaDTOList(List<Aula> list) {
        if ( list == null ) {
            return null;
        }

        List<AulaDTO> list1 = new ArrayList<AulaDTO>( list.size() );
        for ( Aula aula : list ) {
            list1.add( aulaToAulaDTO( aula ) );
        }

        return list1;
    }

    protected AlternativaResponse alternativaToAlternativaResponse(Alternativa alternativa) {
        if ( alternativa == null ) {
            return null;
        }

        AlternativaResponse alternativaResponse = new AlternativaResponse();

        alternativaResponse.setId( alternativa.getId() );
        alternativaResponse.setTexto( alternativa.getTexto() );
        alternativaResponse.setCorreta( alternativa.getCorreta() );
        alternativaResponse.setOrdem( alternativa.getOrdem() );
        alternativaResponse.setDataCriacao( alternativa.getDataCriacao() );
        alternativaResponse.setDataAtualizacao( alternativa.getDataAtualizacao() );

        return alternativaResponse;
    }

    protected List<AlternativaResponse> alternativaListToAlternativaResponseList(List<Alternativa> list) {
        if ( list == null ) {
            return null;
        }

        List<AlternativaResponse> list1 = new ArrayList<AlternativaResponse>( list.size() );
        for ( Alternativa alternativa : list ) {
            list1.add( alternativaToAlternativaResponse( alternativa ) );
        }

        return list1;
    }

    protected QuestaoResponse questaoToQuestaoResponse(Questao questao) {
        if ( questao == null ) {
            return null;
        }

        QuestaoResponse questaoResponse = new QuestaoResponse();

        questaoResponse.setId( questao.getId() );
        questaoResponse.setEnunciado( questao.getEnunciado() );
        questaoResponse.setTipo( questao.getTipo() );
        questaoResponse.setPontos( questao.getPontos() );
        questaoResponse.setOrdem( questao.getOrdem() );
        questaoResponse.setStatus( questao.getStatus() );
        questaoResponse.setDataCriacao( questao.getDataCriacao() );
        questaoResponse.setDataAtualizacao( questao.getDataAtualizacao() );
        questaoResponse.setAlternativas( alternativaListToAlternativaResponseList( questao.getAlternativas() ) );

        return questaoResponse;
    }

    protected List<QuestaoResponse> questaoListToQuestaoResponseList(List<Questao> list) {
        if ( list == null ) {
            return null;
        }

        List<QuestaoResponse> list1 = new ArrayList<QuestaoResponse>( list.size() );
        for ( Questao questao : list ) {
            list1.add( questaoToQuestaoResponse( questao ) );
        }

        return list1;
    }

    protected AulaResponse aulaToAulaResponse(Aula aula) {
        if ( aula == null ) {
            return null;
        }

        AulaResponse aulaResponse = new AulaResponse();

        aulaResponse.setId( aula.getId() );
        aulaResponse.setTitulo( aula.getTitulo() );
        aulaResponse.setDescricao( aula.getDescricao() );
        aulaResponse.setDuracao( aula.getDuracao() );
        aulaResponse.setUrlVideo( aula.getUrlVideo() );
        aulaResponse.setUrlMaterial( aula.getUrlMaterial() );
        aulaResponse.setTipo( aula.getTipo() );
        aulaResponse.setStatus( aula.getStatus() );
        aulaResponse.setOrdem( aula.getOrdem() );
        aulaResponse.setGratuita( aula.getGratuita() );
        aulaResponse.setDataCriacao( aula.getDataCriacao() );
        aulaResponse.setDataAtualizacao( aula.getDataAtualizacao() );
        aulaResponse.setQuestoes( questaoListToQuestaoResponseList( aula.getQuestoes() ) );
        aulaResponse.setTotalQuestoes( aula.getTotalQuestoes() );

        return aulaResponse;
    }

    protected List<AulaResponse> aulaListToAulaResponseList(List<Aula> list) {
        if ( list == null ) {
            return null;
        }

        List<AulaResponse> list1 = new ArrayList<AulaResponse>( list.size() );
        for ( Aula aula : list ) {
            list1.add( aulaToAulaResponse( aula ) );
        }

        return list1;
    }
}
