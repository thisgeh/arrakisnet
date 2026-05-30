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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.arrakisnet.dto.create.AstronautaCreateRequest;
import br.com.fiap.arrakisnet.dto.mapper.AstronautaMapper;
import br.com.fiap.arrakisnet.dto.response.AstronautaResponse;
import br.com.fiap.arrakisnet.dto.update.AstronautaUpdateRequest;
import br.com.fiap.arrakisnet.model.Astronauta;
import br.com.fiap.arrakisnet.service.AstronautaService;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/${api.version}/astronautas")
public class AstronautaController {
    @Autowired
    private AstronautaService service; 

    @Autowired
    private AstronautaMapper astronautaMapper;

    @PostMapping
    public ResponseEntity<AstronautaResponse> create(@Valid @RequestBody AstronautaCreateRequest dtoRequest) {                         
        return ResponseEntity.status(HttpStatus.CREATED).body(astronautaMapper.toDto(
                service.createOrUpdate(astronautaMapper.toModel(dtoRequest))));
    }

    @GetMapping("/{id}")    
    public ResponseEntity<AstronautaResponse> findById(@PathVariable Long id) { 
        return service
                .findById(id)
                .map(astronauta -> astronautaMapper.toDto(astronauta))                
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());        
    }

    @GetMapping    
    public ResponseEntity<List<AstronautaResponse>> findAll() {        
        return ResponseEntity.ok(
                service.findAll().stream()
                .map(astronauta -> astronautaMapper.toDto(astronauta))
                .toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AstronautaResponse> update(@PathVariable Long id, 
                                @RequestBody AstronautaUpdateRequest dtoRequest) {

        if (service.findById(id).isPresent()) {
            Astronauta astronauta = astronautaMapper.toModel(id, dtoRequest);
            return ResponseEntity.ok(astronautaMapper.toDto(service.createOrUpdate(astronauta)));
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
