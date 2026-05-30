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

import br.com.fiap.arrakisnet.dto.create.EspaconaveCreateRequest;
import br.com.fiap.arrakisnet.dto.mapper.EspaconaveMapper;
import br.com.fiap.arrakisnet.dto.response.EspaconaveResponse;
import br.com.fiap.arrakisnet.dto.update.EspaconaveUpdateRequest;
import br.com.fiap.arrakisnet.model.Espaconave;
import br.com.fiap.arrakisnet.service.EspaconaveService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/espaconaves")
public class EspaconaveController {
    @Autowired
    private EspaconaveService service;

    @Autowired
    private EspaconaveMapper espaconaveMapper;

    @PostMapping
    public ResponseEntity<EspaconaveResponse> create(@Valid @RequestBody EspaconaveCreateRequest dtoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(espaconaveMapper.toDto(
                service.createOrUpdate(espaconaveMapper.toModel(dtoRequest))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspaconaveResponse> findById(@PathVariable Long id) {
        return service
                .findById(id)
                .map(espaconave -> espaconaveMapper.toDto(espaconave))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<EspaconaveResponse>> findAll() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(espaconave -> espaconaveMapper.toDto(espaconave))
                        .toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EspaconaveResponse> update(@PathVariable Long id,
            @RequestBody EspaconaveUpdateRequest dtoRequest) {

        if (service.findById(id).isPresent()) {
            Espaconave espaconave = espaconaveMapper.toModel(id, dtoRequest);
            return ResponseEntity.ok(espaconaveMapper.toDto(
                    service.createOrUpdate(espaconave)));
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
