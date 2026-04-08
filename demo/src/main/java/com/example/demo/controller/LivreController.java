package com.example.demo.controller;

import com.example.demo.dto.LivreCreationDTO;
import com.example.demo.dto.LivreReponseDTO;
import com.example.demo.service.LivreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
@RequiredArgsConstructor
public class LivreController {
    private final LivreService service;

    @PostMapping
    public ResponseEntity<LivreReponseDTO> create(@RequestBody LivreCreationDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<LivreReponseDTO>> readAll() {
        return ResponseEntity.ok(service.readAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivreReponseDTO> readOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.readOne(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivreReponseDTO> update(@PathVariable Long id, @RequestBody LivreCreationDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}