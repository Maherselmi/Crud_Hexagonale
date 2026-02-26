package tn.esprit.crud_hexagonale.infrastructure.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.crud_hexagonale.domaine.model.User;
import tn.esprit.crud_hexagonale.domaine.port.in.UserUseCase;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userUseCase.createUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userUseCase.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userUseCase.deleteUser(id);
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userUseCase.getUserById(id);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userUseCase.getAllUsers();
    }
}
