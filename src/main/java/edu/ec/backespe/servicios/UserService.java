package edu.ec.backespe.servicios;

import edu.ec.backespe.models.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAll();
    Optional<User> findById(Long id);
    User save(User user);
    Optional<User> update(User use, Long id);   //update users set nombre=...
    void remove(Long id);
}
