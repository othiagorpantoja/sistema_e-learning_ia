package com.elearning.application.mapper;

import com.elearning.application.dto.AlternativaDTO;
import com.elearning.application.dto.AlternativaResponse;
import com.elearning.application.dto.QuestaoDTO;
import com.elearning.application.dto.QuestaoResponse;
import com.elearning.domain.model.Alternativa;
import com.elearning.domain.model.Aula;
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
public class QuestaoMapperImpl implements QuestaoMapper {

    @Override
    public QuestaoDTO toDTO(Questao questao) {
        if ( questao == null ) {
            return null;
        }

        QuestaoDTO questaoDTO = new QuestaoDTO();

        questaoDTO.setAulaId( questaoAulaId( questao ) );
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

    @Override
    public Questao toEntity(QuestaoDTO questaoDTO) {
        if ( questaoDTO == null ) {
            return null;
        }

        Questao questao = new Questao();

        questao.setId( questaoDTO.getId() );
        questao.setEnunciado( questaoDTO.getEnunciado() );
        questao.setTipo( questaoDTO.getTipo() );
        questao.setPontos( questaoDTO.getPontos() );
        questao.setOrdem( questaoDTO.getOrdem() );
        questao.setStatus( questaoDTO.getStatus() );

        return questao;
    }

    @Override
    public QuestaoResponse toResponse(Questao questao) {
        if ( questao == null ) {
            return null;
        }

        QuestaoResponse questaoResponse = new QuestaoResponse();

        questaoResponse.setAulaId( questaoAulaId( questao ) );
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

    @Override
    public void updateFromDTO(QuestaoDTO questaoDTO, Questao questao) {
        if ( questaoDTO == null ) {
            return;
        }

        if ( questaoDTO.getEnunciado() != null ) {
            questao.setEnunciado( questaoDTO.getEnunciado() );
        }
        if ( questaoDTO.getTipo() != null ) {
            questao.setTipo( questaoDTO.getTipo() );
        }
        if ( questaoDTO.getPontos() != null ) {
            questao.setPontos( questaoDTO.getPontos() );
        }
        if ( questaoDTO.getOrdem() != null ) {
            questao.setOrdem( questaoDTO.getOrdem() );
        }
        if ( questaoDTO.getStatus() != null ) {
            questao.setStatus( questaoDTO.getStatus() );
        }
    }

    @Override
    public List<QuestaoDTO> toDTOList(List<Questao> questoes) {
        if ( questoes == null ) {
            return null;
        }

        List<QuestaoDTO> list = new ArrayList<QuestaoDTO>( questoes.size() );
        for ( Questao questao : questoes ) {
            list.add( toDTO( questao ) );
        }

        return list;
    }

    @Override
    public List<QuestaoResponse> toResponseList(List<Questao> questoes) {
        if ( questoes == null ) {
            return null;
        }

        List<QuestaoResponse> list = new ArrayList<QuestaoResponse>( questoes.size() );
        for ( Questao questao : questoes ) {
            list.add( toResponse( questao ) );
        }

        return list;
    }

    private Long questaoAulaId(Questao questao) {
        if ( questao == null ) {
            return null;
        }
        Aula aula = questao.getAula();
        if ( aula == null ) {
            return null;
        }
        Long id = aula.getId();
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
}
