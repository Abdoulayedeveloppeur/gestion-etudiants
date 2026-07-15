package aniang.sn.edu.isepat.p6.gestion_etudiants.controller;

import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Etudiant;
import aniang.sn.edu.isepat.p6.gestion_etudiants.service.EtudiantService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
@Tag(
        name = "Etudiants",
        description = "API de gestion des étudiants"
)
public class EtudiantController {


    private final EtudiantService etudiantService;


    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }



    // CREATE : Ajouter un étudiant
    @Operation(
            summary = "Ajouter un étudiant",
            description = "Création d'un nouvel étudiant"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Etudiant créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "409", description = " email déjà existant")
    })
    @PostMapping
    public ResponseEntity<Etudiant> create(
            @Valid @RequestBody Etudiant etudiant) {

        Etudiant nouvelEtudiant = etudiantService.save(etudiant);

        return new ResponseEntity<>(
                nouvelEtudiant,
                HttpStatus.CREATED
        );
    }



    // READ : Liste des étudiants
    @Operation(
            summary = "Lister les étudiants",
            description = "Retourne tous les étudiants"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des étudiants récupérée"
    )
    @GetMapping
    public List<Etudiant> getAll() {
        return etudiantService.findAll();
    }



    // READ : Chercher par id
    @Operation(
            summary = "Chercher un étudiant par ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Etudiant trouvé"),
            @ApiResponse(responseCode = "404", description = "Etudiant introuvable")
    })
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return etudiantService.findById(id);
    }



    // UPDATE : Modifier un étudiant
    @Operation(
            summary = "Modifier un étudiant"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Etudiant modifié avec succès"),
            @ApiResponse(responseCode = "409", description = "Matricule ou email déjà existant")
    })
    @PutMapping("/{id}")
    public Etudiant update(
            @PathVariable Long id,
            @Valid @RequestBody Etudiant etudiant) {

        Etudiant ancien = etudiantService.findById(id);

        ancien.setNom(etudiant.getNom());
        ancien.setPrenom(etudiant.getPrenom());
        ancien.setEmail(etudiant.getEmail());
        ancien.setDateNaissance(etudiant.getDateNaissance());
        ancien.setLieuNaissance(etudiant.getLieuNaissance());
        ancien.setNationalite(etudiant.getNationalite());
        ancien.setMatricule(etudiant.getMatricule());

        return etudiantService.save(ancien);
    }



    // DELETE : Supprimer
    @Operation(
            summary = "Supprimer un étudiant"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Etudiant supprimé avec succès"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Etudiant introuvable"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        etudiantService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
