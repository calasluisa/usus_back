package edu.ec.backespe.servicios;

import edu.ec.backespe.models.entities.User;
import edu.ec.backespe.repositorios.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository respository;

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return (List<User>) respository.findAll() ;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
        return respository.findById(id);
    }

    @Override
    @Transactional
    public User save(User user) {
        return respository.save(user);
    }

    @Override
    @Transactional
    public Optional<User> update(User use, Long id) {
        Optional<User>  valb =this.findById(id);
        User useroptional=null;
        if(valb.isPresent()) {
            User userDb= valb.orElseThrow();
            userDb.setUsename(use.getUsename());
            userDb.setEmail(use.getEmail());
            useroptional= this.save(userDb);
        }
        return Optional.ofNullable(useroptional);
    }

    @Override
    @Transactional
    public void remove(Long id) {
        respository.deleteById(id);
    }
}
