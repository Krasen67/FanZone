package fontys.sem3.fanzone.logiclayer.security;

import io.jsonwebtoken.*;
import lombok.Value;
import org.hibernate.cfg.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenService {

    private String secret;
    private final long expirationMs = 3600000; // 1 hour expiration time

    // Method to generate JWT token for the user using userId instead of username
    public String generateToken(Long userId, String role) {
        return Jwts.builder()
                .setSubject(userId.toString()) // Set the userId as the subject (user identity)
                .claim("role", role)  // Store the role claim
                .setIssuedAt(new Date()) // Set issue date (current time)
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs)) // Set expiration date
                .signWith(SignatureAlgorithm.HS512, secret) // Use HS512 algorithm and secret key for signing
                .compact(); // Generate and return the JWT token
    }

    // Extract the userId from the JWT token
    public Long extractUserId(String token) {
        return Long.parseLong(getClaims(token).getSubject());
    }

    // Extract the role from the JWT token
    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    // Validate if the JWT token is still valid (i.e., not expired)
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (ExpiredJwtException | UnsupportedJwtException |
                 MalformedJwtException | SignatureException | IllegalArgumentException e) {
            return false;
        }
    }

    // Helper method to retrieve claims from the JWT token
    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    // Check if the token is expired or not
    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
}
