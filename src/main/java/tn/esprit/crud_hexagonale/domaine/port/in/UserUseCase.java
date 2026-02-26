package tn.esprit.crud_hexagonale.domaine.port.in;


import tn.esprit.crud_hexagonale.domaine.model.User;

import java.util.List;

public interface UserUseCase {

    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User getUserById(Long id);
    List<User> getAllUsers();
}
