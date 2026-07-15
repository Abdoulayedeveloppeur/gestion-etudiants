package aniang.sn.edu.isepat.p6.gestion_etudiants.controller;


import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.AuthResponse;
import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.LoginRequest;
import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.RegisterRequest;
import aniang.sn.edu.isepat.p6.gestion_etudiants.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/auth")
public class AuthController {


    private final AuthService service;


    public AuthController(AuthService service){
        this.service = service;
    }



    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request
    ){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.inscrire(request));

    }



    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request
    ){

        String token = service.authentifier(request);


        return ResponseEntity.ok(
                new AuthResponse(token)
        );

    }

}
