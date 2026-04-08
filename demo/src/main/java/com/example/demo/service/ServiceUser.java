package com.example.demo.service;

import com.example.demo.dto.DtoUser;
import com.example.demo.entite.EntiteUser;
import com.example.demo.repo.RepoUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceUser {
    private final RepoUser repoUser;

    // GET - Récupérer tous les utilisateurs
    public List<DtoUser> getAllUsers() {
        return repoUser.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // GET - Récupérer un utilisateur par son ID
    public DtoUser getUserById(Long id) {
        EntiteUser user = repoUser.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'id: " + id));
        return convertToDto(user);
    }

    // POST - Créer un nouvel utilisateur
    public DtoUser createUser(DtoUser dtoUser) {
        EntiteUser user = new EntiteUser();
        user.setFirstName(dtoUser.getFirstName());
        user.setLastName(dtoUser.getLastName());
        user.setEmail(dtoUser.getEmail());
        user.setAge(dtoUser.getAge());

        EntiteUser savedUser = repoUser.save(user);
        return convertToDto(savedUser);
    }

    // PUT - Modifier un utilisateur existant
    public DtoUser updateUser(Long id, DtoUser dtoUser) {
        EntiteUser user = repoUser.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'id: " + id));

        user.setFirstName(dtoUser.getFirstName());
        user.setLastName(dtoUser.getLastName());
        user.setEmail(dtoUser.getEmail());
        user.setAge(dtoUser.getAge());

        EntiteUser updatedUser = repoUser.save(user);
        return convertToDto(updatedUser);
    }

    // DELETE - Supprimer un utilisateur
    public void deleteUser(Long id) {
        if (!repoUser.existsById(id)) {
            throw new RuntimeException("Utilisateur non trouvé avec l'id: " + id);
        }
        repoUser.deleteById(id);
    }

    // Méthode privée pour convertir EntiteUser → DtoUser (évite la duplication de code)
    private DtoUser convertToDto(EntiteUser user) {
        DtoUser dto = new DtoUser();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setAge(user.getAge());
        return dto;
    }
}