package com.example.demo.service;

import com.example.demo.dto.LivreCreationDTO;
import com.example.demo.dto.LivreReponseDTO;
import com.example.demo.entite.Livre;
import com.example.demo.repo.LivreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivreService {
    private final LivreRepository livreRepository;

    // CREATE
    public LivreReponseDTO create(LivreCreationDTO dto) {
        Livre livre = new Livre();
        livre.setTitre(dto.getTitle());
        livre.setAuteur(dto.getAuteur());
        livre.setIsbn(dto.getIsbn());
        livre.setAnneePublication(dto.getAnneePublication());
        livre.setPrix(dto.getPrix());
        livre.setDisponible(dto.getDisponible());

        Livre saved = livreRepository.save(livre);
        return convertToReponseDto(saved);
    }

    // READ ALL
    public List<LivreReponseDTO> readAll() {
        return livreRepository.findAll().stream()
                .map(this::convertToReponseDto)
                .collect(Collectors.toList());
    }

    // READ ONE
    public LivreReponseDTO readOne(Long id) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé"));
        return convertToReponseDto(livre);
    }

    // UPDATE
    public LivreReponseDTO update(Long id, LivreCreationDTO dto) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé"));

        livre.setTitre(dto.getTitle());
        livre.setAuteur(dto.getAuteur());
        livre.setIsbn(dto.getIsbn());
        livre.setAnneePublication(dto.getAnneePublication());
        livre.setPrix(dto.getPrix());
        livre.setDisponible(dto.getDisponible());

        Livre updated = livreRepository.save(livre);
        return convertToReponseDto(updated);
    }

    // DELETE
    public void delete(Long id) {
        livreRepository.deleteById(id);
    }

    // Conversion Entité → ReponseDTO
    private LivreReponseDTO convertToReponseDto(Livre livre) {
        LivreReponseDTO dto = new LivreReponseDTO();
        dto.setId(livre.getId());
        dto.setTitle(livre.getTitre());
        dto.setAuteur(livre.getAuteur());
        dto.setIsbn(livre.getIsbn());
        dto.setAnneePublication(livre.getAnneePublication());
        dto.setPrix(livre.getPrix());
        dto.setDisponible(livre.isDisponible());
        return dto;
    }
}