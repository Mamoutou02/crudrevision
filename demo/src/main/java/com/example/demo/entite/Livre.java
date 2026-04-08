package com.example.demo.entite;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Livre")
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titre", nullable = false)
    @NotBlank(message = "le titre est obligatoire")
    private String titre;

    @Column(name = "auteur", nullable = false)
    @NotBlank(message = "le nom de l'auteur est obligatoire")
    private String auteur;

    @Column(name = "code_du_livre", unique = true)
    @NotBlank(message = "l'ISBN est obligatoire")
    private String isbn;

    @Column(name = "annee_publication", nullable = false)
    @NotNull(message = "l'année de publication est obligatoire")
    @Min(value = 1450, message = "L'année doit être après 1450")
    @Max(value = 2026, message = "L'année ne peut pas dépasser 2026")
    private Integer anneePublication;

    @Column(name = "disponible")
    private boolean disponible;

    @Column(name = "prix")
    @NotNull(message = "le prix est obligatoire")
    @DecimalMin(value = "0.01", message = "Le prix doit être > 0")
    @DecimalMax(value = "999.99", message = "Le prix ne peut pas dépasser 999.99")
    private Double prix;



}
