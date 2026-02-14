package edu.ec.backespe.repositorios;

import edu.ec.backespe.models.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
