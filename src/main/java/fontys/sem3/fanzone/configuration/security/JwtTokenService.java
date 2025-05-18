package fontys.sem3.fanzone.configuration.security;

import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenService {

    private final String secret="88264023eeed61f8c45db7df029b2973d2b68c3337040639df609b8b78a9ce89eb19cb9285de8fa1f1c6bf01b850aba31d40baa9137bb7981a2ab09c1c808f1e2c435c4f74924dc2056721f9b70a943f17bc43df17a7550cecfd35589de1a986f8d5ce25598add323d547b557c179eb25833270366edab844f1373a8425873355d6e7d9147c4e7229f2990796b9d5b3e3129f2328660646b22c98871f0f92b44c352e4d5cfb401274f14e7fd449af42fea83ac593f484cbea12641383c2e98276f839372ec28b711cdc9a5b3d6dfbb952479cc8effb6bcee79c86085fb11ede0a2fd82566c42da89800cfd173f426935bf7dc20e8db02a2022fd40ab3d9117aa";
    private final long accessTokenValidity = 1000 * 60 * 15; // 15 minutes
    private final long refreshTokenValidity = 1000L * 60 * 60 * 24 * 7; // 7 days

    public String generateAccessToken(Long userId, String role) {
        return createToken(userId, role, accessTokenValidity);
    }

    public String generateRefreshToken(Long userId, String role) {
        return createToken(userId, role, refreshTokenValidity);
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
