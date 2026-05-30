package br.com.fiap.arrakisnet.dto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.arrakisnet.dto.create.AstronautaCreateRequest;
import br.com.fiap.arrakisnet.dto.response.AstronautaResponse;
import br.com.fiap.arrakisnet.dto.update.AstronautaUpdateRequest;
import br.com.fiap.arrakisnet.model.Astronauta;

@Component
public class AstronautaMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Astronauta toModel(AstronautaCreateRequest dto) {
        return modelMapper.map(dto, Astronauta.class);
    }

    public AstronautaResponse toDto(Astronauta entity) {
        return modelMapper.map(entity, AstronautaResponse.class);
    }

    public Astronauta toModel(Long id, AstronautaUpdateRequest dto) {
        Astronauta astronauta = modelMapper.map(dto, Astronauta.class);
        astronauta.setId(id);
        return astronauta;
    }
}