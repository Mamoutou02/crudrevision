package com.example.demo.dto;

import lombok.Data;

@Data
public class LivreDTO {
    private Long id;
    private String title;
    private String auteur;
    private String isbn;
    private int anneePublication;
    private Boolean disponible;
    private Double prix;
}
