package aniang.sn.edu.isepat.p6.gestion_etudiants.exception;


import aniang.sn.edu.isepat.p6.gestion_etudiants.dto.ErrorResponse;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {


    // Email déjà existant
    // Test 8 : 409 Conflict
    @ExceptionHandler(EmailExisteException.class)
    public ResponseEntity<ErrorResponse> handleEmailExiste(
            EmailExisteException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(
                        new ErrorResponse(
                                409,
                                ex.getMessage()
                        )
                );
    }



    // Mauvais email ou mot de passe
    // Test 10 : 401 Unauthorized
    @ExceptionHandler(AuthentificationException.class)
    public ResponseEntity<ErrorResponse> handleAuthentification(
            AuthentificationException ex) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(
                        new ErrorResponse(
                                401,
                                ex.getMessage()
                        )
                );
    }



    // Erreur base de données
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDuplicate(
            DataIntegrityViolationException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(
                        Map.of(
                                "erreur",
                                "Le matricule ou email existe déjà"
                        )
                );
    }



    // Validation des champs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(
                        Map.of(
                                "erreur",
                                "Les champs obligatoires sont manquants ou invalides"
                        )
                );
    }



    // Autres RuntimeException
    // On garde seulement pour les erreurs non prévues
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(
            RuntimeException ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        Map.of(
                                "erreur",
                                ex.getMessage()
                        )
                );
    }

}
