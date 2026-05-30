package br.com.fiap.arrakisnet.dto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.arrakisnet.dto.create.PlanetaCreateRequest;
import br.com.fiap.arrakisnet.dto.response.PlanetaResponse;
import br.com.fiap.arrakisnet.dto.update.PlanetaUpdateRequest;
import br.com.fiap.arrakisnet.model.Planeta;

@Component
public class PlanetaMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Planeta toModel(PlanetaCreateRequest dto) {
        return modelMapper.map(dto, Planeta.class);
    }

    public PlanetaResponse toDto(Planeta entity) {
        return modelMapper.map(entity, PlanetaResponse.class);
    }

    public Planeta toModel(Long id, PlanetaUpdateRequest dto) {
        Planeta planeta = modelMapper.map(dto, Planeta.class);
        planeta.setId(id);
        return planeta;
    }
}
