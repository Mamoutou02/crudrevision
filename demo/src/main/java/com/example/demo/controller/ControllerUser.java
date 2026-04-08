package com.example.demo.controller;

import com.example.demo.dto.DtoUser;
import com.example.demo.repo.RepoUser;
import com.example.demo.service.ServiceUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("api/user")
@RequiredArgsConstructor

@Tag(name = "crud user", description = "enpoint crud user")
public class ControllerUser {

    private final ServiceUser serviceUser;

    @GetMapping
    @Operation(summary = "afficher les informations des users")
    public ResponseEntity<List<DtoUser>> getUsers() {
        return ResponseEntity.ok(serviceUser.getAllUsers());
    }


    @PostMapping
    @Operation(summary = "créer un utilisateur")
    public ResponseEntity<DtoUser> createUser(@RequestBody DtoUser dtoUser) {
        return ResponseEntity.ok(serviceUser.createUser(dtoUser));
    }

    @PutMapping("/{id}")
    @Operation(summary = "modifier un utilisateur")
    public ResponseEntity<DtoUser> updateUser(@PathVariable Long id, @RequestBody DtoUser dtoUser) {
        return ResponseEntity.ok(serviceUser.updateUser(id, dtoUser));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "supprimer un utilisateur")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        serviceUser.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "afficher un utilisateur par ID")
    public ResponseEntity<DtoUser> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceUser.getUserById(id));
    }

}
