package com.elearning.application.mapper;

import com.elearning.application.dto.AlternativaDTO;
import com.elearning.application.dto.AlternativaResponse;
import com.elearning.application.dto.AulaDTO;
import com.elearning.application.dto.AulaResponse;
import com.elearning.application.dto.QuestaoDTO;
import com.elearning.application.dto.QuestaoResponse;
import com.elearning.domain.model.Alternativa;
import com.elearning.domain.model.Aula;
import com.elearning.domain.model.Curso;
import com.elearning.domain.model.Questao;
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
public class AulaMapperImpl implements AulaMapper {

    @Override
    public AulaDTO toDTO(Aula aula) {
        if ( aula == null ) {
            return null;
        }

        AulaDTO aulaDTO = new AulaDTO();

        aulaDTO.setCursoId( aulaCursoId( aula ) );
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

        aulaDTO.setTotalQuestoes( aula.getQuestoes() != null ? aula.getQuestoes().size() : 0 );

        return aulaDTO;
    }

    @Override
    public Aula toEntity(AulaDTO aulaDTO) {
        if ( aulaDTO == null ) {
            return null;
        }

        Aula aula = new Aula();

        aula.setId( aulaDTO.getId() );
        aula.setTitulo( aulaDTO.getTitulo() );
        aula.setDescricao( aulaDTO.getDescricao() );
        aula.setDuracao( aulaDTO.getDuracao() );
        aula.setUrlVideo( aulaDTO.getUrlVideo() );
        aula.setUrlMaterial( aulaDTO.getUrlMaterial() );
        aula.setConteudo( aulaDTO.getConteudo() );
        aula.setTipo( aulaDTO.getTipo() );
        aula.setStatus( aulaDTO.getStatus() );
        aula.setOrdem( aulaDTO.getOrdem() );
        aula.setGratuita( aulaDTO.getGratuita() );

        return aula;
    }

    @Override
    public AulaResponse toResponse(Aula aula) {
        if ( aula == null ) {
            return null;
        }

        AulaResponse aulaResponse = new AulaResponse();

        aulaResponse.setCursoId( aulaCursoId( aula ) );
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

        aulaResponse.setTotalQuestoes( aula.getQuestoes() != null ? aula.getQuestoes().size() : 0 );

        return aulaResponse;
    }

    @Override
    public void updateFromDTO(AulaDTO aulaDTO, Aula aula) {
        if ( aulaDTO == null ) {
            return;
        }

        if ( aulaDTO.getTitulo() != null ) {
            aula.setTitulo( aulaDTO.getTitulo() );
        }
        if ( aulaDTO.getDescricao() != null ) {
            aula.setDescricao( aulaDTO.getDescricao() );
        }
        if ( aulaDTO.getDuracao() != null ) {
            aula.setDuracao( aulaDTO.getDuracao() );
        }
        if ( aulaDTO.getUrlVideo() != null ) {
            aula.setUrlVideo( aulaDTO.getUrlVideo() );
        }
        if ( aulaDTO.getUrlMaterial() != null ) {
            aula.setUrlMaterial( aulaDTO.getUrlMaterial() );
        }
        if ( aulaDTO.getConteudo() != null ) {
            aula.setConteudo( aulaDTO.getConteudo() );
        }
        if ( aulaDTO.getTipo() != null ) {
            aula.setTipo( aulaDTO.getTipo() );
        }
        if ( aulaDTO.getStatus() != null ) {
            aula.setStatus( aulaDTO.getStatus() );
        }
        if ( aulaDTO.getOrdem() != null ) {
            aula.setOrdem( aulaDTO.getOrdem() );
        }
        if ( aulaDTO.getGratuita() != null ) {
            aula.setGratuita( aulaDTO.getGratuita() );
        }
    }

    @Override
    public List<AulaDTO> toDTOList(List<Aula> aulas) {
        if ( aulas == null ) {
            return null;
        }

        List<AulaDTO> list = new ArrayList<AulaDTO>( aulas.size() );
        for ( Aula aula : aulas ) {
            list.add( toDTO( aula ) );
        }

        return list;
    }

    @Override
    public List<AulaResponse> toResponseList(List<Aula> aulas) {
        if ( aulas == null ) {
            return null;
        }

        List<AulaResponse> list = new ArrayList<AulaResponse>( aulas.size() );
        for ( Aula aula : aulas ) {
            list.add( toResponse( aula ) );
        }

        return list;
    }

    private Long aulaCursoId(Aula aula) {
        if ( aula == null ) {
            return null;
        }
        Curso curso = aula.getCurso();
        if ( curso == null ) {
            return null;
        }
        Long id = curso.getId();
        if ( id == null ) {
            return null;
        }
        return id;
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
}
