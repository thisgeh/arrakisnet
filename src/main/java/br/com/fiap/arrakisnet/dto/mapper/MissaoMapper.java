package br.com.fiap.arrakisnet.dto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.arrakisnet.dto.create.MissaoCreateRequest;
import br.com.fiap.arrakisnet.dto.response.MissaoResponse;
import br.com.fiap.arrakisnet.dto.update.MissaoUpdateRequest;
import br.com.fiap.arrakisnet.model.Missao;

@Component
public class MissaoMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Missao toModel(MissaoCreateRequest dto) {
        return modelMapper.map(dto, Missao.class);
    }

    public MissaoResponse toDto(Missao entity) {
        return modelMapper.map(entity, MissaoResponse.class);
    }

    public Missao toModel(Long id, MissaoUpdateRequest dto) {
        Missao missao = modelMapper.map(dto, Missao.class);
        missao.setId(id);
        return missao;
    }
}
