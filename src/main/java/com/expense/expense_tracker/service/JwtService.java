package com.expense.expense_tracker.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static io.jsonwebtoken.Jwts.parserBuilder;

@Service
 public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey ;
    // Generate JWT Token
    public String generateToken(String email) {

        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(
                        new Date(System.currentTimeMillis() + 60 * 10 * 1000)
                )
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
        }

        // Convert secret key into a cryptographic key
        private SecretKey getKey() {

            byte[] keyBytes = Decoders.BASE64.decode(secretKey);

            return Keys.hmacShaKeyFor(keyBytes);
        }

        // Extract email from JWT
        public String extractUserName(String token) {

            return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        }

        // Validate JWT
        public boolean validateToken(String token, String email){

            String extractedEmail = extractUserName(token);

            return extractedEmail.equals(email)
                    && !isTokenExpired(token);
        }

        // check token expiration
        private boolean isTokenExpired(String token) {

            Date expiration = Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getExpiration();
            return expiration.before(new Date());

        }

}
