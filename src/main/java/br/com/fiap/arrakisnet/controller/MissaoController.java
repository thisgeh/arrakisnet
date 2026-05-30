package br.com.fiap.arrakisnet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.arrakisnet.dto.create.MissaoCreateRequest;
import br.com.fiap.arrakisnet.dto.mapper.MissaoMapper;
import br.com.fiap.arrakisnet.dto.response.MissaoResponse;
import br.com.fiap.arrakisnet.dto.update.MissaoUpdateRequest;
import br.com.fiap.arrakisnet.model.Missao;
import br.com.fiap.arrakisnet.service.MissaoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/missoes")
public class MissaoController {
    @Autowired
    private MissaoService service;

    @Autowired
    private MissaoMapper missaoMapper
    ;

    @PostMapping
    public ResponseEntity<MissaoResponse> create(@Valid @RequestBody MissaoCreateRequest dtoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(missaoMapper
            .toDto(
                service.createOrUpdate(
                        missaoMapper.toModel(dtoRequest))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MissaoResponse> findById(@PathVariable Long id) {
        return service
                .findById(id)
                .map(missao -> missaoMapper.toDto(missao))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<MissaoResponse>> findAll() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(missao -> missaoMapper.toDto(missao))
                        .toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MissaoResponse> update(@PathVariable Long id,
            @RequestBody MissaoUpdateRequest dtoRequest) {

        if (service.findById(id).isPresent()) {
            Missao missao = missaoMapper
            .toModel(id, dtoRequest);
            return ResponseEntity.ok(missaoMapper.toDto(service.createOrUpdate(missao)));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        if (service.findById(id).isPresent()) {
            service.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
