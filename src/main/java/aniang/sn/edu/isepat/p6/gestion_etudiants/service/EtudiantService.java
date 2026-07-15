package aniang.sn.edu.isepat.p6.gestion_etudiants.service;

import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Etudiant;

import java.util.List;

public interface EtudiantService {
    Etudiant save(Etudiant etudiant);

    List<Etudiant> findAll();

    Etudiant findById(Long id);

    void delete(Long id);
}
