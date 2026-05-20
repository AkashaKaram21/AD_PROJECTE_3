package com.ra5.projecte3.controller;

import com.ra5.projecte3.dto.UserRequestDTO;
import com.ra5.projecte3.dto.UserResponseDTO;
import com.ra5.projecte3.model.Role;
import com.ra5.projecte3.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // Servei amb la lògica de negoci
    private final UserService userService;

    // Constructor — Spring injecta el Service automàticament
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * GET /api/users
     * Retorna la llista de tots els usuaris.
     *
     * @return 200 OK amb la llista de UserResponseDTO
     */
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> findAll() {
        List<UserResponseDTO> users = userService.findAll();
        return ResponseEntity.ok(users); // 200 OK
    }

    /**
     * GET /api/users/{id}
     * Retorna un usuari per l'ID de MongoDB.
     *
     * @param id l'identificador String de MongoDB
     * @return 200 OK amb el UserResponseDTO, o 404 NOT FOUND si no existeix
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable String id) {
        UserResponseDTO user = userService.findById(id);
        if (user == null) {
            // L'usuari no existeix — retornem 404
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user); // 200 OK
    }

    /**
     * GET /api/users/role/{role}
     * Filtra els usuaris per rol (TEACHER, STUDENT o FAMILIAR).
     *
     * @param role el rol a filtrar
     * @return 200 OK amb la llista d'usuaris amb aquell rol
     */
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserResponseDTO>> findByRole(@PathVariable Role role) {
        List<UserResponseDTO> users = userService.findByRole(role);
        return ResponseEntity.ok(users); // 200 OK (pot ser llista buida)
    }

    /**
     * GET /api/users/username/{username}
     * Busca un usuari pel seu nom d'usuari.
     *
     * @param username el nom d'usuari a buscar
     * @return 200 OK amb el UserResponseDTO, o 404 NOT FOUND si no existeix
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<UserResponseDTO> findByUsername(@PathVariable String username) {
        UserResponseDTO user = userService.findByUsername(username);
        if (user == null) {
            return ResponseEntity.notFound().build(); // 404 NOT FOUND
        }
        return ResponseEntity.ok(user); // 200 OK
    }


    /**
     * POST /api/users
     * Crea un nou usuari.
     *
     * @param request el DTO amb les dades del nou usuari (body JSON)
     * @return 201 CREATED amb el UserResponseDTO (inclou l'id generat per Mongo),
     *         o 409 CONFLICT si l'email ja existeix
     */
    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody UserRequestDTO request) {
        UserResponseDTO created = userService.create(request);
        if (created == null) {
            // L'email ja existeix — retornem 409 Conflict
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        // 201 CREATED amb el nou usuari al body
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PUT /api/users/{id}
     * Actualitza un usuari existent.
     *
     * @param id      l'id de l'usuari a actualitzar
     * @param request el DTO amb les noves dades (body JSON)
     * @return 200 OK amb el UserResponseDTO actualitzat, o 404 NOT FOUND si no existeix
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable String id,
                                                   @RequestBody UserRequestDTO request) {
        UserResponseDTO updated = userService.update(id, request);
        if (updated == null) {
            return ResponseEntity.notFound().build(); // 404 NOT FOUND
        }
        return ResponseEntity.ok(updated); // 200 OK
    }

    /**
     * DELETE /api/users/{id}
     * Esborra un usuari per ID.
     *
     * @param id l'id de l'usuari a esborrar
     * @return 204 NO CONTENT si s'ha esborrat, o 404 NOT FOUND si no existia
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        boolean deleted = userService.delete(id);
        if (!deleted) {
            return ResponseEntity.notFound().build(); // 404 NOT FOUND
        }
        return ResponseEntity.noContent().build(); // 204 NO CONTENT
    }
}
