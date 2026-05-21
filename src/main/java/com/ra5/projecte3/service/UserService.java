package com.ra5.projecte3.service;

import com.ra5.projecte3.dto.UserRequestDTO;
import com.ra5.projecte3.dto.UserResponseDTO;
import com.ra5.projecte3.mapper.UserMapper;
import com.ra5.projecte3.model.Role;
import com.ra5.projecte3.model.User;
import com.ra5.projecte3.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    // Repositori MongoDB per als documents User
    private final UserRepository userRepository;

    // Mapper per convertir entre entitats i DTOs
    private final UserMapper userMapper;

    // Constructor — Spring injecta automàticament les dependències
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    /**
     * Retorna tots els usuaris de la col·lecció.
     * Usa findAll() heretat de MongoRepository.
     *
     */
    public List<UserResponseDTO> findAll() {
        // findAll() retorna List<User> — la convertim a List<UserResponseDTO>
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Retorna l'usuari amb l'ID indicat.
     *
     */
    public UserResponseDTO findById(String id) {
        // findById() retorna Optional<User>
        Optional<User> user = userRepository.findById(id);
        // Si existeix, el convertim a DTO; si no, retornem null
        return user.map(userMapper::toDto).orElse(null);
    }

    /**
     * Retorna tots els usuaris amb el rol indicat.
     *
     */
    public List<UserResponseDTO> findByRole(Role role) {
        return userRepository.findByRole(role)
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Retorna l'usuari amb el username indicat.
     *
     */
    public UserResponseDTO findByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.map(userMapper::toDto).orElse(null);
    }

    /**
     * Crea un nou usuari a MongoDB.
     * Verifica que l'email no estigui ja en ús abans de crear.
     *
     */
    public UserResponseDTO create(UserRequestDTO request) {
        // Verificar que l'email no existeixi ja a la col·lecció
        Optional<User> existing = userRepository.findByEmail(request.getEmail());
        if (existing.isPresent()) {
            // Retornem null per indicar conflicte — el Controller retornarà 409
            return null;
        }

        // Convertim el DTO a entitat amb el Mapper (assigna dataCreated automàticament)
        User user = userMapper.toEntity(request);

        // Guardem a MongoDB — save() genera l'id automàticament
        User saved = userRepository.save(user);

        // Retornem el DTO de l'entitat guardada (ja inclou l'id generat per Mongo)
        return userMapper.toDto(saved);
    }

    /**
     * Actualitza un usuari existent.
     * Respecta el dataCreated original (no el sobreescriu).
     *
     */
    public UserResponseDTO update(String id, UserRequestDTO request) {
        // Verificar que l'usuari existeix
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            // Retornem null per indicar que no existeix — el Controller retornarà 404
            return null;
        }

        // Obtenim l'usuari existent per preservar el dataCreated original
        User existingUser = optionalUser.get();

        // Convertim el request a una nova entitat
        User updatedUser = userMapper.toEntity(request);

        // Assignem l'id de l'usuari existent (necessari perquè MongoDB sàpiga quin actualitzar)
        updatedUser.setId(id);

        // Preservem la data de creació original — no la sobreescrivim
        updatedUser.setDataCreated(existingUser.getDataCreated());

        // Guardem l'entitat actualitzada (save() fa un upsert: actualitza si l'id existeix)
        User saved = userRepository.save(updatedUser);

        return userMapper.toDto(saved);
    }

    /**
     * Esborra l'usuari amb l'id indicat.
     *
     */
    public boolean delete(String id) {
        // Verificar que l'usuari existeix abans d'esborrar
        if (!userRepository.existsById(id)) {
            return false;
        }
        // Esborrem el document de MongoDB
        userRepository.deleteById(id);
        return true;
    }
}
