package aniang.sn.edu.isepat.p6.gestion_etudiants.repository;

import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email);
}
