package com.ra5.projecte3.repository;

import com.ra5.projecte3.model.Role;
import com.ra5.projecte3.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    /**
     * Retorna tots els usuaris que tenen el rol indicat.
     * Query derivada de: findBy + Role → db.users.find({ role: role })
     */
    List<User> findByRole(Role role);

    /**
     * Retorna l'usuari amb el username indicat (o Optional.empty() si no existeix).
     */
    Optional<User> findByUsername(String username);

    /**
     * Retorna l'usuari amb l'email indicat (o Optional.empty() si no existeix).
     */
    Optional<User> findByEmail(String email);
}
