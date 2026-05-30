package br.com.fiap.arrakisnet.dto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.arrakisnet.dto.create.EspaconaveCreateRequest;
import br.com.fiap.arrakisnet.dto.response.EspaconaveResponse;
import br.com.fiap.arrakisnet.dto.update.EspaconaveUpdateRequest;
import br.com.fiap.arrakisnet.model.Espaconave;

@Component
public class EspaconaveMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Espaconave toModel(EspaconaveCreateRequest dto) {
        return modelMapper.map(dto, Espaconave.class);
    }

    public EspaconaveResponse toDto(Espaconave entity) {
        return modelMapper.map(entity, EspaconaveResponse.class);
    }

    public Espaconave toModel(Long id, EspaconaveUpdateRequest dto) {
        Espaconave espaconave = modelMapper.map(dto, Espaconave.class);
        espaconave.setId(id);
        return espaconave;
    }
}
