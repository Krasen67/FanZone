package fontys.sem3.fanzone.configuration.security;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenService {

    @Value("${JWT_SECRET}")
    private String secret;
    private static final long ACCESS_TOKEN_VALIDITY = 1000L * 60 * 15; // 15 minutes
    private static final long REFRESH_TOKEN_VALIDITY = 1000L * 60 * 60 * 24 * 7; // 7 days


    public String generateAccessToken(Long userId, String role) {
        return createToken(userId, role, ACCESS_TOKEN_VALIDITY);
    }

    public String generateRefreshToken(Long userId, String role) {
        return createToken(userId, role, REFRESH_TOKEN_VALIDITY);
    }

    // Method to generate JWT token for the user using userId instead of username
    private String createToken(Long userId, String role, long validity) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + validity))
                .signWith(SignatureAlgorithm.HS512, secret)
                .compact();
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
            Claims claims = getClaims(token);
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
