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

import br.com.fiap.arrakisnet.dto.create.PlanetaCreateRequest;
import br.com.fiap.arrakisnet.dto.mapper.PlanetaMapper;
import br.com.fiap.arrakisnet.dto.response.PlanetaResponse;
import br.com.fiap.arrakisnet.dto.update.PlanetaUpdateRequest;
import br.com.fiap.arrakisnet.model.Planeta;
import br.com.fiap.arrakisnet.service.PlanetaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/planetas")
public class PlanetaController {
    @Autowired
    private PlanetaService service;

    @Autowired
    private PlanetaMapper planetaMapper;

    @PostMapping
    public ResponseEntity<PlanetaResponse> create(@Valid @RequestBody PlanetaCreateRequest dtoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(planetaMapper
                .toDto(service.createOrUpdate(planetaMapper.toModel(dtoRequest))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanetaResponse> findById(@PathVariable Long id) {
        return service
                .findById(id)
                .map(planeta -> planetaMapper
                .toDto(planeta))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<PlanetaResponse>> findAll() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(planeta -> planetaMapper.toDto(planeta)).toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanetaResponse> update(@PathVariable Long id,
            @RequestBody PlanetaUpdateRequest dtoRequest) {

        if (service.findById(id).isPresent()) {
            Planeta planeta = planetaMapper.toModel(id, dtoRequest);
            return ResponseEntity.ok(planetaMapper.toDto(service.createOrUpdate(planeta)));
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