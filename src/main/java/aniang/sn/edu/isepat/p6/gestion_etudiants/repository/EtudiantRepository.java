package aniang.sn.edu.isepat.p6.gestion_etudiants.repository;

import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    boolean existsByMatricule(String matricule);

    boolean existsByEmail(String email);
}
