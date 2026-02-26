package tn.esprit.crud_hexagonale.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.crud_hexagonale.domaine.model.User;

public interface JpaUserRepository extends JpaRepository<User, Long> {
}