package aniang.sn.edu.isepat.p6.gestion_etudiants.service;


import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.LoginRequest;
import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.RegisterRequest;
import aniang.sn.edu.isepat.p6.gestion_etudiants.entity.Utilisateur;
import aniang.sn.edu.isepat.p6.gestion_etudiants.exception.AuthentificationException;
import aniang.sn.edu.isepat.p6.gestion_etudiants.exception.EmailExisteException;
import aniang.sn.edu.isepat.p6.gestion_etudiants.repository.UtilisateurRepository;
import aniang.sn.edu.isepat.p6.gestion_etudiants.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {


    private final UtilisateurRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;


    public AuthService(
            UtilisateurRepository repository,
            PasswordEncoder encoder,
            JwtService jwtService
    ){

        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;

    }


    public Utilisateur inscrire(RegisterRequest request){


        // Vérifier si l'email existe déjà
        if(repository.findByEmail(request.getEmail()).isPresent()){

            throw new EmailExisteException(
                    "Cet email existe déjà."
            );

        }


        // Création de l'utilisateur
        Utilisateur utilisateur = new Utilisateur();


        utilisateur.setNom(request.getNom());

        utilisateur.setEmail(request.getEmail());


        // Encodage du mot de passe
        utilisateur.setMotDePasse(
                encoder.encode(request.getMotDePasse())
        );


        utilisateur.setRole("USER");


        return repository.save(utilisateur);

    }



    public String authentifier(LoginRequest request){


        // Recherche utilisateur par email
        Utilisateur utilisateur = repository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new AuthentificationException(
                                "Email ou mot de passe incorrect."
                        )
                );



        // Vérification du mot de passe
        if(!encoder.matches(
                request.getMotDePasse(),
                utilisateur.getMotDePasse()
        )){


            throw new AuthentificationException(
                    "Email ou mot de passe incorrect."
            );

        }



        // Génération du token JWT
        return jwtService.generateToken(
                utilisateur.getEmail()
        );

    }

}
