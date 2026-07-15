package aniang.sn.edu.isepat.p6.gestion_etudiants.service;

import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Etudiant;
import aniang.sn.edu.isepat.p6.gestion_etudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantServiceImpl implements EtudiantService {
    private final EtudiantRepository etudiantRepository;

    public EtudiantServiceImpl(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }


    @Override
    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }


    @Override
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }


    @Override
    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant introuvable"));
    }


    @Override
    public void delete(Long id) {
        etudiantRepository.deleteById(id);
    }

}
