package com.sematec.mapstruct.mapper;

import com.sematec.mapstruct.dto.CommerceDto;
import com.sematec.mapstruct.model.Commerce;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-03T09:34:38+0330",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class CommerceMapperImpl implements CommerceMapper {

    @Override
    public CommerceDto modelToDto(Commerce commerce) {
        if ( commerce == null ) {
            return null;
        }

        CommerceDto commerceDto = new CommerceDto();

        commerceDto.setCode( commerce.getPromotionCode() );
        commerceDto.setId( commerce.getId() );
        commerceDto.setName( commerce.getName() );
        commerceDto.setPrice( commerce.getPrice() );
        commerceDto.setRefId( commerce.getRefId() );
        commerceDto.setQuantity( String.valueOf( commerce.getQuantity() ) );

        return commerceDto;
    }

    @Override
    public List<CommerceDto> modelToDto(List<Commerce> commerce) {
        if ( commerce == null ) {
            return null;
        }

        List<CommerceDto> list = new ArrayList<CommerceDto>( commerce.size() );
        for ( Commerce commerce1 : commerce ) {
            list.add( modelToDto( commerce1 ) );
        }

        return list;
    }

    @Override
    public Commerce dtoToModel(CommerceDto commerceDto) {
        if ( commerceDto == null ) {
            return null;
        }

        Commerce commerce = new Commerce();

        commerce.setPromotionCode( commerceDto.getCode() );
        commerce.setId( commerceDto.getId() );
        commerce.setName( commerceDto.getName() );
        commerce.setPrice( commerceDto.getPrice() );
        commerce.setRefId( commerceDto.getRefId() );
        if ( commerceDto.getQuantity() != null ) {
            commerce.setQuantity( Integer.parseInt( commerceDto.getQuantity() ) );
        }

        return commerce;
    }
}
