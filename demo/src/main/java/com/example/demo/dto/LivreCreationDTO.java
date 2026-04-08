package com.example.demo.dto;

import lombok.Data;

// Pour la CRÉATION (sans ID)
@Data
public class LivreCreationDTO {
    private String title;
    private String auteur;
    private String isbn;
    private int anneePublication;
    private Boolean disponible;
    private Double prix;
}

