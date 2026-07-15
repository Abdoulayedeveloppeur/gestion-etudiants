package aniang.sn.edu.isepat.p6.gestion_etudiants.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Service;

import java.util.Date;


@Service
public class JwtService {


    private final String SECRET_KEY =
            "maCleJWTGestionEtudiantsSuperSecurisee2026Avec32Caract";


    public String generateToken(String email) {


        return Jwts.builder()

                .subject(email)

                .issuedAt(new Date())

                .expiration(
                        new Date(System.currentTimeMillis() + 86400000)
                )

                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET_KEY
                )

                .compact();

    }



    public String extractEmail(String token) {


        Claims claims = Jwts.parser()

                .setSigningKey(SECRET_KEY)

                .build()

                .parseClaimsJws(token)

                .getBody();


        return claims.getSubject();

    }

}
