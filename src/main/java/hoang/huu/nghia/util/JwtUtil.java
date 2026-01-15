package hoang.huu.nghia.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Utility class để tạo và xác thực JWT tokens
 * JWT (JSON Web Token) là một chuẩn để truyền thông tin an toàn giữa các parties
 */
@Component
public class JwtUtil {
    
    /**
     * @Value: Inject giá trị từ application.properties
     * Secret key để ký JWT token (nên dùng key dài và phức tạp trong production)
     */
    @Value("${jwt.secret:MySecretKeyForJWTTokenGeneration12345678901234567890}")
    private String secret; // Secret key để ký token
    
    /**
     * Thời gian sống của token (mặc định 24 giờ)
     */
    @Value("${jwt.expiration:86400000}") // 24 hours in milliseconds
    private Long expiration; // Thời gian hết hạn của token (milliseconds)
    
    /**
     * Tạo secret key từ string secret
     * HMAC-SHA: Thuật toán để ký và xác thực token
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes); // Tạo key từ secret string
    }
    
    /**
     * Tạo JWT token từ email và role
     * @param email: Email của user
     * @param role: Role của user (admin, manager, analyst)
     * @return JWT token string
     */
    public String generateToken(String email, String role) {
        Date now = new Date(); // Thời điểm hiện tại
        Date expiryDate = new Date(now.getTime() + expiration); // Thời điểm hết hạn
        
        // Tạo JWT token với các claims (thông tin trong token)
        return Jwts.builder()
                .subject(email) // Subject claim: email của user
                .claim("role", role) // Custom claim: role của user
                .issuedAt(now) // Thời điểm tạo token
                .expiration(expiryDate) // Thời điểm hết hạn
                .signWith(getSigningKey()) // Ký token bằng secret key
                .compact(); // Tạo token string
    }
    
    /**
     * Lấy email từ JWT token
     * @param token: JWT token string
     * @return Email của user
     */
    public String getEmailFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        return claims.getSubject(); // Subject là email
    }
    
    /**
     * Lấy role từ JWT token
     * @param token: JWT token string
     * @return Role của user
     */
    public String getRoleFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        return claims.get("role", String.class); // Lấy role từ claims
    }
    
    /**
     * Parse và lấy claims từ token
     * @param token: JWT token string
     * @return Claims object chứa thông tin trong token
     */
    private Claims getClaimsFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey()) // Xác thực token bằng secret key
                .build()
                .parseSignedClaims(token) // Parse token và lấy claims
                .getPayload(); // Lấy payload (claims)
    }
    
    /**
     * Kiểm tra token có hợp lệ không
     * @param token: JWT token string
     * @return true nếu token hợp lệ, false nếu không
     */
    public boolean validateToken(String token) {
        try {
            getClaimsFromToken(token); // Nếu parse được thì token hợp lệ
            return true;
        } catch (Exception e) {
            return false; // Nếu có exception thì token không hợp lệ
        }
    }
}
