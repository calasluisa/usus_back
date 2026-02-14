package edu.ec.backespe.controllers;

import edu.ec.backespe.models.entities.User;
import edu.ec.backespe.servicios.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@CrossOrigin(originPatterns = "*")
public class UserControler {
    @Autowired
    private UserService service;
    //listar todos  GET
    @GetMapping
    public List<User>  list(){
        return service.findAll();
    }
    //listar uno  GET http://127.0.0.1/users/12345
    @GetMapping("/{id}")
    public ResponseEntity<?>  show(@PathVariable Long id){
        Optional<User> valb =service.findById(id);
        if(valb.isPresent() ){
            return ResponseEntity.ok(valb.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }
    //insertar POST   HttpStatus.CREATED - 201
    @PostMapping
    public ResponseEntity<?> create(@RequestBody User user){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user)) ;
    }
    //Actualizar PUT   GET http://127.0.0.1/users/12345
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody User user,@PathVariable Long id){
        Optional<User> valb =service.update(user,id);
        if(valb.isPresent() ){
            return ResponseEntity.status(HttpStatus.CREATED).body(valb.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }
    //DELETE - 404
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove (@PathVariable Long id){
        Optional<User> valb =service.findById(id);
        if(valb.isPresent() ){
            service.remove(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }




}
