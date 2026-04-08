package com.example.demo.entite;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data // Regroupe Getter, Setter, RequiredArgsConstructor, etc.
@NoArgsConstructor
@AllArgsConstructor
public class EntiteUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "age")
    private int age;
}
