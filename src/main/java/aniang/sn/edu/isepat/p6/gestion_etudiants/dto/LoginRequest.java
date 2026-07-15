package aniang.sn.edu.isepat.p6.gestion_etudiants.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;

    private String motDePasse;

}
