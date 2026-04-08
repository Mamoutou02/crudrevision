package com.example.demo.dto;

import lombok.Data;

// Pour la RÉPONSE (avec ID)
@Data
public class LivreReponseDTO {
    private Long id;
    private String title;
    private String auteur;
    private String isbn;
    private int anneePublication;
    private Boolean disponible;
    private Double prix;
}
