package aniang.sn.edu.isepat.p6.gestion_etudiants.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "etudiants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Etudiant {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Le matricule est obligatoire")
    @Column(nullable = false, unique = true)
    private String matricule;


    @NotBlank(message = "Le prénom est obligatoire")
    @Column(nullable = false)
    private String prenom;


    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)
    private String nom;


    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Email invalide")
    @Column(nullable = false, unique = true)
    private String email;


    @NotNull(message = "La date de naissance est obligatoire")
    @Column(nullable = false)
    private LocalDate dateNaissance;


    @NotBlank(message = "Le lieu de naissance est obligatoire")
    @Column(nullable = false)
    private String lieuNaissance;


    @NotBlank(message = "La nationalité est obligatoire")
    @Column(nullable = false)
    private String nationalite;
}
