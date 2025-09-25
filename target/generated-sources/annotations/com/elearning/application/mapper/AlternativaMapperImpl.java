package com.elearning.application.mapper;

import com.elearning.application.dto.AlternativaDTO;
import com.elearning.application.dto.AlternativaResponse;
import com.elearning.domain.model.Alternativa;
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
public class AlternativaMapperImpl implements AlternativaMapper {

    @Override
    public AlternativaDTO toDTO(Alternativa alternativa) {
        if ( alternativa == null ) {
            return null;
        }

        AlternativaDTO alternativaDTO = new AlternativaDTO();

        alternativaDTO.setQuestaoId( alternativaQuestaoId( alternativa ) );
        alternativaDTO.setId( alternativa.getId() );
        alternativaDTO.setTexto( alternativa.getTexto() );
        alternativaDTO.setCorreta( alternativa.getCorreta() );
        alternativaDTO.setOrdem( alternativa.getOrdem() );
        alternativaDTO.setDataCriacao( alternativa.getDataCriacao() );
        alternativaDTO.setDataAtualizacao( alternativa.getDataAtualizacao() );

        return alternativaDTO;
    }

    @Override
    public Alternativa toEntity(AlternativaDTO alternativaDTO) {
        if ( alternativaDTO == null ) {
            return null;
        }

        Alternativa alternativa = new Alternativa();

        alternativa.setId( alternativaDTO.getId() );
        alternativa.setTexto( alternativaDTO.getTexto() );
        alternativa.setCorreta( alternativaDTO.getCorreta() );
        alternativa.setOrdem( alternativaDTO.getOrdem() );

        return alternativa;
    }

    @Override
    public AlternativaResponse toResponse(Alternativa alternativa) {
        if ( alternativa == null ) {
            return null;
        }

        AlternativaResponse alternativaResponse = new AlternativaResponse();

        alternativaResponse.setQuestaoId( alternativaQuestaoId( alternativa ) );
        alternativaResponse.setId( alternativa.getId() );
        alternativaResponse.setTexto( alternativa.getTexto() );
        alternativaResponse.setCorreta( alternativa.getCorreta() );
        alternativaResponse.setOrdem( alternativa.getOrdem() );
        alternativaResponse.setDataCriacao( alternativa.getDataCriacao() );
        alternativaResponse.setDataAtualizacao( alternativa.getDataAtualizacao() );

        return alternativaResponse;
    }

    @Override
    public void updateFromDTO(AlternativaDTO alternativaDTO, Alternativa alternativa) {
        if ( alternativaDTO == null ) {
            return;
        }

        if ( alternativaDTO.getTexto() != null ) {
            alternativa.setTexto( alternativaDTO.getTexto() );
        }
        if ( alternativaDTO.getCorreta() != null ) {
            alternativa.setCorreta( alternativaDTO.getCorreta() );
        }
        if ( alternativaDTO.getOrdem() != null ) {
            alternativa.setOrdem( alternativaDTO.getOrdem() );
        }
    }

    @Override
    public List<AlternativaDTO> toDTOList(List<Alternativa> alternativas) {
        if ( alternativas == null ) {
            return null;
        }

        List<AlternativaDTO> list = new ArrayList<AlternativaDTO>( alternativas.size() );
        for ( Alternativa alternativa : alternativas ) {
            list.add( toDTO( alternativa ) );
        }

        return list;
    }

    @Override
    public List<AlternativaResponse> toResponseList(List<Alternativa> alternativas) {
        if ( alternativas == null ) {
            return null;
        }

        List<AlternativaResponse> list = new ArrayList<AlternativaResponse>( alternativas.size() );
        for ( Alternativa alternativa : alternativas ) {
            list.add( toResponse( alternativa ) );
        }

        return list;
    }

    private Long alternativaQuestaoId(Alternativa alternativa) {
        if ( alternativa == null ) {
            return null;
        }
        Questao questao = alternativa.getQuestao();
        if ( questao == null ) {
            return null;
        }
        Long id = questao.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
