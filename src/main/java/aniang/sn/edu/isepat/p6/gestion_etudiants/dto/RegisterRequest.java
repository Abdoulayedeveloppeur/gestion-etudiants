package aniang.sn.edu.isepat.p6.gestion_etudiants.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nom;

    private String email;

    private String motDePasse;
}
