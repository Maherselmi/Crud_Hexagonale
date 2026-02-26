package tn.esprit.crud_hexagonale.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.crud_hexagonale.domaine.model.User;
import tn.esprit.crud_hexagonale.domaine.port.in.UserUseCase;
import tn.esprit.crud_hexagonale.domaine.port.out.UserRepositoryPort;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService implements UserUseCase {


        private final  UserRepositoryPort userRepositoryPort;

    @Override
    public User createUser(User user) {
        return userRepositoryPort.save(user);
    }

    @Override
    public User updateUser(Long id, User userDetails) {
        User user = userRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setNom(userDetails.getNom());
        user.setPrenom(userDetails.getPrenom());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());

        return userRepositoryPort.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepositoryPort.deleteById(id);
    }

    @Override
    public User getUserById(Long id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepositoryPort.findAll();
    }
}
