package ie.pt.demo123;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("/api/users")
public class ApiController {

    @Autowired
    UserRepository userRepository;

    @GetMapping
    public List<User> geAllUsers() {
        return userRepository.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById( @PathVariable Integer id) {
        return ResponseEntity.of(userRepository.findById(id));
    }

    @DeleteMapping("/{id}")
    public void deleteUserById( @PathVariable  Integer id ) {
        userRepository.deleteById(id);
    }

    @PostMapping
    public ResponseEntity<User> createUser( @RequestBody User user ) {
        User u = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }

    @PutMapping("{id}")
    public User updateUser(@PathVariable Integer id,
                           @RequestBody User user) {

        User userToChange = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        userToChange.setName(user.getName());
        userToChange.setEmail(user.getEmail());
        userToChange.setActive(user.isActive());

        userRepository.save(userToChange);

        return userToChange;
    }
}
